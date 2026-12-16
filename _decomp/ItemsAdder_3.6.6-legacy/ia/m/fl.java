// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class fL extends PacketAdapter
{
    final /* synthetic */ fK xC;
    
    fL(final fK xc, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.xC = xc;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (packetEvent.isCancelled() || packetEvent.isPlayerTemporary()) {
            return;
        }
        if (packetEvent.getPacket().getModifier().read(4) == null) {
            ms.a(packetEvent.getPacket(), 4);
        }
    }
}
