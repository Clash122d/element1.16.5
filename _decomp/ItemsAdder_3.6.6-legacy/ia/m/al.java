// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class aL extends PacketAdapter
{
    public aL() {
        super(new PacketAdapter$AdapterParameteters().plugin((Plugin)Main.iU()).listenerPriority(ListenerPriority.HIGHEST).types(new PacketType[] { PacketType$Play$Server.RESPAWN }));
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (packetEvent.isCancelled()) {
            return;
        }
        ad.Y().z(packetEvent.getPlayer());
    }
}
