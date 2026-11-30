package com.yteron.radiactive.init;

import com.yteron.radiactive.util.Reference;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

public class ModTabs extends CreativeTabs {
    public ModTabs(String name) {
        super(Reference.MOD_ID + "." + name);
    }

    @Override
    public ItemStack getTabIconItem() {
        return new ItemStack(ModItems.COPPER_INGOT);
    }

}
