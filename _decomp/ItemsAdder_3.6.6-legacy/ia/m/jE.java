// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class je extends PacketAdapter
{
    final /* synthetic */ jd Gx;
    
    je(final jd gx, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.Gx = gx;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (packetEvent.isCancelled() || packetEvent.isPlayerTemporary()) {
            return;
        }
        if (jd.Gw.contains(packetEvent.getPacket().getIntegers().read(0))) {
            if (packetEvent.getPacket().getType() == PacketType$Play$Server.ENTITY_METADATA) {
                kL.ks().a(packetEvent, true);
            }
            else {
                if (ms.h(packetEvent.getPacket())) {
                    return;
                }
                packetEvent.setCancelled(true);
            }
        }
    }
}
