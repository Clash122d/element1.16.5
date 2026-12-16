// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers.ping;

import com.comphenix.protocol.wrappers.WrappedServerPing;
import com.comphenix.protocol.wrappers.WrappedGameProfile;
import com.google.common.collect.ImmutableList;
import com.comphenix.protocol.wrappers.WrappedChatComponent;

public interface ServerPingImpl extends Cloneable
{
    WrappedChatComponent getMotD();
    
    void setMotD(final WrappedChatComponent p0);
    
    int getPlayersMaximum();
    
    void setPlayersMaximum(final int p0);
    
    int getPlayersOnline();
    
    void setPlayersOnline(final int p0);
    
    ImmutableList<WrappedGameProfile> getPlayers();
    
    void setPlayers(final Iterable<? extends WrappedGameProfile> p0);
    
    String getVersionName();
    
    void setVersionName(final String p0);
    
    int getVersionProtocol();
    
    void setVersionProtocol(final int p0);
    
    WrappedServerPing.CompressedImage getFavicon();
    
    void setFavicon(final WrappedServerPing.CompressedImage p0);
    
    boolean isEnforceSecureChat();
    
    void setEnforceSecureChat(final boolean p0);
    
    void resetPlayers();
    
    void resetVersion();
    
    default boolean isChatPreviewEnabled() {
        return false;
    }
    
    default void setChatPreviewEnabled(final boolean enabled) {
    }
    
    boolean arePlayersVisible();
    
    void setPlayersVisible(final boolean p0);
    
    String getJson();
    
    Object getHandle();
}
