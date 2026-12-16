// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.pool;

import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionsHolder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ClientConnectionsEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;

public class PubSubConnectionPool extends ConnectionPool<RedisPubSubConnection>
{
    public PubSubConnectionPool(final MasterSlaveServersConfig config, final ConnectionManager connectionManager, final MasterSlaveEntry masterSlaveEntry) {
        super(config, connectionManager, masterSlaveEntry);
    }
    
    public CompletableFuture<RedisPubSubConnection> get() {
        return this.get();
    }
    
    public CompletableFuture<RedisPubSubConnection> get(final ClientConnectionsEntry entry) {
        return this.get();
    }
    
    @Override
    protected ConnectionsHolder<RedisPubSubConnection> getConnectionHolder(final ClientConnectionsEntry entry, final boolean trackChanges) {
        return entry.getPubSubConnectionsHolder();
    }
}
