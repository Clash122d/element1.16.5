// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.api;

import java.util.Set;

public interface Scoreboard
{
    void unregister(final TabPlayer p0);
    
    void register(final TabPlayer p0);
    
    String getName();
    
    Set<TabPlayer> getRegisteredUsers();
}
