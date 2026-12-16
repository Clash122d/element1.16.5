// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

public enum Environment
{
    NORMAL(0), 
    NETHER(-1), 
    END(1);
    
    private final int id;
    
    private Environment(final int id) {
        this.id = id;
    }
    
    public int id() {
        return this.id;
    }
    
    public static Environment getEnvironmentById(final int id) {
        return switch (id) {
            case 0 -> Environment.NORMAL;
            case 1 -> Environment.END;
            default -> Environment.NETHER;
        };
    }
}
