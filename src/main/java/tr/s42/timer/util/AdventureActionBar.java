package tr.s42.timer.util;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.minecraft.client.Minecraft;

public final class AdventureActionBar {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    private AdventureActionBar() {}

    public static void sendActionBar(String text) {
        try {
            var player = Minecraft.getInstance().player;
            if (player == null) return;

            Component comp = MINI_MESSAGE.deserialize("<gradient:#54027d:#790699>" + text + "</gradient>");
            player.sendActionBar(comp);
        } catch (Throwable e) {
            System.err.println("Failed to send action bar: " + e.getMessage());
        }
    }
}
