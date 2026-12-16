// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.balancer;

import java.util.concurrent.ThreadLocalRandom;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import java.util.List;

public class RandomLoadBalancer extends BaseLoadBalancer
{
    @Override
    public ClientConnectionsEntry getEntry(List<ClientConnectionsEntry> clientsCopy) {
        clientsCopy = this.filter(clientsCopy);
        if (clientsCopy.isEmpty()) {
            return null;
        }
        final int ind = ThreadLocalRandom.current().nextInt(clientsCopy.size());
        return clientsCopy.get(ind);
    }
}
