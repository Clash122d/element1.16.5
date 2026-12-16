// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.modules;

import me.lucko.helper.command.CommandInterruptException;
import me.lucko.helper.command.context.CommandContext;
import me.lucko.helper.utils.Players;
import java.util.Collection;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.LinkedHashMap;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import me.lucko.helper.network.Server;
import java.util.Comparator;
import me.lucko.helper.profiles.Profile;
import java.util.List;
import java.util.Map;
import me.lucko.helper.Commands;
import javax.annotation.Nonnull;
import me.lucko.helper.terminable.TerminableConsumer;
import me.lucko.helper.network.Network;
import me.lucko.helper.terminable.module.TerminableModule;

public class FindCommandModule implements TerminableModule
{
    private final Network network;
    private final String[] commandAliases;
    
    public FindCommandModule(final Network network) {
        this(network, new String[] { "find" });
    }
    
    public FindCommandModule(final Network network, final String[] commandAliases) {
        this.network = network;
        this.commandAliases = commandAliases;
    }
    
    @Override
    public void setup(@Nonnull final TerminableConsumer consumer) {
        Commands.create().assertPermission("helper.find").handler(c -> {
            final String player = c.arg(0).parseOrFail(String.class).toLowerCase();
            final Map<String, List<Profile>> matches = this.network.getServers().entrySet().stream().sorted((Comparator<? super Object>)Map.Entry.comparingByKey()).collect((Collector<? super Object, ?, Map<String, List<Profile>>>)Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, s -> s.getValue().getOnlinePlayers().values().stream().filter(p -> p.getName().isPresent() && p.getName().get().toLowerCase().contains(player)).sorted(Comparator.comparing(p -> p.getName().get())).collect((Collector<? super Profile, ?, List<? super Profile>>)Collectors.toList()), (l1, l2) -> Stream.concat((Stream<?>)l1.stream(), (Stream<?>)l2.stream()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), (Supplier<R>)LinkedHashMap::new));
            matches.values().removeIf(Collection::isEmpty);
            if (matches.isEmpty()) {
                Players.msg(c.sender(), "&7[&anetwork&7] &7No players found matching '&f" + player + "&7'.");
            }
            else {
                Players.msg(c.sender(), "&7[&anetwork&7] &7Player search results for '&f" + player + "&7':");
                matches.forEach((server, profiles) -> profiles.forEach(profile -> Players.msg(c.sender(), "&7[&anetwork&7] &f> &2" + profile.getName().orElse(profile.getUniqueId().toString()) + " &7connected to &2" + server)));
            }
        }).registerAndBind(consumer, this.commandAliases);
    }
}
