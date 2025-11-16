package com.dark.armorblocks.items;

import com.dark.armorblocks.blocks.ArmorBlockEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

public class UUIDModifierStickItem extends Item {
    public UUIDModifierStickItem() {
        super(new Properties().stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getLevel().getBlockEntity(context.getClickedPos()) instanceof ArmorBlockEntity entity) {
            entity.setPlacer("HAHAHAHHAHHAHAAHAHHAHAHAHAHHAHAHHAHHAHAH");
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.SUCCESS;
    }
}
