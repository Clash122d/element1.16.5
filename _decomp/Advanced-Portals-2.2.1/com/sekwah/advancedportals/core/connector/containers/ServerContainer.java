// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.connector.containers;

import com.sekwah.advancedportals.core.tags.CommandTag;
import java.util.List;
import java.util.UUID;

public interface ServerContainer
{
    WorldContainer getWorld(final String p0);
    
    PlayerContainer getPlayer(final String p0);
    
    PlayerContainer getPlayer(final UUID p0);
    
    List<String> getAllTriggerBlocks();
    
    List<String> getCommonTriggerBlocks();
    
    PlayerContainer[] getPlayers();
    
    void registerOutgoingChannel(final String p0);
    
    void registerIncomingChannel(final String p0);
    
    void dispatchCommand(final UUID p0, final String p1, final CommandTag.CommandLevel p2);
    
    String matchMaterialName(final String p0);
}
