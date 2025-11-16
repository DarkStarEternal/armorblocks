package com.dark.armorblocks.blocks;

import com.dark.armorblocks.init.ArmorblocksBlockEntitys;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class ArmorBlockEntity extends BlockEntity {

    private String placerUUID = "";

    public ArmorBlockEntity(BlockPos pos, BlockState state) {
        super(ArmorblocksBlockEntitys.ARMOR_BLOCK_ENTITY.get(), pos, state);
    }

    public void setPlacer(String uuid) {
        this.placerUUID = uuid;
        setChanged();

        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }


    public String getPlacer() {
        return this.placerUUID;
    }

    @Override
    public void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putString("PlacerUUID", placerUUID);
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        this.placerUUID = tag.getString("PlacerUUID");
    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = new CompoundTag();
        saveAdditional(tag);
        return tag;
    }

    @Override
    public void handleUpdateTag(CompoundTag tag) {
        load(tag);
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}