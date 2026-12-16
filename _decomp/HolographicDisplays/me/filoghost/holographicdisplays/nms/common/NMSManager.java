// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.common;

import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.nms.common.entity.ClickableNMSPacketEntity;
import me.filoghost.holographicdisplays.nms.common.entity.ItemNMSPacketEntity;
import me.filoghost.holographicdisplays.nms.common.entity.TextNMSPacketEntity;

public interface NMSManager
{
    TextNMSPacketEntity newTextPacketEntity();
    
    ItemNMSPacketEntity newItemPacketEntity();
    
    ClickableNMSPacketEntity newClickablePacketEntity();
    
    void injectPacketListener(final Player p0, final PacketListener p1);
    
    void uninjectPacketListener(final Player p0);
}
