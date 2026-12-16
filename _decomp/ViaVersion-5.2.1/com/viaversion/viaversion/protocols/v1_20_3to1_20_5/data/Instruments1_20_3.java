// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data;

import com.viaversion.viaversion.util.KeyMappings;

public final class Instruments1_20_3
{
    private static final KeyMappings MAPPINGS;
    
    public static String idToKey(final int id) {
        return Instruments1_20_3.MAPPINGS.idToKey(id);
    }
    
    public static int keyToId(final String name) {
        return Instruments1_20_3.MAPPINGS.keyToId(name);
    }
    
    static {
        MAPPINGS = new KeyMappings(new String[] { "ponder_goat_horn", "sing_goat_horn", "seek_goat_horn", "feel_goat_horn", "admire_goat_horn", "call_goat_horn", "yearn_goat_horn", "dream_goat_horn" });
    }
}
