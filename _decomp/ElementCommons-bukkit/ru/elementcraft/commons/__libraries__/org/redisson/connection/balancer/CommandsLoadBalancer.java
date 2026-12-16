// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.balancer;

import org.slf4j.LoggerFactory;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Iterator;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import java.util.List;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.Map;
import org.slf4j.Logger;

public class CommandsLoadBalancer extends RoundRobinLoadBalancer implements LoadBalancer
{
    private static final Logger log;
    private final Map<Pattern, Set<String>> commandsMap;
    private Set<String> commands;
    private RedisURI address;
    
    public CommandsLoadBalancer() {
        this.commandsMap = new HashMap<Pattern, Set<String>>();
    }
    
    @Override
    public ClientConnectionsEntry getEntry(final List<ClientConnectionsEntry> clientsCopy, final RedisCommand<?> redisCommand) {
        final String name = redisCommand.getName().toLowerCase(Locale.ENGLISH);
        if (this.commands != null && this.commands.contains(name)) {
            return clientsCopy.stream().filter(c -> this.address.equals(c.getClient().getAddr())).findAny().orElseGet(() -> this.getEntry(clientsCopy));
        }
        for (final Map.Entry<Pattern, Set<String>> e : this.commandsMap.entrySet()) {
            if (e.getValue().contains(name)) {
                final List<ClientConnectionsEntry> s = this.filter(clientsCopy, e.getKey());
                if (!s.isEmpty()) {
                    return this.getEntry(s);
                }
                continue;
            }
        }
        return this.getEntry(clientsCopy);
    }
    
    @Deprecated
    public void setAddress(final String address) {
        CommandsLoadBalancer.log.warn("address setting is deprecated. Use commandsMap setting instead.");
        this.address = new RedisURI(address);
    }
    
    @Deprecated
    public void setCommands(final List<String> commands) {
        CommandsLoadBalancer.log.warn("commands setting is deprecated. Use commandsMap setting instead.");
        this.commands = commands.stream().map(c -> c.toLowerCase(Locale.ENGLISH)).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
    }
    
    public void setCommandsMap(final Map<String, Set<String>> value) {
        for (final Map.Entry<String, Set<String>> e : value.entrySet()) {
            final Set<String> cc = (Set<String>)e.getValue().stream().map(c -> c.toLowerCase(Locale.ENGLISH)).collect(Collectors.toSet());
            this.commandsMap.put(Pattern.compile(e.getKey()), cc);
        }
    }
    
    static {
        log = LoggerFactory.getLogger((Class)CommandsLoadBalancer.class);
    }
}
