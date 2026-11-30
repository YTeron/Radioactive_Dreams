package com.yteron.radiactive.recipes;

import com.yteron.radiactive.init.ModBlocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod.EventBusSubscriber
public class RecipeRegistration {
    @SubscribeEvent
    public static void registerRecipes(RegistryEvent.Register<IRecipe> event) {
        // Регистрация упорядоченного рецепта в коде
        GameRegistry.addShapedRecipe(
                new ResourceLocation("radiactive", "campfire"),
                new ResourceLocation("radiactive", "campfire_group"),
                new ItemStack(ModBlocks.CAMPFIRE),
                " S ",
                "SCS",
                "SSS",
                'S', new ItemStack(Items.STICK),
                'C', new ItemStack(Items.COAL, 1, 0)
        );
    }
}
