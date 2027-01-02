package net.scoobis.mixin;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.scoobis.wacko.BeaconHack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BeaconBlockEntity.class)
public class ServerBeaconBlockEntityMixin {
    @Inject(method = "validateEffects", at = @At("HEAD"), cancellable = true)
    private static void wackoBeacons$validateEffects(
        Holder<MobEffect> primary,
        Holder<MobEffect> secondary,
        int levels,
        CallbackInfoReturnable<Boolean> cir
    ) {
        cir.setReturnValue(BeaconHack.validate(primary, secondary, levels));
    }
}
