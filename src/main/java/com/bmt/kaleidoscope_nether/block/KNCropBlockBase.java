package com.bmt.kaleidoscope_nether.block;

import java.util.Set;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import com.github.ysbbbbbb.kaleidoscopecookery.item.SickleItem;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;

public class KNCropBlockBase extends CropBlock {

    public KNCropBlockBase(Properties properties) {
        super(properties);
    }

    @Override
    protected @NotNull InteractionResult useWithoutItem(@NonNull BlockState state, @NonNull Level level, @NonNull BlockPos pos, Player player, @NonNull BlockHitResult hitResult) {
        if (player.getMainHandItem().getItem() instanceof SickleItem ||
                player.getOffhandItem().getItem() instanceof SickleItem) {
            return InteractionResult.PASS;
        }

        if (state.getBlock() instanceof CropBlock cropBlock && cropBlock.isMaxAge(state)) {
            getHandHarvestItem(state, level, pos, null, player, ItemStack.EMPTY);
            int ageAfterUse = 5;
            level.playSound(null, (double) pos.getX() + 0.5, (double) pos.getY() + 0.5, (double) pos.getZ() + 0.5, SoundEvents.CROP_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
            level.setBlock(pos, this.getStateForAge(ageAfterUse), 2);

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    public Set<Item> getHandHarvestExclude() {
        return Set.of();
    }

    public void getHandHarvestItem(BlockState pState, Level pLevel, BlockPos pPos, @Nullable BlockEntity pBlockEntity, @Nullable Entity pEntity, ItemStack pTool) {
        if (pLevel instanceof ServerLevel) {
            getDrops(pState, (ServerLevel) pLevel, pPos, pBlockEntity, pEntity, pTool).forEach((itemStack) -> {
                if (!getHandHarvestExclude().contains(itemStack.getItem())) {
                    popResource(pLevel, pPos, itemStack);
                }
            });
            pState.spawnAfterBreak((ServerLevel) pLevel, pPos, pTool, true, null);
        }
    }
}