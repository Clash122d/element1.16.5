// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.setting;

public interface BooleanSetting
{
    int ordinal();
    
    default boolean defaultState() {
        return false;
    }
}
