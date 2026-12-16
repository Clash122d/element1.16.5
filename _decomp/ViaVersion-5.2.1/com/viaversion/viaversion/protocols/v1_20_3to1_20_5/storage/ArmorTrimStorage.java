// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage;

import com.viaversion.viaversion.util.KeyMappings;
import com.viaversion.viaversion.api.connection.StorableObject;

public final class ArmorTrimStorage implements StorableObject
{
    private static final KeyMappings MATERIALS;
    private static final KeyMappings PATTERNS;
    private KeyMappings trimPatterns;
    private KeyMappings trimMaterials;
    
    public ArmorTrimStorage() {
        this.trimPatterns = ArmorTrimStorage.PATTERNS;
        this.trimMaterials = ArmorTrimStorage.MATERIALS;
    }
    
    public KeyMappings trimPatterns() {
        return this.trimPatterns;
    }
    
    public KeyMappings trimMaterials() {
        return this.trimMaterials;
    }
    
    public void setTrimPatterns(final KeyMappings trimPatterns) {
        this.trimPatterns = trimPatterns;
    }
    
    public void setTrimMaterials(final KeyMappings trimMaterials) {
        this.trimMaterials = trimMaterials;
    }
    
    static {
        MATERIALS = new KeyMappings(new String[] { "amethyst", "copper", "diamond", "emerald", "gold", "iron", "lapis", "netherite", "quartz", "redstone" });
        PATTERNS = new KeyMappings(new String[] { "coast", "dune", "eye", "host", "raiser", "rib", "sentry", "shaper", "silence", "snout", "spire", "tide", "vex", "ward", "wayfinder", "wild" });
    }
}
