// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.wrappers.EnumWrappers$PlayerDigType;
import com.comphenix.protocol.wrappers.BlockPosition;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class cz extends PacketAdapter
{
    final /* synthetic */ cx pp;
    
    cz(final cx pp, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.pp = pp;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        if (packetEvent.isCancelled() || packetEvent.isPlayerTemporary()) {
            return;
        }
        final PacketContainer packet = packetEvent.getPacket();
        final Player player = packetEvent.getPlayer();
        final BlockPosition blockPosition = packet.getBlockPositionModifier().getValues().get(0);
        if (!rs.a(blockPosition, player.getWorld())) {
            ru.dV("Player " + player.getName() + " tried to dig a block in an unloaded chunk: " + blockPosition);
            return;
        }
        switch (cA.pq[((EnumWrappers$PlayerDigType)packet.getPlayerDigTypes().read(0)).ordinal()]) {
            case 1: {
                this.pp.pn.computeIfAbsent(player, player2 -> new cB(blockPosition2, player2.getWorld())).a(blockPosition);
                break;
            }
            case 2:
            case 3: {
                this.pp.pn.remove(player);
                break;
            }
        }
    }
}
