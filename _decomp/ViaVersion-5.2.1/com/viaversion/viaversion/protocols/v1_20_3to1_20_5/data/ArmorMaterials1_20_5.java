// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data;

import com.viaversion.viaversion.util.KeyMappings;

public final class ArmorMaterials1_20_5
{
    private static final KeyMappings MATERIALS;
    
    public static String idToKey(final int id) {
        return ArmorMaterials1_20_5.MATERIALS.idToKey(id);
    }
    
    public static int keyToId(final String material) {
        return ArmorMaterials1_20_5.MATERIALS.keyToId(material);
    }
    
    static {
        MATERIALS = new KeyMappings(new String[] { "leather", "chainmail", "iron", "gold", "diamond", "turtle", "netherite", "armadillo" });
    }
}
