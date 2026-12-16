// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.modules;

import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import me.lucko.helper.utils.Players;
import me.lucko.helper.network.event.NetworkEvent;
import me.lucko.helper.eventbus.EventBus;
import me.lucko.helper.network.event.ServerDisconnectEvent;
import me.lucko.helper.eventbus.Subscribers;
import me.lucko.helper.network.event.ServerConnectEvent;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.TerminableConsumer;
import me.lucko.helper.network.Network;
import me.lucko.helper.terminable.module.TerminableModule;

public class NetworkStatusModule implements TerminableModule
{
    private final Network network;
    
    public NetworkStatusModule(final Network network) {
        this.network = network;
    }
    
    @Override
    public void setup(@Nonnull final TerminableConsumer consumer) {
        final EventBus<NetworkEvent> bus = this.network.getEventBus();
        Subscribers.register(bus, ServerConnectEvent.class, event -> broadcast("&7[&anetwork&7] &b" + event.getId() + " &7connected.")).bindWith(consumer);
        Subscribers.register(bus, ServerDisconnectEvent.class, event -> {
            if (event.getReason() != null && !event.getReason().isEmpty()) {
                broadcast("&7[&anetwork&7] &b" + event.getId() + " &7disconnected. (reason: " + event.getReason() + ")");
            }
            else {
                broadcast("&7[&anetwork&7] &b" + event.getId() + " &7disconnected. (reason unknown)");
            }
        }).bindWith(consumer);
    }
    
    private static void broadcast(final String message) {
        Players.stream().filter(p -> p.hasPermission("helper.networkstatus.alerts")).forEach(p -> Players.msg((CommandSender)p, message));
    }
}
