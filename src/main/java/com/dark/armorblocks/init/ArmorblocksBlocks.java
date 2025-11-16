package com.dark.armorblocks.init;

import com.dark.armorblocks.Armorblocks;
import com.dark.armorblocks.blocks.ArmorBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ArmorblocksBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Armorblocks.MODID);

    public static final RegistryObject<Block> STANDART_ARMOR_BLOCK = registerBlock("standart_armor_block",
            () -> new ArmorBlock(), true);

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block, boolean bool) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        if (bool) {
            registerBlockItem(name, toReturn);
        }
        return toReturn;
    }

    private static <T extends Block>RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ArmorblocksItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
