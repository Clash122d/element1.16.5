// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.adapter;

import java.io.ByteArrayOutputStream;
import java.util.UUID;
import java.util.List;
import me.yic.xconomy.adapter.comp.CPlayer;
import me.yic.xconomy.data.syncdata.PlayerData;

public interface iPlugin
{
    CPlayer getplayer(final PlayerData p0);
    
    boolean getOnlinePlayersisEmpty();
    
    List<UUID> getOnlinePlayersUUIDs();
    
    void broadcastMessage(final String p0);
    
    void runTaskLaterAsynchronously(final Runnable p0, final long p1);
    
    void sendPluginMessage(final String p0, final ByteArrayOutputStream p1);
    
    void registerIncomingPluginChannel(final String p0, final String p1);
    
    void registerOutgoingPluginChannel(final String p0);
    
    void unregisterIncomingPluginChannel(final String p0, final String p1);
    
    void unregisterOutgoingPluginChannel(final String p0);
}
