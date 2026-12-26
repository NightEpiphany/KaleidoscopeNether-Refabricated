package com.bmt.kaleidoscope_nether.fluid;

import com.bmt.kaleidoscope_nether.KaleidoscopeNether;
import com.bmt.kaleidoscope_nether.init.KNFluids;
import com.bmt.kaleidoscope_nether.init.KNItems;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.crafting.SingleItemRecipe;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.material.FlowingFluid;

public final class FluidRegistrationGameTest {
    @GameTest
    public void juicesShareOneFluidPerSourceAndFlow(GameTestHelper helper) {
        assertJuice(helper, "warped_juice", KNFluids.WARPED_JUICE);
        assertJuice(helper, "crimson_juice", KNFluids.CRIMSON_JUICE);
        helper.succeed();
    }

    @GameTest
    public void juiceBucketsAppearInCreativeTabAndSearch(GameTestHelper helper) {
        var level = helper.getLevel();
        CreativeModeTabs.tryRebuildTabContents(level.enabledFeatures(), false, level.registryAccess());
        var tab = BuiltInRegistries.CREATIVE_MODE_TAB.getOptional(
                KaleidoscopeNether.id("kaleidoscope_nether_tab")).orElseThrow();
        for (var bucket : new BucketItem[]{KNItems.CRIMSON_BUCKET.get(), KNItems.WARPED_BUCKET.get()}) {
            helper.assertTrue(tab.getDisplayItems().stream().anyMatch(stack -> stack.is(bucket)),
                    "Missing from Nether tab: " + bucket);
            helper.assertTrue(CreativeModeTabs.searchTab().getDisplayItems().stream().anyMatch(stack -> stack.is(bucket)),
                    "Missing from creative search: " + bucket);
        }
        helper.succeed();
    }

    @GameTest
    public void juiceBucketsMatchPressingTubRecipes(GameTestHelper helper) {
        assertBucket(helper, "warped", KNFluids.WARPED_JUICE);
        assertBucket(helper, "crimson", KNFluids.CRIMSON_JUICE);
        helper.succeed();
    }

    private static void assertBucket(GameTestHelper helper, String fruit, FlowingFluid juice) {
        var bucketId = KaleidoscopeNether.id(fruit + "_bucket");
        var bucket = BuiltInRegistries.ITEM.getValueOrThrow(juice.getBucket());
        helper.assertTrue(bucketId.equals(BuiltInRegistries.ITEM.getKey(bucket))
                        && bucket instanceof BucketItem item && item.getContent() == juice,
                "Wrong juice bucket for " + fruit);
        helper.assertTrue(juice.getSource().createLegacyBlock().getFluidState().isSourceOfType(juice),
                "Placing the bucket must preserve " + fruit + " juice");

        var key = ResourceKey.create(Registries.RECIPE, KaleidoscopeNether.id("pressing_tub/" + bucketId.getPath()));
        var recipe = helper.getLevel().getServer().getRecipeManager().byKey(key);
        if (!FabricLoader.getInstance().isModLoaded("kaleidoscope_tavern")) {
            helper.assertTrue(recipe.isEmpty(), "Pressing tub recipe loaded without Tavern: " + key);
            return;
        }
        var input = new SingleRecipeInput(BuiltInRegistries.ITEM.getOptional(
                KaleidoscopeNether.id(fruit + "_fruit")).orElseThrow().getDefaultInstance());
        helper.assertTrue(recipe.isPresent() && recipe.get().value() instanceof SingleItemRecipe pressing
                        && pressing.matches(input, helper.getLevel()) && pressing.assemble(input).is(bucket),
                "Missing or incorrect pressing tub recipe: " + key);
    }

    private static void assertJuice(GameTestHelper helper, String name, FlowingFluid juice) {
        var id = KaleidoscopeNether.id(name);
        var oldId = KaleidoscopeNether.id("flowing_" + name);
        helper.assertTrue(id.equals(BuiltInRegistries.FLUID.getKey(juice)), "Wrong recipe ID for " + name);
        helper.assertTrue(BuiltInRegistries.FLUID.getOptional(oldId).orElse(null) == juice, "Missing alias for " + oldId);
        var source = juice.getSource();
        var flowing = juice.getFlowing(7);
        helper.assertTrue(source.isSourceOfType(juice) && source.getAmount() == 8, "Invalid source for " + name);
        helper.assertTrue(flowing.getType() == juice && !flowing.isSource() && flowing.getAmount() == 7,
                "Invalid flowing state for " + name);
        helper.assertTrue(juice.getTickDelay(helper.getLevel()) == 20, "Wrong tick delay for " + name);
    }
}
