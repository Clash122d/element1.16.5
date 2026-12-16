// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;
import lombok.Generated;
import org.bukkit.potion.PotionEffectType;
import java.util.Set;

public final class PotionEffectUtils
{
    private static final Set<PotionEffectType> HARMFUL_EFFECT;
    
    public static boolean isHarmfulEffect(final PotionEffectType potionEffectType) {
        return PotionEffectUtils.HARMFUL_EFFECT.contains(potionEffectType);
    }
    
    @Generated
    private PotionEffectUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        HARMFUL_EFFECT = (Set)ImmutableSet.of((Object)PotionEffectType.BLINDNESS, (Object)PotionEffectType.CONFUSION, (Object)PotionEffectType.HARM, (Object)PotionEffectType.HUNGER, (Object)PotionEffectType.POISON, (Object)PotionEffectType.SLOW, (Object[])new PotionEffectType[] { PotionEffectType.SLOW_DIGGING, PotionEffectType.WEAKNESS, PotionEffectType.WITHER });
    }
}
