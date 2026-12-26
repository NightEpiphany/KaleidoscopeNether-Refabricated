package com.bmt.kaleidoscope_nether.fluid;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.WaterFluid;
import org.jspecify.annotations.NonNull;

public final class NetherFluids extends WaterFluid {
    private final ResourceKey<Block> blockKey;

    public NetherFluids(Fluid.Properties properties, ResourceKey<Block> blockKey) {
        super(properties);
        this.blockKey = blockKey;
    }

    @Override
    public @NonNull BlockState createLegacyBlock(@NonNull FluidState state) {
        return BuiltInRegistries.BLOCK.getValueOrThrow(blockKey).defaultBlockState()
                .setValue(LiquidBlock.LEVEL, getLegacyLevel(state));
    }

    @Override
    protected boolean canConvertToSource(@NonNull ServerLevel level) {
        return false;
    }

    @Override
    public int getTickDelay(@NonNull LevelReader level) {
        return 20;
    }
}
