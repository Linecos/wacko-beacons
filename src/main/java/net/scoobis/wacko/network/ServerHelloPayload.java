package net.scoobis.wacko.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public final class ServerHelloPayload implements CustomPacketPayload {
    public static final Identifier ID = Identifier.fromNamespaceAndPath("wacko-beacons", "server_hello");
    public static final Type<ServerHelloPayload> TYPE = new Type<>(ID);
    public static final ServerHelloPayload INSTANCE = new ServerHelloPayload();
    public static final StreamCodec<RegistryFriendlyByteBuf, ServerHelloPayload> CODEC =
        StreamCodec.<RegistryFriendlyByteBuf, ServerHelloPayload>unit(INSTANCE);

    private ServerHelloPayload() {
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
