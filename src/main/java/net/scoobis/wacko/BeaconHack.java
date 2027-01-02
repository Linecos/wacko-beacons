package net.scoobis.wacko;

import java.util.AbstractList;
import java.util.List;
import java.util.function.BooleanSupplier;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;

public final class BeaconHack {
    private BeaconHack() {
    }

    public static boolean validate(Holder<MobEffect> primary, Holder<MobEffect> secondary, int levels) {
        if (primary == null) {
            return secondary == null;
        }
        if (levels < 1 || !allowed(primary)) {
            return false;
        }
        if (secondary != null && (levels < 4 || !allowed(secondary))) {
            return false;
        }
        return true;
    }

    private static boolean allowed(Holder<MobEffect> effect) {
        return effect == MobEffects.SPEED
            || effect == MobEffects.HASTE
            || effect == MobEffects.RESISTANCE
            || effect == MobEffects.JUMP_BOOST
            || effect == MobEffects.STRENGTH
            || effect == MobEffects.REGENERATION;
    }

    public static final class EffectList extends AbstractList<List<Holder<MobEffect>>> {
        private final List<List<Holder<MobEffect>>> vanilla;
        private final List<List<Holder<MobEffect>>> hacked;
        private final BooleanSupplier hackedEnabled;

        public EffectList(
            List<List<Holder<MobEffect>>> vanilla,
            List<List<Holder<MobEffect>>> hacked,
            BooleanSupplier hackedEnabled
        ) {
            this.vanilla = vanilla;
            this.hacked = hacked;
            this.hackedEnabled = hackedEnabled;
        }

        @Override
        public List<Holder<MobEffect>> get(int index) {
            return (hackedEnabled.getAsBoolean() ? hacked : vanilla).get(index);
        }

        @Override
        public int size() {
            return vanilla.size();
        }
    }
}
