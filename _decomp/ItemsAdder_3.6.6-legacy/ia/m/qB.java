// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.ChatColor;
import org.bukkit.event.Event;
import dev.lone.itemsadder.api.Events.ResourcePackSendEvent;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;

class qb extends PacketAdapter
{
    final /* synthetic */ qf Qp;
    final /* synthetic */ qa Qq;
    
    qb(final qa qq, final Plugin plugin, final ListenerPriority listenerPriority, final PacketType[] array, final qf qp) {
        this.Qq = qq;
        this.Qp = qp;
        super(plugin, listenerPriority, array);
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (this.Qp.QO instanceof qM) {
            return;
        }
        final String s = (String)packetEvent.getPacket().getStrings().read(0);
        final String s2 = (String)packetEvent.getPacket().getStrings().read(1);
        if (s.equals(this.Qp.QO.af(true))) {
            this.Qp.a(packetEvent.getPlayer(), qh.SERVER_SENT);
            if (packetEvent.isAsync()) {
                rA.d(() -> sf.a((Event)new ResourcePackSendEvent(packetEvent2.getPlayer(), s3, s4, true)));
            }
            else {
                sf.a((Event)new ResourcePackSendEvent(packetEvent.getPlayer(), s, s2, true));
            }
        }
        else {
            if (packetEvent.isAsync()) {
                rA.d(() -> sf.a((Event)new ResourcePackSendEvent(packetEvent3.getPlayer(), s5, s6, false)));
            }
            else {
                sf.a((Event)new ResourcePackSendEvent(packetEvent.getPlayer(), s, s2, false));
            }
            if (this.Qq.Qm) {
                if (!R.dI) {
                    packetEvent.setCancelled(true);
                    if (this.Qq.Qk) {
                        ru.dU(" ");
                        ru.dU("Another plugin is trying to load a resourcepack. Please disable it in the other plugin config.");
                        ru.dU("URL: " + ChatColor.GRAY + s);
                        ru.dU("Minecraft only supports 1 server resourcepack.");
                        ru.dU("To use more than 1 resourcepack you have to merge them, please refer to the ItemsAdder wiki");
                        ru.dU("to know how to merge resource packs.");
                        ru.dU(" ");
                    }
                }
                else if (this.Qq.Qk && !this.Qq.Ql) {
                    this.Qq.Ql = true;
                    ru.dV("Another plugin sent a resourcepack. URL: " + ChatColor.GRAY + s);
                    ru.dV("This might cause loading issues.");
                    ru.dV("This warning message will be sent only once.");
                }
            }
        }
    }
}
