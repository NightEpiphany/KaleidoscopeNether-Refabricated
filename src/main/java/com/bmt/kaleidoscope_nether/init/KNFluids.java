package com.bmt.kaleidoscope_nether.init;

import com.bmt.kaleidoscope_nether.KaleidoscopeNether;
import com.bmt.kaleidoscope_nether.fluid.NetherFluids;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;

public final class KNFluids {

    public static final FlowingFluid WARPED_JUICE = registerJuice("warped");
    public static final FlowingFluid CRIMSON_JUICE = registerJuice("crimson");
    public static final FlowingFluid SOUL_JUICE = registerJuice("soul");
    public static final FlowingFluid POISONOUS_JUICE = registerJuice("poisonous");

    private static FlowingFluid registerJuice(String fruit) {
        String name = fruit + "_juice";
        ResourceKey<Fluid> key = ResourceKey.create(Registries.FLUID, KaleidoscopeNether.id(name));
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, key.identifier());
        ResourceKey<Item> bucketKey = ResourceKey.create(Registries.ITEM, KaleidoscopeNether.id(fruit + "_bucket"));
        NetherFluids juice = new NetherFluids(Fluid.Properties.of()
                .bucketItem(bucketKey)
                .soundEvent(SoundEvents.BUCKET_FILL)
                .dripParticle(ParticleTypes.DRIPPING_WATER)
                .explosionResistance(100.0F), blockKey);
        Registry.register(BuiltInRegistries.FLUID, key, juice);
        Registry.register(BuiltInRegistries.BLOCK, blockKey,
                new LiquidBlock(juice, BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).setId(blockKey)));
        // 26.4 起流动状态和源头共用同一个流体，旧 ID 仅用于兼容已有数据。
        BuiltInRegistries.FLUID.addAlias(KaleidoscopeNether.id("flowing_" + name), key.identifier());
        return juice;
    }

    public static void registerFluids() {
    }
}
