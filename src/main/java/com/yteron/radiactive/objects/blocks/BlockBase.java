package com.yteron.radiactive.objects.blocks;

import com.yteron.radiactive.Base;
import com.yteron.radiactive.init.ModBlocks;
import com.yteron.radiactive.init.ModItems;
import com.yteron.radiactive.util.IHasModel;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;

public class BlockBase extends Block implements IHasModel {


    public BlockBase(Material materialIn) {
        super(materialIn);
        this.setHardness(5.0f);
        this.setSoundType(SoundType.METAL);
        this.setHarvestLevel("pickaxe", 2);
        this.setRegistryName("connector_table");
        this.setUnlocalizedName("connector_table");
        this.setCreativeTab(Base.MOD_TAB);

        ModBlocks.BLOCKS.add(this);
        ModItems.ITEMS.add(new ItemBlock(this).setRegistryName(this.getRegistryName()));
    }


    @Override
    public void registerModels()
    {
        Base.proxy.registerItemRenderer(Item.getItemFromBlock(this), 0, "inventory");
    }

    public boolean isOpaqueCube(IBlockState state)
    {
        return false;
    }
}Radioactive_Dreams
