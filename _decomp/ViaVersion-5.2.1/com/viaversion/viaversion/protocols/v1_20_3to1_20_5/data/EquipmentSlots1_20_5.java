// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data;

import com.viaversion.viaversion.util.KeyMappings;

public final class EquipmentSlots1_20_5
{
    public static final KeyMappings SLOTS;
    
    public static String idToKey(final int id) {
        return EquipmentSlots1_20_5.SLOTS.idToKey(id);
    }
    
    public static int keyToId(final String enchantment) {
        return EquipmentSlots1_20_5.SLOTS.keyToId(enchantment);
    }
    
    static {
        SLOTS = new KeyMappings(new String[] { "any", "mainhand", "offhand", "hand", "feet", "legs", "chest", "head", "armor", "body" });
    }
}
