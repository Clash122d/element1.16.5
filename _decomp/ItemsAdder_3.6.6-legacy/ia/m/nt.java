// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketContainer;
import net.minecraft.server.v1_16_R3.MinecraftKey;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class nT extends PacketAdapter
{
    final /* synthetic */ nQ Nh;
    
    nT(final nQ nh, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.Nh = nh;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        final PacketContainer packet = packetEvent.getPacket();
        this.Nh.a(packetEvent, packet, ((MinecraftKey)packet.getModifier().read(1)).toString());
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (!this.Nh.bp(packetEvent.getPlayer())) {
            return;
        }
        nH.j(packetEvent.getPlayer(), false);
        packetEvent.setCancelled(true);
    }
}
