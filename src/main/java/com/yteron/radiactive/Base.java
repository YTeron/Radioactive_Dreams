package com.yteron.radiactive;

import com.yteron.radiactive.init.ModItems;
import com.yteron.radiactive.init.ModTabs;
import com.yteron.radiactive.proxy.ClientProxy;
import com.yteron.radiactive.proxy.CommonProxy;
import com.yteron.radiactive.util.Reference;
import com.yteron.radiactive.util.handlers.ModGUIHandler;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import org.apache.logging.log4j.Logger;

@Mod(modid = Reference.MOD_ID, name = Reference.NAME, version = Reference.VERSION)
public class Base
{

    private static Logger logger;
    @Mod.Instance
    public static Base instance;
    public static final CreativeTabs MOD_TAB = new ModTabs("tabModTab");
    @SidedProxy(clientSide = Reference.CLIENT,serverSide = Reference.COMMON)
    public static CommonProxy proxy;


    @EventHandler
    public void preInit(FMLPreInitializationEvent event)
    {
        logger = event.getModLog();
        OBJLoader.INSTANCE.addDomain(Reference.MOD_ID);
    }
    @EventHandler
    public void postInit(FMLPostInitializationEvent event)
    {
    }

    @EventHandler
    public void init(FMLInitializationEvent event)
    {
        logger.info("DIRT BLOCK >> {}", Blocks.DIRT.getRegistryName());
        NetworkRegistry.INSTANCE.registerGuiHandler(Base.instance, new ModGUIHandler());
    }
}
