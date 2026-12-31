package com.example.autojump;

import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("autojump")
public final class AutoJumpClient {
    public AutoJumpClient() {
        RegisterKeyMappingsEvent.BUS.addListener(event -> event.register(AutoJumpKeybinds.TOGGLE_AUTO_JUMP));
    }
}
