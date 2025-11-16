package com.dark.armorblocks.init;

import com.dark.armorblocks.Armorblocks;
import com.dark.armorblocks.blocks.ArmorBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ArmorblocksBlockEntitys {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, "yourmodid");

    public static final RegistryObject<BlockEntityType<ArmorBlockEntity>> ARMOR_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("armor_block_entity",
                    () -> BlockEntityType.Builder.of(ArmorBlockEntity::new,
                            ArmorblocksBlocks.STANDART_ARMOR_BLOCK.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
