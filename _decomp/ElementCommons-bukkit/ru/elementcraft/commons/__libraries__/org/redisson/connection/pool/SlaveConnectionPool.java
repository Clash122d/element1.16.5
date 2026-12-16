// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.pool;

import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionsHolder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;

public class SlaveConnectionPool extends ConnectionPool<RedisConnection>
{
    public SlaveConnectionPool(final MasterSlaveServersConfig config, final ConnectionManager connectionManager, final MasterSlaveEntry masterSlaveEntry) {
        super(config, connectionManager, masterSlaveEntry);
    }
    
    @Override
    protected ConnectionsHolder<RedisConnection> getConnectionHolder(final ClientConnectionsEntry entry, final boolean trackChanges) {
        if (trackChanges) {
            return entry.getTrackedConnectionsHolder();
        }
        return entry.getConnectionsHolder();
    }
}
