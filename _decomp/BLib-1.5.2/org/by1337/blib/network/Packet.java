// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.network;

import org.by1337.blib.world.BLocation;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;

@Deprecated(forRemoval = true)
public interface Packet
{
    void send(@NotNull final Player p0);
    
    void sendAll();
    
    void sendNearby(@NotNull final BLocation p0, final int p1);
}
