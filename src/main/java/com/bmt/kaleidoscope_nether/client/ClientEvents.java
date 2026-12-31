package com.bmt.kaleidoscope_nether.client;

import com.bmt.kaleidoscope_nether.init.KNEntities;
import com.bmt.kaleidoscope_nether.init.KNFluids;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.fabricmc.fabric.api.transfer.v1.client.fluid.FluidVariantRenderHandler;
import net.fabricmc.fabric.api.transfer.v1.client.fluid.FluidVariantRendering;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.material.Fluid;
import org.jspecify.annotations.NonNull;

import static com.bmt.kaleidoscope_nether.KaleidoscopeNether.id;

@Environment(EnvType.CLIENT)
public class ClientEvents {

    public static void register() {
        register(KNEntities.BLAZE_HEART_PROJECTILE.get(), ThrownItemRenderer::new);

        registerJuiceRender(KNFluids.CRIMSON_JUICE, "crimson_juice", 0xFFFFFFFF);
        registerJuiceRender(KNFluids.SOUL_JUICE, "soul_juice", 0xFFFFFFFF);
        registerJuiceRender(KNFluids.POISONOUS_JUICE, "poisonous_juice", 0xFFFFFFFF);
        registerJuiceRender(KNFluids.WARPED_JUICE, "warped_juice", 0xFFFFFFFF);
    }

    private static <T extends Entity> void register(final EntityType<? extends T> type, final EntityRendererProvider<T> renderer) {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ResourceKey.create(
                ClientRegistries.ENTITY_RENDERER,
                BuiltInRegistries.ENTITY_TYPE.getKey(type)
        ), renderer);
    }

    private static void registerJuiceRender(Fluid fluid, String id, int color) {
        registerRender(fluid, "block/" + id + "_still", "block/" + id + "_flow", color);
    }

    @Environment(EnvType.CLIENT)
    private static void registerRender(Fluid fluid, String stillTexture, String flowTexture, int color) {
        Identifier stillId = id(stillTexture);
        Identifier flowId = id(flowTexture);
        Material stillMaterial = new Material(stillId);
        Material flowMaterial = new Material(flowId);
        FluidRenderingRegistry.register(fluid, new FluidModel.Unbaked(stillMaterial, flowMaterial, null, null), FluidRenderingRegistry.get(fluid));
        registration(fluid, color);
    }

    @Environment(EnvType.CLIENT)
    private static void registration(Fluid fluid, int color) {
        FluidVariantRendering.register(fluid, new FluidVariantRenderHandler() {
            @Override
            public int getColor(@NonNull FluidVariant fluidVariant, BlockAndTintGetter view, BlockPos pos) {
                return color;
            }
        });
    }
}
