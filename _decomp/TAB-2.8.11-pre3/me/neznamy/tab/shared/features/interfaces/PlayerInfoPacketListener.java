// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.interfaces;

import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import me.neznamy.tab.api.TabPlayer;

public interface PlayerInfoPacketListener extends Feature
{
    void onPacketSend(final TabPlayer p0, final PacketPlayOutPlayerInfo p1);
}
