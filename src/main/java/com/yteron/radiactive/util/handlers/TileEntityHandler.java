package com.yteron.radiactive.util.handlers;

import com.yteron.radiactive.objects.blocks.gui.tileEntity.TileEntityCampfire;
import com.yteron.radiactive.util.Reference;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class TileEntityHandler {
    public static void registerTileEntitys(){
        GameRegistry.registerTileEntity(TileEntityCampfire.class,new ResourceLocation(Reference.MOD_ID+":campfire"));
    }
}
