// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.interfaces;

import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardObjective;
import me.neznamy.tab.api.TabPlayer;

public interface ObjectivePacketListener
{
    void onPacketSend(final TabPlayer p0, final PacketPlayOutScoreboardObjective p1);
}
