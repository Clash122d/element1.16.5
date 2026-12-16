// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import dev.lone.LoneLibs.chat.Comp;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class hG extends PacketAdapter
{
    final /* synthetic */ hF Do;
    
    hG(final hF do1, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.Do = do1;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        final Object ak = iU.aK(packetEvent.getPlayer());
        if (ak != null) {
            packetEvent.getPacket().getModifier().write(2, ak);
            iU.aL(packetEvent.getPlayer());
            return;
        }
        if (R.cQ) {
            packetEvent.getPacket().getModifier().write(2, Comp.componentToNms(hL.g(hH.g(Comp.nmsToComponent(packetEvent.getPacket().getModifier().read(2))))));
        }
    }
}
