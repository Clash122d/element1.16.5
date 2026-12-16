// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.libs.gson;

public interface ExclusionStrategy
{
    boolean shouldSkipField(final FieldAttributes p0);
    
    boolean shouldSkipClass(final Class<?> p0);
}
