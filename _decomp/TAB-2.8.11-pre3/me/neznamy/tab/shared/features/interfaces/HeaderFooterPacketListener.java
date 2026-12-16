// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.interfaces;

import me.neznamy.tab.shared.packets.PacketPlayOutPlayerListHeaderFooter;
import me.neznamy.tab.api.TabPlayer;

public interface HeaderFooterPacketListener
{
    boolean onPacketSend(final TabPlayer p0, final PacketPlayOutPlayerListHeaderFooter p1);
}
