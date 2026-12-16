// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class ch extends PacketAdapter
{
    final /* synthetic */ cg ow;
    
    ch(final cg ow, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.ow = ow;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        if (packetEvent.isCancelled()) {
            return;
        }
        if (!ms.k(packetEvent)) {
            return;
        }
        if (iY.Gd) {
            rA.d(() -> this.a(packetEvent2));
        }
        else {
            this.a(packetEvent);
        }
    }
    
    private void a(final PacketEvent packetEvent) {
        final Entity entity = (Entity)packetEvent.getPacket().getEntityModifier(packetEvent.getPlayer().getWorld()).read(0);
        if (!(entity instanceof ArmorStand) || entity instanceof ItemFrame) {
            return;
        }
        if (!kL.d(entity.getType()) && !bx.k(entity)) {
            rA.d(() -> this.ow.ov.a(entity2, packetEvent2.getPlayer(), true));
        }
    }
}
