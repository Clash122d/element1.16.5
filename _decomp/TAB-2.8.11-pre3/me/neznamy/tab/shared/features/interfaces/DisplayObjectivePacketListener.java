// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.interfaces;

import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardDisplayObjective;
import me.neznamy.tab.api.TabPlayer;

public interface DisplayObjectivePacketListener
{
    boolean onPacketSend(final TabPlayer p0, final PacketPlayOutScoreboardDisplayObjective p1);
}
