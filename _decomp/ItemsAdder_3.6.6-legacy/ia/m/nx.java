// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketContainer;
import net.minecraft.resources.MinecraftKey;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class nX extends PacketAdapter
{
    final /* synthetic */ nU Nk;
    
    nX(final nU nk, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.Nk = nk;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        final PacketContainer packet = packetEvent.getPacket();
        this.Nk.a(packetEvent, packet, ((MinecraftKey)packet.getModifier().read(1)).toString());
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (!this.Nk.bp(packetEvent.getPlayer())) {
            return;
        }
        nH.j(packetEvent.getPlayer(), false);
        packetEvent.setCancelled(true);
    }
}
