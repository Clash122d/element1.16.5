// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data;

import com.viaversion.viaversion.util.KeyMappings;

public final class Enchantments1_20_5
{
    public static final KeyMappings ENCHANTMENTS;
    
    public static String idToKey(final int id) {
        return Enchantments1_20_5.ENCHANTMENTS.idToKey(id);
    }
    
    public static int keyToId(final String enchantment) {
        return Enchantments1_20_5.ENCHANTMENTS.keyToId(enchantment);
    }
    
    static {
        ENCHANTMENTS = new KeyMappings(new String[] { "protection", "fire_protection", "feather_falling", "blast_protection", "projectile_protection", "respiration", "aqua_affinity", "thorns", "depth_strider", "frost_walker", "binding_curse", "soul_speed", "swift_sneak", "sharpness", "smite", "bane_of_arthropods", "knockback", "fire_aspect", "looting", "sweeping_edge", "efficiency", "silk_touch", "unbreaking", "fortune", "power", "punch", "flame", "infinity", "luck_of_the_sea", "lure", "loyalty", "impaling", "riptide", "channeling", "multishot", "quick_charge", "piercing", "density", "breach", "wind_burst", "mending", "vanishing_curse" });
    }
}
