package com.yteron.radiactive.util.handlers;

import com.yteron.radiactive.objects.blocks.gui.container.ContainerCampFire;
import com.yteron.radiactive.objects.blocks.gui.gui.GUICampfire;
import com.yteron.radiactive.objects.blocks.gui.tileEntity.TileEntityCampfire;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

import javax.annotation.Nullable;

public class ModGUIHandler implements IGuiHandler {
    public static final int CAMP_FIRE = 0;

    @Nullable
    @Override
    public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        BlockPos pos = new BlockPos(x, y, z);
        switch (ID){
            case CAMP_FIRE:
                if (world.getTileEntity(pos) instanceof TileEntityCampfire) {
                    TileEntityCampfire tile = (TileEntityCampfire) world.getTileEntity(pos);
                    return new ContainerCampFire(player.inventory, tile);
                }
        }
        return null;
    }

    @Nullable
    @Override
    public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
        BlockPos pos = new BlockPos(x, y, z);
        switch (ID) {
            case CAMP_FIRE:
                if (world.getTileEntity(pos) instanceof TileEntityCampfire) {
                    TileEntityCampfire tile = (TileEntityCampfire) world.getTileEntity(pos);
                    return new GUICampfire(player.inventory, tile);
                }
        }
        return null;
    }
}
