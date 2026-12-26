package com.xgame.client.events;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ClientMainMenu {

    private final Minecraft mc = Minecraft.getMinecraft();

    @SubscribeEvent
    public void onDraw(GuiScreenEvent.DrawScreenEvent.Post event) {

        if (!(event.gui instanceof GuiMainMenu)) {
            return;
        }

        int centerX = event.gui.width / 2;
        int logoY = event.gui.height / 4 + 8;

        String title = "XGAME CLIENT";
        String version = "0.1 ALPHA";

        int titleWidth = mc.fontRendererObj.getStringWidth(title);
        int versionWidth = mc.fontRendererObj.getStringWidth(version);

        mc.fontRendererObj.drawStringWithShadow(
            title,
            centerX - titleWidth / 2,
            logoY,
            0x35A9FF
        );

        mc.fontRendererObj.drawStringWithShadow(
            version,
            centerX - versionWidth / 2,
            logoY + 15,
            0xFFFFFF
        );
    }
}
