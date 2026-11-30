package com.yteron.radiactive.init;

import com.yteron.radiactive.objects.blocks.BlockBase;
import com.yteron.radiactive.objects.blocks.CampFireBlock;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

import java.util.ArrayList;
import java.util.List;

public class ModBlocks {
    public static final List<Block> BLOCKS = new ArrayList<Block>();

    public static final Block CONNECTOR_TABLE = new BlockBase(Material.ROCK);
    public static final Block CAMPFIRE = new CampFireBlock(Material.ROCK,false,"campfire");
    public static final Block CAMPFIRE_LIT = new CampFireBlock(Material.ROCK,true,"campfire_lit");

}
