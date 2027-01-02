package net.scoobis.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSetBeaconPacket;
import net.minecraft.world.inventory.BeaconMenu;
import net.scoobis.wacko.BeaconClientHack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * A vanilla 26.4+ server only accepts beacon effects up to its own rules and
 * rejects the extra combinations the client-side hack unlocks. On remote
 * servers without this mod, drop those packets instead of sending them.
 */
@Mixin(ClientCommonPacketListenerImpl.class)
abstract class BeaconPacketGuardMixin {
    @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;)V", at = @At("HEAD"), cancellable = true)
    private void wackoBeacons$dropRejectedBeaconEffects(Packet<?> packet, CallbackInfo ci) {
        if (!(packet instanceof ServerboundSetBeaconPacket beacon)
            || !BeaconClientHack.isRemoteServer()
            || BeaconClientHack.isServerModPresent()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || !(minecraft.player.containerMenu instanceof BeaconMenu menu)) {
            return;
        }
        boolean accepted = BeaconClientHack.serverAccepts(
            beacon.primary().orElse(null), beacon.secondary().orElse(null), menu.getLevels());
        if (!accepted) {
            minecraft.player.sendOverlayMessage(
                Component.literal("Wacko Beacons: 服务器不接受该信标效果组合，未发送"));
            ci.cancel();
        }
    }
}
