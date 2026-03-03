package com.example.mcmodtest.client;

import net.fabricmc.api.ClientModInitializer;
import com.example.mcmodtest.McModTest;

public class McModTestClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // This entrypoint is suitable for setting up client-specific logic,
        // such as rendering and GUI handling.
        McModTest.LOGGER.info("McModTest client initialized!");
    }
}
