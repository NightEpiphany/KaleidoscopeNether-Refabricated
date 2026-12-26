package com.bmt.kaleidoscope_nether.init;

import com.bmt.kaleidoscope_nether.KaleidoscopeNether;
import com.bmt.kaleidoscope_nether.fluid.NetherFluids;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;

public final class KNFluids {

    public static final FlowingFluid WARPED_JUICE = register("warped_juice");
    public static final FlowingFluid CRIMSON_JUICE = register("crimson_juice");

    private static FlowingFluid register(String name) {
        ResourceKey<Fluid> key = ResourceKey.create(Registries.FLUID, KaleidoscopeNether.id(name));
        NetherFluids juice = new NetherFluids(Fluid.Properties.of()
                .soundEvent(SoundEvents.BUCKET_FILL)
                .dripParticle(ParticleTypes.DRIPPING_WATER)
                .explosionResistance(100.0F));
        Registry.register(BuiltInRegistries.FLUID, key, juice);
        // 26.4 起流动状态和源头共用同一个流体，旧 ID 仅用于兼容已有数据。
        BuiltInRegistries.FLUID.addAlias(KaleidoscopeNether.id("flowing_" + name), key.identifier());
        return juice;
    }

    public static void registerFluids() {
    }
}
