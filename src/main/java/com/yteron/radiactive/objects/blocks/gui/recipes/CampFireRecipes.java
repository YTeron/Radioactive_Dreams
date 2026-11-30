package com.yteron.radiactive.objects.blocks.gui.recipes;

import com.google.common.collect.Maps;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;

import java.util.Map;

public class CampFireRecipes {
    private static final CampFireRecipes SMELTING_BASE = new CampFireRecipes();
    private final Map<ItemStack, ItemStack> smeltingList = Maps.<ItemStack, ItemStack>newHashMap();
    private final Map<ItemStack, Float> experienceList = Maps.<ItemStack, Float>newHashMap();

    public static CampFireRecipes instance()
    {
        return SMELTING_BASE;
    }
    private CampFireRecipes(){
        // Свинина
        this.addSmeltingItem(Items.PORKCHOP, new ItemStack(Items.COOKED_PORKCHOP), 0.3F);
        // Говядина
        this.addSmeltingItem(Items.BEEF, new ItemStack(Items.COOKED_BEEF), 0.3F);
        // Курица
        this.addSmeltingItem(Items.CHICKEN, new ItemStack(Items.COOKED_CHICKEN), 0.3F);
        // Баранина
        this.addSmeltingItem(Items.MUTTON, new ItemStack(Items.COOKED_MUTTON), 0.3F);
        // Крольчатина
        this.addSmeltingItem(Items.RABBIT, new ItemStack(Items.COOKED_RABBIT), 0.3F);
        // Картофель
        this.addSmeltingItem(Items.POTATO, new ItemStack(Items.BAKED_POTATO), 0.3F);
        this.addSmeltingRecipe(
                new ItemStack(Items.FISH, 1, 0), // 0 = сырая треска
                new ItemStack(Items.COOKED_FISH, 1, 0),
                0.3F
        );
        this.addSmeltingRecipe(
                new ItemStack(Items.FISH, 1, 1), // 1 = сырой лосось
                new ItemStack(Items.COOKED_FISH, 1, 1),
                0.3F
        );
    }
    public void addSmeltingBlock(Block input, ItemStack stack, float experience)
    {
        this.addSmeltingItem(Item.getItemFromBlock(input), stack, experience);
    }

    public void addSmeltingItem(Item input, ItemStack stack, float experience)
    {
        this.addSmeltingRecipe(new ItemStack(input, 1, 32767), stack, experience);
    }

    public void addSmeltingRecipe(ItemStack input, ItemStack stack, float experience)
    {
        if (getSmeltingResult(input) != ItemStack.EMPTY) { net.minecraftforge.fml.common.FMLLog.log.info("Ignored smelting recipe with conflicting input: {} = {}", input, stack); return; }
        this.smeltingList.put(input, stack);
        this.experienceList.put(stack, Float.valueOf(experience));
    }

    public ItemStack getSmeltingResult(ItemStack stack)
    {
        for (Map.Entry<ItemStack, ItemStack> entry : this.smeltingList.entrySet())
        {
            if (this.compareItemStacks(stack, entry.getKey()))
            {
                return entry.getValue();
            }
        }

        return ItemStack.EMPTY;
    }

    private boolean compareItemStacks(ItemStack stack1, ItemStack stack2)
    {
        return stack2.getItem() == stack1.getItem() && (stack2.getMetadata() == 32767 || stack2.getMetadata() == stack1.getMetadata());
    }

    public Map<ItemStack, ItemStack> getSmeltingList()
    {
        return this.smeltingList;
    }

    public float getSmeltingExperience(ItemStack stack)
    {
        float ret = stack.getItem().getSmeltingExperience(stack);
        if (ret != -1) return ret;

        for (Map.Entry<ItemStack, Float> entry : this.experienceList.entrySet())
        {
            if (this.compareItemStacks(stack, entry.getKey()))
            {
                return ((Float)entry.getValue()).floatValue();
            }
        }

        return 0.0F;
    }
}
