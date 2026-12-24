package com.thevoice;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class VoiceHud implements ClientModInitializer {
    private static String order = "";
    private static long start;

    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(VoiceText.TYPE, (payload, context) -> {
            order = payload.order();
            start = System.currentTimeMillis();
        });

        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("thevoice", "text"), (graphics, delta) -> {
            long age = System.currentTimeMillis() - start;
            if (order.isEmpty() || age > order.length() * 100L + 2000) return;

            // Typewriter: one more letter every 100 ms
            int letters = (int) Math.min(order.length(), age / 100 + 1);
            String typed = order.substring(0, letters) + (letters < order.length() ? "_" : "");

            var font = Minecraft.getInstance().font;
            int x = graphics.guiWidth() / 2;
            int y = graphics.guiHeight() - 82;
            graphics.drawCenteredString(font, "The Voice", x, y, 0xFF555555);
            graphics.drawCenteredString(font, typed, x, y + 11, 0xFF555555);
        });
    }
}
