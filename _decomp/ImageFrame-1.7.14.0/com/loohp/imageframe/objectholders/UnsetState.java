// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

public interface UnsetState extends PreferenceState
{
    default boolean isUnset() {
        return this.name().equals("UNSET");
    }
}
