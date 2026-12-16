// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import org.bukkit.configuration.serialization.ConfigurationSerializable;

public interface MultiverseCoreConfig extends ConfigurationSerializable
{
    boolean setConfigProperty(final String p0, final String p1);
    
    void setTeleportCooldown(final int p0);
    
    int getTeleportCooldown();
    
    void setFirstSpawnWorld(final String p0);
    
    String getFirstSpawnWorld();
    
    void setVersion(final int p0);
    
    double getVersion();
    
    void setMessageCooldown(final int p0);
    
    int getMessageCooldown();
    
    void setGlobalDebug(final int p0);
    
    int getGlobalDebug();
    
    void setDisplayPermErrors(final boolean p0);
    
    boolean getDisplayPermErrors();
    
    void setFirstSpawnOverride(final boolean p0);
    
    boolean getFirstSpawnOverride();
    
    void setTeleportIntercept(final boolean p0);
    
    boolean getTeleportIntercept();
    
    void setPrefixChat(final boolean p0);
    
    boolean getPrefixChat();
    
    void setPrefixChatFormat(final String p0);
    
    String getPrefixChatFormat();
    
    void setEnforceAccess(final boolean p0);
    
    boolean getEnforceAccess();
    
    void setUseAsyncChat(final boolean p0);
    
    boolean getUseAsyncChat();
    
    void setSilentStart(final boolean p0);
    
    boolean getSilentStart();
    
    void setUseDefaultPortalSearch(final boolean p0);
    
    boolean isUsingDefaultPortalSearch();
    
    void setPortalSearchRadius(final int p0);
    
    int getPortalSearchRadius();
}
