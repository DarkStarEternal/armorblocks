package com.dark.armorblocks.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ArmorBlock extends Block implements EntityBlock {

    public ArmorBlock() {
        super(Block.Properties.of().destroyTime(10f).requiresCorrectToolForDrops().strength(24f, 16f));
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ArmorBlockEntity(pos, state);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state,
                            LivingEntity placer, ItemStack stack) {
        if (!level.isClientSide) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof ArmorBlockEntity armorBE && placer != null) {
                armorBE.setPlacer(placer.getUUID().toString());
            }
        }

        super.setPlacedBy(level, pos, state, placer, stack);
    }

    //Modify break speed based on player UUID
    @Override
    public float getDestroyProgress(BlockState state, Player player, BlockGetter level, BlockPos pos) {
        BlockEntity be = level.getBlockEntity(pos);

        if (be instanceof ArmorBlockEntity armorBE) {
            String placer = armorBE.getPlacer();
            String breaker = player.getUUID().toString();

            if (placer != null && placer.equals(breaker)) { //Regular speed
                return super.getDestroyProgress(state, player, level, pos);
            }

            return super.getDestroyProgress(state, player, level, pos) * 0.1f; //Modified speed if not the same
        }

        return super.getDestroyProgress(state, player, level, pos);
    }
}
