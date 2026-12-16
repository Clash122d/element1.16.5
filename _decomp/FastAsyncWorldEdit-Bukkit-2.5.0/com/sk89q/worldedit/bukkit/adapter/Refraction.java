// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.adapter;

public class Refraction
{
    private static final String MOJANG_MAPPED_CLASS_NAME = "net.minecraft.nbt.ListTag";
    private static final boolean IS_MOJANG_MAPPED;
    
    public static String pickName(final String mojangName, final String spigotName) {
        return Refraction.IS_MOJANG_MAPPED ? mojangName : spigotName;
    }
    
    private Refraction() {
    }
    
    static {
        boolean isMojangMapped;
        try {
            Class.forName("net.minecraft.nbt.ListTag", false, Refraction.class.getClassLoader());
            isMojangMapped = true;
        }
        catch (final ClassNotFoundException e) {
            isMojangMapped = false;
        }
        IS_MOJANG_MAPPED = isMojangMapped;
    }
}
