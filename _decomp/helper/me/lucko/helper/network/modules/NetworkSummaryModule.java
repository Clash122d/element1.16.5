// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.modules;

import me.lucko.helper.command.CommandInterruptException;
import me.lucko.helper.command.context.CommandContext;
import me.lucko.helper.network.Server;
import me.lucko.helper.utils.Tps;
import me.lucko.helper.time.Time;
import java.time.Instant;
import me.lucko.helper.time.DurationFormatter;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Map;
import me.lucko.helper.utils.Players;
import org.bukkit.command.CommandSender;
import me.lucko.helper.Schedulers;
import me.lucko.helper.event.filter.EventFilters;
import me.lucko.helper.Events;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerJoinEvent;
import me.lucko.helper.Commands;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.TerminableConsumer;
import me.lucko.helper.messaging.InstanceData;
import me.lucko.helper.network.Network;
import me.lucko.helper.terminable.module.TerminableModule;

public class NetworkSummaryModule implements TerminableModule
{
    private final Network network;
    private final InstanceData instanceData;
    private final String[] commandAliases;
    
    public NetworkSummaryModule(final Network network, final InstanceData instanceData) {
        this(network, instanceData, new String[] { "networksummary", "netsum" });
    }
    
    public NetworkSummaryModule(final Network network, final InstanceData instanceData, final String[] commandAliases) {
        this.network = network;
        this.instanceData = instanceData;
        this.commandAliases = commandAliases;
    }
    
    @Override
    public void setup(@Nonnull final TerminableConsumer consumer) {
        Commands.create().assertPermission("helper.networksummary").handler(c -> this.sendSummary(c.sender())).registerAndBind(consumer, this.commandAliases);
        Events.subscribe(PlayerJoinEvent.class, EventPriority.MONITOR).filter(EventFilters.playerHasPermission("helper.networksummary.onjoin")).handler(e -> Schedulers.sync().runLater(() -> this.sendSummary((CommandSender)e.getPlayer()), 1L)).bindWith(consumer);
    }
    
    public void sendSummary(final CommandSender sender) {
        Players.msg(sender, "&7[&anetwork&7] &f< Network summary >.");
        Players.msg(sender, "&7[&anetwork&7] &7" + this.network.getOverallPlayerCount() + " total players online.");
        Players.msg(sender, "&7[&anetwork&7]");
        this.network.getServers().entrySet().stream().sorted((Comparator<? super Object>)Map.Entry.comparingByKey()).map((Function<? super Object, ?>)Map.Entry::getValue).forEach(server -> {
            final String id = (server.getId().equals(this.instanceData.getId()) ? "&a" : "&b") + server.getId();
            if (!server.isOnline()) {
                final long lastPing = server.getLastPing();
                if (lastPing != 0L) {
                    final String lastSeen = DurationFormatter.CONCISE.format(Time.diffToNow(Instant.ofEpochMilli(lastPing)));
                    Players.msg(sender, "&7[&anetwork&7] " + id + " &7- last online " + lastSeen + " ago");
                }
            }
            else {
                final Tps tps = server.getMetadata("tps", Tps.class);
                String tpsInfo = "";
                if (tps != null) {
                    tpsInfo = " &7- " + tps.toFormattedString();
                }
                Players.msg(sender, "&7[&anetwork&7] " + id + " &7- &b" + server.getOnlinePlayers().size() + "&7/" + server.getMaxPlayers() + tpsInfo);
            }
        });
    }
}
