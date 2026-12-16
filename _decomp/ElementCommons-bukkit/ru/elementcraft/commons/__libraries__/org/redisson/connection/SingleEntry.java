// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.connection;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.config.MasterSlaveServersConfig;

public class SingleEntry extends MasterSlaveEntry
{
    public SingleEntry(final ConnectionManager connectionManager, final MasterSlaveServersConfig config) {
        super(connectionManager, config);
    }
    
    @Override
    public CompletableFuture<RedisConnection> connectionReadOp(final RedisCommand<?> command, final RedisURI addr) {
        return super.connectionWriteOp(command);
    }
    
    @Override
    public CompletableFuture<RedisConnection> connectionReadOp(final RedisCommand<?> command, final boolean trackChanges) {
        if (trackChanges) {
            return super.trackedConnectionWriteOp(command);
        }
        return super.connectionWriteOp(command);
    }
    
    @Override
    public void releaseRead(final RedisConnection connection) {
        super.releaseWrite(connection);
    }
    
    @Override
    public Collection<ClientConnectionsEntry> getAllEntries() {
        return Collections.singletonList(this.masterEntry);
    }
    
    @Override
    public ClientConnectionsEntry getEntry(final RedisClient redisClient) {
        if (this.masterEntry.getClient().equals(redisClient)) {
            return this.masterEntry;
        }
        return null;
    }
    
    @Override
    public ClientConnectionsEntry getEntry(final RedisURI addr) {
        if (addr.equals(this.masterEntry.getClient().getAddr())) {
            return this.masterEntry;
        }
        return null;
    }
}
