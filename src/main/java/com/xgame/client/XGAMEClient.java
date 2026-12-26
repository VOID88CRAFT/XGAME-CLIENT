package com.xgame.client;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.MinecraftForge;

import com.xgame.client.events.ClientMainMenu;

@Mod(
    modid = XGAMEClient.MODID,
    name = XGAMEClient.NAME,
    version = XGAMEClient.VERSION,
    acceptedMinecraftVersions = "[1.8.9]"
)
public class XGAMEClient {

    public static final String MODID = "xgameclient";
    public static final String NAME = "XGAME Client";
    public static final String VERSION = "0.1 Alpha";

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        event.getModLog().info("XGAME Client 0.1 Alpha is loading...");
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new ClientMainMenu());

        System.out.println("================================");
        System.out.println("       XGAME CLIENT 0.1");
        System.out.println("       Minecraft 1.8.9");
        System.out.println("================================");
    }
}
