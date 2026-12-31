package com.example.autojump;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;

public final class AutoJumpKeybinds {
    public static final KeyMapping TOGGLE_AUTO_JUMP = new KeyMapping(
            "key.autojump.toggle",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_J,
            KeyMapping.Category.MISC,
            0
    );

    private AutoJumpKeybinds() {
    }
}
