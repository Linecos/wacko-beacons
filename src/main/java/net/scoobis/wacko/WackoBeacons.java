package net.scoobis.wacko;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.scoobis.wacko.network.ServerHelloPayload;

public final class WackoBeacons implements ModInitializer {
    @Override
    public void onInitialize() {
        PayloadTypeRegistry.clientboundPlay().register(ServerHelloPayload.TYPE, ServerHelloPayload.CODEC);

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer player = handler.player;
            if (ServerPlayNetworking.canSend(player, ServerHelloPayload.TYPE)) {
                ServerPlayNetworking.send(player, ServerHelloPayload.INSTANCE);
            }
        });
    }
}
