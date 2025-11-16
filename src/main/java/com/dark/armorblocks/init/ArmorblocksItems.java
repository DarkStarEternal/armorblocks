package com.dark.armorblocks.init;

import com.dark.armorblocks.Armorblocks;
import com.dark.armorblocks.items.UUIDModifierStickItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ArmorblocksItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Armorblocks.MODID);

    public static final RegistryObject<Item> UUIDMODIFIERSTICK = ITEMS.register("uuid_modifier_stick",
            UUIDModifierStickItem::new);


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
