// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.Event;
import com.comphenix.protocol.wrappers.EnumWrappers$PlayerDigType;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;

class iD extends PacketAdapter
{
    iD(final Plugin plugin, final PacketType... array) {
        super(plugin, array);
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        final EnumWrappers$PlayerDigType enumWrappers$PlayerDigType = packetEvent.getPacket().getPlayerDigTypes().getValues().get(0);
        if ((enumWrappers$PlayerDigType.equals((Object)EnumWrappers$PlayerDigType.DROP_ITEM) || enumWrappers$PlayerDigType.equals((Object)EnumWrappers$PlayerDigType.DROP_ALL_ITEMS)) && !sf.a(new iG(packetEvent.getPlayer()))) {
            packetEvent.setCancelled(true);
            packetEvent.getPlayer().updateInventory();
        }
    }
}
