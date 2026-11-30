package com.yteron.radiactive.objects.items;

import com.yteron.radiactive.Base;
import com.yteron.radiactive.init.ModItems;
import com.yteron.radiactive.util.IHasModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Created by Toby on 24/08/2016.
 */
public class ItemTutorialItem extends Item implements IHasModel {

    public ItemTutorialItem(String name){
        setUnlocalizedName(name);
        setRegistryName(name);
        setCreativeTab(Base.MOD_TAB);
        ModItems.ITEMS.add(this);
    }


    @Override
    public boolean onBlockDestroyed(ItemStack stack, World worldIn, IBlockState state, BlockPos pos, EntityLivingBase entityLiving) {
        return true;
    }

    @Override
    public boolean hitEntity(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
        return true;
    }


    @Override
    public EnumRarity getRarity(ItemStack stack) {
        return EnumRarity.EPIC;
    }

    @Override
    public boolean hasEffect(ItemStack stack) {
        return true;
    }

    @Override
    public void registerModels() {
        Base.proxy.registerItemRenderer(this,0,"inventory");
    }
}
