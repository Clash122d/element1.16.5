// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.version;

public enum MinecraftPlatform
{
    CRAFTBUKKIT("CraftBukkit"), 
    GLOWSTONE("Glowstone"), 
    PAPER("Paper");
    
    private final String name;
    
    private MinecraftPlatform(final String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
}
