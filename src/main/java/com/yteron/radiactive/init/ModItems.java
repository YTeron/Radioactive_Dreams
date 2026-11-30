package com.yteron.radiactive.init;

import com.yteron.radiactive.objects.items.ItemBase;
import com.yteron.radiactive.objects.items.ItemTutorialItem;
import net.minecraft.inventory.ContainerFurnace;
import net.minecraft.item.Item;

import java.util.ArrayList;
import java.util.List;

public class ModItems {
    public static final List<Item> ITEMS =new ArrayList<Item>();
    public static final List<Item> NEW_ITEMS =new ArrayList<Item>();

    public  static  final  Item COPPER_INGOT =new ItemBase("ingot_copper");
    public  static  final  Item CLUC =new ItemBase("cluc");
    public  static  final  Item TUTORIAL =new ItemTutorialItem("tutorial_item");


}
