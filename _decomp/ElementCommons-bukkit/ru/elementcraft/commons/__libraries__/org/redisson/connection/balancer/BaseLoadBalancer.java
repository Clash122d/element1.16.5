// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.balancer;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import java.util.List;
import java.util.regex.Pattern;

public abstract class BaseLoadBalancer implements LoadBalancer
{
    private Pattern pattern;
    
    public void setRegex(final String value) {
        this.pattern = Pattern.compile(value);
    }
    
    protected List<ClientConnectionsEntry> filter(final List<ClientConnectionsEntry> entries) {
        return this.filter(entries, this.pattern);
    }
    
    protected final List<ClientConnectionsEntry> filter(final List<ClientConnectionsEntry> entries, final Pattern pattern) {
        if (pattern == null) {
            return entries;
        }
        return entries.stream().filter(e -> pattern.matcher(e.getClient().getAddr().getHostName() + ":" + e.getClient().getAddr().getPort()).matches()).collect((Collector<? super Object, ?, List<ClientConnectionsEntry>>)Collectors.toList());
    }
}
