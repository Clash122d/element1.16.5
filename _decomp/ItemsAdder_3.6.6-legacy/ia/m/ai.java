// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.function.Consumer;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.util.Vector;
import dev.lone.itemsadder.Core.OtherPlugins.Citizens.CitizensHook;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType$Play$Client;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class aI extends PacketAdapter
{
    public aI() {
        super(new PacketAdapter$AdapterParameteters().plugin((Plugin)Main.iU()).listenerPriority(ListenerPriority.MONITOR).types(new PacketType[] { PacketType$Play$Client.USE_ENTITY }));
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        if (packetEvent.isCancelled() || packetEvent.isPlayerTemporary()) {
            return;
        }
        this.a(packetEvent.getPacket(), ag -> {
            if (!ad.Y().b((LivingEntity)packetEvent2.getPlayer(), ag)) {
                if (!(!ag.gv.bD())) {
                    if (!packetEvent2.getPlayer().equals(ag.aF())) {
                        if (ms.k(packetEvent2)) {
                            rA.d(() -> mW.kN().g(packetEvent3.getPlayer(), (Entity)ag2.aF()));
                        }
                        else if (Main.Ar && CitizensHook.isNPC(ag.aF())) {
                            this.a(packetEvent2, ag);
                        }
                        else {
                            this.a(packetEvent2, ag);
                            if (ag.fR.hh && ag.bd() && !packetEvent2.getPlayer().isSneaking() && !ad.Y().b((LivingEntity)packetEvent2.getPlayer())) {
                                rA.d(() -> {
                                    if (!ad.Y().a((LivingEntity)packetEvent4.getPlayer(), ag3)) {
                                        packetEvent4.getPlayer().sendMessage("All mount bones are occupied!");
                                    }
                                });
                            }
                        }
                    }
                }
            }
        });
    }
    
    private void a(final PacketEvent packetEvent, final ag ag) {
        rA.d(() -> {
            final Vector vector = (Vector)packetEvent2.getPacket().getVectors().readSafely(0);
            if (vector == null) {
                mW.kN().i(packetEvent2.getPlayer(), (Entity)ag2.aF());
            }
            else {
                mW.kN().a(packetEvent2.getPlayer(), (Entity)ag2.aF(), vector);
            }
        });
    }
    
    private void a(final PacketContainer packetContainer, final Consumer<ag> consumer) {
        final ag d = ad.Y().d((int)packetContainer.getIntegers().read(0));
        if (d != null && d.aF() != null) {
            consumer.accept(d);
        }
    }
}
