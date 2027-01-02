package net.scoobis.mixin.client;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;
import net.scoobis.wacko.BeaconClientHack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.client.gui.screens.inventory.BeaconScreen$BeaconPowerButton")
abstract class BeaconScreenButtonMixin extends AbstractWidget {
    @Shadow
    @Final
    private boolean isPrimary;

    protected BeaconScreenButtonMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Inject(method = "updateStatus", at = @At("TAIL"))
    private void wackoBeacons$unlockButton(int level, CallbackInfo ci) {
        if (BeaconClientHack.isServerSupported()) {
            this.active = this.isPrimary ? level >= 1 : level >= 4;
        }
    }
}
