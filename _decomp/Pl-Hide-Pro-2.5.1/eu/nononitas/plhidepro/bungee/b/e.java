// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.b;

import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.b.c;
import eu.nononitas.plhidepro.PlHidePro;
import net.md_5.bungee.api.event.TabCompleteResponseEvent;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.event.EventHandler;
import java.util.List;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.TabCompleteEvent;
import java.util.UUID;
import java.util.HashMap;
import net.md_5.bungee.api.plugin.Listener;

public class e implements Listener
{
    private final HashMap<UUID, String> a;
    
    public e() {
        this.a = new HashMap<UUID, String>();
    }
    
    @EventHandler
    public void a(final TabCompleteEvent tabCompleteEvent) {
        final ProxiedPlayer proxiedPlayer = (ProxiedPlayer)tabCompleteEvent.getSender();
        this.a.put(proxiedPlayer.getUniqueId(), tabCompleteEvent.getCursor());
        if (tabCompleteEvent.getSuggestions().isEmpty()) {
            return;
        }
        this.a(proxiedPlayer, tabCompleteEvent.getSuggestions());
    }
    
    @EventHandler
    public void a(final PlayerDisconnectEvent playerDisconnectEvent) {
        this.a.remove(playerDisconnectEvent.getPlayer().getUniqueId());
    }
    
    @EventHandler
    public void a(final TabCompleteResponseEvent tabCompleteResponseEvent) {
        this.a((ProxiedPlayer)tabCompleteResponseEvent.getReceiver(), tabCompleteResponseEvent.getSuggestions());
    }
    
    private void a(final ProxiedPlayer proxiedPlayer, final List<String> list) {
        final String s = this.a.get(proxiedPlayer.getUniqueId());
        if (s.startsWith("/")) {
            if (!PlHidePro.a().isRegistered(proxiedPlayer)) {
                list.clear();
                PlHidePro.b().c(String.format("Received a tabcompletion request from %s even though he is not registered. Aborting completion", proxiedPlayer.getName()));
                return;
            }
            final PlHidePlayer plHidePlayer = PlHidePro.a().getPlHidePlayer(proxiedPlayer);
            c a;
            if (proxiedPlayer.getPendingConnection().getVersion() >= 393) {
                a = new c(plHidePlayer, s.replaceFirst("/", ""), list);
            }
            else {
                a = new c(plHidePlayer, s, list).a();
            }
            a.b();
        }
        else {
            if (proxiedPlayer.getPendingConnection().getVersion() >= 393) {
                list.clear();
                return;
            }
            list.removeIf(s2 -> s2.startsWith("/"));
        }
    }
}
