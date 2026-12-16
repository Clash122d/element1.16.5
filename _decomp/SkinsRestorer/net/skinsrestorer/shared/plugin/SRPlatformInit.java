// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.plugin;

public interface SRPlatformInit
{
    default void checkPluginSupport() {
    }
    
    void initSkinApplier();
    
    void initLoginProfileListener();
    
    void initAdminInfoListener();
    
    default void prePlatformInit() {
    }
}
