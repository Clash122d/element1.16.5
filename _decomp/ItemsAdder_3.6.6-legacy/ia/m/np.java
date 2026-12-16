// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketContainer;
import net.minecraft.server.v1_15_R1.MinecraftKey;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class nP extends PacketAdapter
{
    final /* synthetic */ nM MZ;
    
    nP(final nM mz, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.MZ = mz;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        final PacketContainer packet = packetEvent.getPacket();
        this.MZ.a(packetEvent, packet, ((MinecraftKey)packet.getModifier().read(1)).toString());
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (!this.MZ.bp(packetEvent.getPlayer())) {
            return;
        }
        nH.j(packetEvent.getPlayer(), false);
        packetEvent.setCancelled(true);
    }
}
