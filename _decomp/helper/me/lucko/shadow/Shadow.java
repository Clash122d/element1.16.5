// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

public interface Shadow
{
    Class<? extends Shadow> getShadowClass();
    
    Object getShadowTarget();
}
