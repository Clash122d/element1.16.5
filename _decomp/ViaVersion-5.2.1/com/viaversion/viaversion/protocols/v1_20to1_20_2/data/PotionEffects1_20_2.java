// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20to1_20_2.data;

import com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap;

public final class PotionEffects1_20_2
{
    private static final Object2IntMap<String> KEY_TO_ID;
    private static final String[] POTION_EFFECTS;
    
    public static String idToKey(final int id) {
        return (id >= 0 && id < PotionEffects1_20_2.POTION_EFFECTS.length) ? Key.namespaced(PotionEffects1_20_2.POTION_EFFECTS[id]) : null;
    }
    
    public static String idToKeyOrLuck(final int id) {
        return (id >= 0 && id < PotionEffects1_20_2.POTION_EFFECTS.length) ? Key.namespaced(PotionEffects1_20_2.POTION_EFFECTS[id]) : "minecraft:luck";
    }
    
    public static int keyToId(final String key) {
        return PotionEffects1_20_2.KEY_TO_ID.getInt(Key.stripMinecraftNamespace(key));
    }
    
    static {
        KEY_TO_ID = new Object2IntOpenHashMap<String>();
        POTION_EFFECTS = new String[] { "speed", "slowness", "haste", "mining_fatigue", "strength", "instant_health", "instant_damage", "jump_boost", "nausea", "regeneration", "resistance", "fire_resistance", "water_breathing", "invisibility", "blindness", "night_vision", "hunger", "weakness", "poison", "wither", "health_boost", "absorption", "saturation", "glowing", "levitation", "luck", "unluck", "slow_falling", "conduit_power", "dolphins_grace", "bad_omen", "hero_of_the_village", "darkness" };
        for (int i = 0; i < PotionEffects1_20_2.POTION_EFFECTS.length; ++i) {
            final String effect = PotionEffects1_20_2.POTION_EFFECTS[i];
            PotionEffects1_20_2.KEY_TO_ID.put(effect, i);
        }
        PotionEffects1_20_2.KEY_TO_ID.defaultReturnValue(-1);
    }
}
