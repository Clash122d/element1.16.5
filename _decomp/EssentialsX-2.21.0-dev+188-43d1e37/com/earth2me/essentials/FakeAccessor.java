// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;

public interface FakeAccessor
{
    void onPlayerJoin(final PlayerJoinEvent event);
    
    void getUser(final Player player);
}
