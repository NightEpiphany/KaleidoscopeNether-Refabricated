package com.bmt.kaleidoscope_nether.fluid;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.WaterFluid;
import org.jspecify.annotations.NonNull;

public final class NetherFluids extends WaterFluid {

    public NetherFluids(final Fluid.Properties properties) {
        super(properties);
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
