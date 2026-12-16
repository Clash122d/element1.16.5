// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.command;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.NodeSource;

public class RedisBatchExecutor<V, R> extends BaseRedisBatchExecutor<V, R>
{
    public RedisBatchExecutor(final boolean readOnlyMode, final NodeSource source, final Codec codec, final RedisCommand<V> command, final Object[] params, final CompletableFuture<R> mainPromise, final boolean ignoreRedirect, final ConnectionManager connectionManager, final RedissonObjectBuilder objectBuilder, final ConcurrentMap<NodeSource, CommandBatchService.Entry> commands, final BatchOptions options, final AtomicInteger index, final AtomicBoolean executed, final RedissonObjectBuilder.ReferenceType referenceType, final boolean noRetry) {
        super(readOnlyMode, source, codec, command, params, mainPromise, ignoreRedirect, connectionManager, objectBuilder, commands, options, index, executed, referenceType, noRetry);
    }
    
    @Override
    public void execute() {
        try {
            this.addBatchCommandData(this.params);
        }
        catch (final Exception e) {
            this.free();
            this.handleError(this.connectionFuture, e);
            throw e;
        }
    }
}
