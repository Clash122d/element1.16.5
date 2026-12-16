// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.inventory.Inventory;
import org.bukkit.entity.AbstractVillager;
import org.bukkit.inventory.MerchantInventory;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class X extends PacketAdapter
{
    final /* synthetic */ W eR;
    
    X(final W er, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.eR = er;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (packetEvent.isCancelled() || packetEvent.isPlayerTemporary()) {
            return;
        }
        if (G.k().bq.Q(packetEvent.getPlayer()) && R.eE) {
            oV.lq().o(packetEvent);
            return;
        }
        final Inventory topInventory = packetEvent.getPlayer().getOpenInventory().getTopInventory();
        if (!(topInventory instanceof MerchantInventory)) {
            return;
        }
        final boolean b = topInventory.getHolder() != null && topInventory.getHolder() instanceof AbstractVillager;
        if (!b && R.eE) {
            oV.lq().o(packetEvent);
            return;
        }
        if (b && R.eF) {
            oV.lq().o(packetEvent);
        }
    }
}
