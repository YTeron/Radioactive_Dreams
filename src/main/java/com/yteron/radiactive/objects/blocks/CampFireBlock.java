package com.yteron.radiactive.objects.blocks;

import com.yteron.radiactive.Base;
import com.yteron.radiactive.init.ModBlocks;
import com.yteron.radiactive.init.ModItems;
import com.yteron.radiactive.objects.blocks.gui.tileEntity.TileEntityCampfire;
import com.yteron.radiactive.util.IHasModel;
import com.yteron.radiactive.util.handlers.ModGUIHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.util.Random;

public class CampFireBlock extends Block implements IHasModel {
    // Формат: new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ)
    private static final AxisAlignedBB CAMPFIRE_AABB = new AxisAlignedBB(0.0D, 0.0D, 0.0D, 1.0D, 0.5D, 1.0D);
    private final boolean isBurning;
    private static boolean keepInventory = false;
    public CampFireBlock(Material materialIn, boolean isBurning,String registryName) {
        super(materialIn);
        this.isBurning = isBurning;
        this.setHardness(5.0f);
        this.setSoundType(SoundType.STONE);
        this.setHarvestLevel("pickaxe", 1);
        this.setRegistryName(registryName);
        this.setUnlocalizedName(registryName);
        this.setCreativeTab(Base.MOD_TAB);
        this.setLightLevel(isBurning ? 15 : 0);
        ModBlocks.BLOCKS.add(this);
        if (!isBurning) {
            ModItems.ITEMS.add(new ItemBlock(this).setRegistryName(this.getRegistryName()));
        }
    }
    public boolean isBurning() {
        return isBurning;
    }
    public boolean onBlockActivated(World worldIn, BlockPos pos, IBlockState state, EntityPlayer playerIn, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ)
    {
        if (worldIn.isRemote)
        {
            return true;
        }
        else
        {
            playerIn.openGui(Base.instance, ModGUIHandler.CAMP_FIRE, worldIn, pos.getX(), pos.getY(), pos.getZ());
            return true;
        }
    }

    @Override
    public void registerModels() {
        if (!isBurning) {
            Base.proxy.registerItemRenderer(Item.getItemFromBlock(this), 0, "inventory");
        }
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }
    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntityCampfire();
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos) {
        return CAMPFIRE_AABB;
    }

    @Nullable
    @Override
    public AxisAlignedBB getCollisionBoundingBox(IBlockState blockState, IBlockAccess worldIn, BlockPos pos) {
        return CAMPFIRE_AABB;
    }

    public static void setState(boolean burning, World world, BlockPos pos) {

        TileEntity tileEntity = world.getTileEntity(pos);
        keepInventory = true;
        if (burning) {
            world.setBlockState(pos, ModBlocks.CAMPFIRE_LIT.getDefaultState(), 3);
            world.setBlockState(pos, ModBlocks.CAMPFIRE_LIT.getDefaultState(), 3);
        } else {
            world.setBlockState(pos, ModBlocks.CAMPFIRE.getDefaultState(), 3);
            world.setBlockState(pos, ModBlocks.CAMPFIRE.getDefaultState(), 3);
        }

        keepInventory = false;
        if (tileEntity != null) {
            tileEntity.validate();
            world.setTileEntity(pos, tileEntity);
        }

    }
    @Override
    public void breakBlock(World worldIn, BlockPos pos, IBlockState state) {
        if (!keepInventory) {
            super.breakBlock(worldIn, pos, state);
        }
    }
    @SideOnly(Side.CLIENT)
    public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand) {
        if (this.isBurning) {
            double centerX  = (double)pos.getX() + (double)0.5F;
            double particleY  = (double)pos.getY() + rand.nextDouble() * (double)3.0F / (double)16.0F;
            double centerZ  = (double)pos.getZ() + (double)0.5F;
            double lvt_14_1_ = rand.nextDouble() * 0.2 - 0.1;
            if (rand.nextDouble() < 0.1) {
                world.playSound((double)pos.getX() + (double)0.5F, (double)pos.getY(), (double)pos.getZ() + (double)0.5F, SoundEvents.BLOCK_FURNACE_FIRE_CRACKLE, SoundCategory.BLOCKS, 1.0F, 1.0F, false);
            }

            world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, centerX  , particleY +0.55, centerZ  + lvt_14_1_, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            for (int i = 0; i < 3; i++) {
                world.spawnParticle(EnumParticleTypes.FLAME, centerX  , particleY +0.45, centerZ  + lvt_14_1_, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            }


        }
    }
}
