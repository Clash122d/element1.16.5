// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold;

public enum TypeValidation
{
    ENABLED(true), 
    DISABLED(false);
    
    private final boolean enabled;
    
    private TypeValidation(final boolean enabled) {
        this.enabled = enabled;
    }
    
    public static TypeValidation of(final boolean enabled) {
        return enabled ? TypeValidation.ENABLED : TypeValidation.DISABLED;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
}
