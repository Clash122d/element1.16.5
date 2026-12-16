// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.b;

import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import org.bukkit.entity.Player;
import com.comphenix.protocol.events.PacketContainer;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.context.StringRange;
import java.util.List;
import eu.nononitas.plhidepro.b.c;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import eu.nononitas.plhidepro.PlHidePro;
import com.comphenix.protocol.injector.temporary.TemporaryPlayer;
import eu.nononitas.plhidepro.a;
import eu.nononitas.plhidepro.spigot.PlHideProSpigot;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.ListenerOptions;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import org.bukkit.plugin.Plugin;
import java.util.UUID;
import java.util.HashMap;
import com.comphenix.protocol.events.PacketAdapter;

public class f extends PacketAdapter
{
    private final HashMap<UUID, String> a;
    
    public f(final Plugin plugin, final ListenerPriority listenerPriority, final Iterable<? extends PacketType> iterable, final ListenerOptions... array) {
        super(plugin, listenerPriority, (Iterable)iterable, array);
        this.a = new HashMap<UUID, String>();
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        if (packetEvent.getPacketType() == PacketType.Play.Client.TAB_COMPLETE) {
            if (PlHideProSpigot.a()) {
                return;
            }
            if (packetEvent.getPlayer() == null) {
                eu.nononitas.plhidepro.a.a().a("Failed to read tabcomplete receive: Player is null");
                packetEvent.setCancelled(true);
                return;
            }
            if (packetEvent.getPlayer() instanceof TemporaryPlayer) {
                eu.nononitas.plhidepro.a.a().a("Failed to read tabcomplete receive: Player is temporary");
                packetEvent.setCancelled(true);
                return;
            }
            if (PlHideProSpigot.d()) {
                this.a.put(packetEvent.getPlayer().getUniqueId(), ((String)packetEvent.getPacket().getSpecificModifier((Class)String.class).read(0)).toLowerCase());
            }
            else {
                this.a.put(packetEvent.getPlayer().getUniqueId(), packetEvent.getPacket().getModifier().read(1).toString().toLowerCase());
            }
        }
    }
    
    public void onPacketSending(final PacketEvent packetEvent) {
        if (PlHideProSpigot.a()) {
            return;
        }
        if (packetEvent.getPlayer() == null) {
            eu.nononitas.plhidepro.a.a().a("Failed to edit tabcomplete send: Player is null");
            packetEvent.setCancelled(true);
            return;
        }
        final PacketContainer packet = packetEvent.getPacket();
        if (packetEvent.getPacketType() == PacketType.Play.Server.TAB_COMPLETE) {
            final Player player = packetEvent.getPlayer();
            if (!PlHidePro.a().isRegistered(player)) {
                packetEvent.setCancelled(true);
                PlHideProSpigot.e().getLogger().warning(String.format("Received a tabcompletion request from %s even though he is not registered. Aborting completion", player.getName()));
                return;
            }
            final PlHidePlayer plHidePlayer = PlHidePro.a().getPlHidePlayer(player);
            final String s = this.a.get(player.getUniqueId());
            if (PlHideProSpigot.d()) {
                if (!s.startsWith("/")) {
                    return;
                }
                final ArrayList list = new ArrayList<String>(Arrays.asList((String[])packet.getSpecificModifier((Class)String[].class).read(0)));
                new c(plHidePlayer, s, (List<String>)list).a().b();
                packet.getSpecificModifier((Class)String[].class).write(0, (Object)list.toArray(new String[list.size()]));
            }
            else {
                final boolean b = !s.startsWith("/");
                final String substring = s.substring(1);
                final StringRange stringRange = new StringRange(substring.lastIndexOf(" ") + 2, substring.length() + 1);
                final List list2 = ((Suggestions)packet.getModifier().read(1)).getList();
                final ArrayList list3 = new ArrayList();
                list2.forEach(suggestion -> list4.add(suggestion.getText()));
                final c c = new c(plHidePlayer, substring, list3);
                if (b) {
                    c.a();
                }
                c.b();
                list2.clear();
                list3.forEach(s2 -> list5.add(new Suggestion(stringRange2, s2)));
                if (list2.isEmpty()) {
                    packetEvent.setCancelled(true);
                }
                packet.getModifier().write(1, (Object)new Suggestions(stringRange, list2));
            }
        }
    }
}
