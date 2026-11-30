package com.yteron.radiactive.objects.items;

import com.yteron.radiactive.Base;
import com.yteron.radiactive.init.ModItems;
import com.yteron.radiactive.util.IHasModel;
import net.minecraft.item.Item;

public class ItemBase extends Item implements IHasModel {
    public ItemBase(String name){
        setUnlocalizedName(name);
        setRegistryName(name);
        setCreativeTab(Base.MOD_TAB);
        ModItems.ITEMS.add(this);
    }

    @Override
    public void registerModels() {
        Base.proxy.registerItemRenderer(this,0,"inventory");
    }

}
