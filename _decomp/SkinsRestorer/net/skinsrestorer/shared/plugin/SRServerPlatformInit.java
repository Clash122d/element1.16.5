// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.plugin;

public interface SRServerPlatformInit extends SRPlatformInit
{
    default void initMetricsJoinListener() {
    }
    
    void initPermissions();
    
    void initGUIListener();
    
    void initMessageChannel();
    
    default void postAPIInitHook() {
    }
}
