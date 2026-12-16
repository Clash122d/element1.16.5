// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.balancer;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import java.util.List;

public interface LoadBalancer
{
    @Deprecated
    ClientConnectionsEntry getEntry(final List<ClientConnectionsEntry> p0);
    
    default ClientConnectionsEntry getEntry(final List<ClientConnectionsEntry> clientsCopy, final RedisCommand<?> redisCommand) {
        return this.getEntry(clientsCopy);
    }
}
