// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.luckperms.common.loader;

public interface LoaderBootstrap
{
    void onLoad();
    
    default void onEnable() {
    }
    
    default void onDisable() {
    }
}
