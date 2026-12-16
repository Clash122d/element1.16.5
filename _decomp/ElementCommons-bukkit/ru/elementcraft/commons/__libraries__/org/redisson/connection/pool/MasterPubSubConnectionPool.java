// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection.pool;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisPubSubConnection;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;

public class MasterPubSubConnectionPool extends PubSubConnectionPool
{
    public MasterPubSubConnectionPool(final MasterSlaveServersConfig config, final ConnectionManager connectionManager, final MasterSlaveEntry masterSlaveEntry) {
        super(config, connectionManager, masterSlaveEntry);
    }
    
    @Override
    public CompletableFuture<RedisPubSubConnection> get(final RedisCommand<?> command, final boolean trackChanges) {
        return this.acquireConnection(command, this.masterSlaveEntry.getEntry(), trackChanges);
    }
}
