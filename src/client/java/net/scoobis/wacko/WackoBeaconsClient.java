package net.scoobis.wacko;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.scoobis.wacko.network.ServerHelloPayload;

public final class WackoBeaconsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(
            ServerHelloPayload.TYPE,
            (payload, context) -> BeaconClientHack.setServerModPresent(true)
        );
        ClientPlayConnectionEvents.DISCONNECT.register(
            (handler, client) -> BeaconClientHack.setServerModPresent(false)
        );
    }
}
