package com.bmt.kaleidoscope_nether.fluid;

import com.bmt.kaleidoscope_nether.KaleidoscopeNether;
import com.bmt.kaleidoscope_nether.init.KNFluids;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.level.material.FlowingFluid;

public final class FluidRegistrationGameTest {
    @GameTest
    public void juicesShareOneFluidPerSourceAndFlow(GameTestHelper helper) {
        assertJuice(helper, "warped_juice", KNFluids.WARPED_JUICE);
        assertJuice(helper, "crimson_juice", KNFluids.CRIMSON_JUICE);
        helper.succeed();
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
