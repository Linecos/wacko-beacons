package net.scoobis.wacko;

import java.util.List;
import java.util.Objects;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;

public final class BeaconClientHack {
    private static volatile boolean serverModPresent;

    private BeaconClientHack() {
    }

    public static BeaconHack.EffectList createEffectList(
        List<List<Holder<MobEffect>>> vanilla,
        List<List<Holder<MobEffect>>> hacked
    ) {
        return new BeaconHack.EffectList(vanilla, hacked, BeaconClientHack::isServerSupported);
    }

    public static void setServerModPresent(boolean present) {
        serverModPresent = present;
    }

    public static boolean isServerModPresent() {
        return serverModPresent;
    }

    public static boolean isServerSupported() {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft != null && (minecraft.hasSingleplayerServer() || serverModPresent);
    }

    public static boolean isRemoteServer() {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft != null && !minecraft.hasSingleplayerServer();
    }

    /**
     * Mirrors the vanilla 26.4+ server-side BeaconBlockEntity.validateEffects so
     * the client can tell which effect combinations an unmodded remote server
     * will accept.
     */
    public static boolean serverAccepts(Holder<MobEffect> primary, Holder<MobEffect> secondary, int levels) {
        if (secondary != null && levels < 4) {
            return false;
        }
        int requiredPrimary = vanillaRequiredLevels(primary);
        int requiredSecondary = vanillaRequiredLevels(secondary);
        if (requiredPrimary > levels || requiredSecondary > levels) {
            return false;
        }
        if (requiredPrimary >= 4) {
            return false;
        }
        return requiredSecondary == 0 || requiredSecondary >= 4 || Objects.equals(primary, secondary);
    }

    private static int vanillaRequiredLevels(Holder<MobEffect> effect) {
        if (effect == null) {
            return 0;
        }
        if (effect == MobEffects.SPEED || effect == MobEffects.HASTE) {
            return 1;
        }
        if (effect == MobEffects.RESISTANCE || effect == MobEffects.JUMP_BOOST) {
            return 2;
        }
        if (effect == MobEffects.STRENGTH) {
            return 3;
        }
        if (effect == MobEffects.REGENERATION) {
            return 4;
        }
        return Integer.MAX_VALUE;
    }
}
