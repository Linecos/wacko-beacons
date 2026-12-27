package net.scoobis.mixin.client;

import java.util.List;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.scoobis.wacko.BeaconHack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BeaconBlockEntity.class)
public class BeaconBlockEntityMixin {
    @Shadow
    @Final
    @Mutable
    public static List<List<Holder<MobEffect>>> BEACON_EFFECTS;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void wackoBeacons$installEffects(CallbackInfo ci) {
        BEACON_EFFECTS = new BeaconHack.EffectList(BEACON_EFFECTS, List.of(
            List.of(MobEffects.SPEED, MobEffects.HASTE),
            List.of(MobEffects.REGENERATION, MobEffects.RESISTANCE),
            List.of(MobEffects.JUMP_BOOST, MobEffects.STRENGTH),
            List.of(MobEffects.REGENERATION)
        ));
    }

    @Inject(method = "validateEffects", at = @At("HEAD"), cancellable = true)
    private static void wackoBeacons$validateEffects(Holder<MobEffect> primary, Holder<MobEffect> secondary, int levels, CallbackInfoReturnable<Boolean> cir) {
        if (BeaconHack.isSingleplayer()) {
            cir.setReturnValue(BeaconHack.validate(primary, secondary, levels));
        }
    }
}
