// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute;

public enum AnnotationRetention
{
    ENABLED(true), 
    DISABLED(false);
    
    private final boolean enabled;
    
    private AnnotationRetention(final boolean enabled) {
        this.enabled = enabled;
    }
    
    public static AnnotationRetention of(final boolean enabled) {
        return enabled ? AnnotationRetention.ENABLED : AnnotationRetention.DISABLED;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
}
