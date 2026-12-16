// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import org.bukkit.entity.Player;

@FunctionalInterface
public interface MapPacketSentCallback
{
    void accept(final Player p0, final int p1, final boolean p2);
}
