package com.example.autojump;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Client-side timer that makes the player jump every 1.8 minutes (108 seconds = 2160 ticks).
 */
@Mod("autojump")
public final class AutoJumpMod {
    /** 1.8 minutes = 108 seconds = 2160 game ticks. */
    private static final long INTERVAL_TICKS = 2160L;

    private static boolean enabled = true;
    private static long tickCounter = 0L;

    public AutoJumpMod() {
        TickEvent.ClientTickEvent.Pre.BUS.addListener(event -> onClientTick());
    }

    private static void onClientTick() {
        Minecraft mc = Minecraft.getInstance();

        while (AutoJumpKeybinds.TOGGLE_AUTO_JUMP.consumeClick()) {
            enabled = !enabled;
            tickCounter = 0L;
            if (mc.player != null) {
                mc.player.displayClientMessage(Component.literal(
                        enabled ? "Auto Jump enabled" : "Auto Jump disabled"), true);
            }
        }

        if (!enabled || mc.player == null || mc.level == null || mc.isPaused()) {
            return;
        }

        tickCounter++;
        if (tickCounter >= INTERVAL_TICKS) {
            tickCounter = 0L;
            Player player = mc.player;
            if (player.onGround()) {
                player.jumpFromGround();
            }
        }
    }
}
