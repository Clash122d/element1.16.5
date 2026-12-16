// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.balancer;

import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class RoundRobinLoadBalancer extends BaseLoadBalancer
{
    private final AtomicInteger index;
    
    public RoundRobinLoadBalancer() {
        this.index = new AtomicInteger(-1);
    }
    
    @Override
    public ClientConnectionsEntry getEntry(List<ClientConnectionsEntry> clientsCopy) {
        clientsCopy = this.filter(clientsCopy);
        if (clientsCopy.isEmpty()) {
            return null;
        }
        final int ind = Math.abs(this.index.incrementAndGet() % clientsCopy.size());
        return clientsCopy.get(ind);
    }
}
