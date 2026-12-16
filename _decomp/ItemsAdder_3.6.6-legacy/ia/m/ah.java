// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.entity.Player;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import com.comphenix.protocol.wrappers.EnumWrappers$PlayerAction;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType$Play$Client;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class aH extends PacketAdapter
{
    public aH() {
        super(new PacketAdapter$AdapterParameteters().plugin((Plugin)Main.iU()).listenerPriority(ListenerPriority.MONITOR).types(new PacketType[] { PacketType$Play$Client.ENTITY_ACTION }));
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent2) {
        if (packetEvent2.isCancelled()) {
            return;
        }
        if (packetEvent2.getPacket().getPlayerActions().read(0) == EnumWrappers$PlayerAction.START_SNEAKING) {
            rA.d(() -> {
                packetEvent2.getPlayer();
                ad.Y().removePassenger((LivingEntity)packetContainer.getEntityModifier(player.getWorld()).read(0));
            });
        }
    }
}
