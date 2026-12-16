// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.command;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.BatchCommandData;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.NodeSource;
import java.util.concurrent.ConcurrentMap;

public class BaseRedisBatchExecutor<V, R> extends RedisExecutor<V, R>
{
    final ConcurrentMap<NodeSource, CommandBatchService.Entry> commands;
    final BatchOptions options;
    final AtomicInteger index;
    final AtomicBoolean executed;
    
    public BaseRedisBatchExecutor(final boolean readOnlyMode, final NodeSource source, final Codec codec, final RedisCommand<V> command, final Object[] params, final CompletableFuture<R> mainPromise, final boolean ignoreRedirect, final ConnectionManager connectionManager, final RedissonObjectBuilder objectBuilder, final ConcurrentMap<NodeSource, CommandBatchService.Entry> commands, final BatchOptions options, final AtomicInteger index, final AtomicBoolean executed, final RedissonObjectBuilder.ReferenceType referenceType, final boolean noRetry) {
        super(readOnlyMode, source, codec, command, params, mainPromise, ignoreRedirect, connectionManager, objectBuilder, referenceType, noRetry, retryAttempts(connectionManager, options), retryInterval(connectionManager, options), timeout(connectionManager, options), false);
        this.commands = commands;
        this.options = options;
        this.index = index;
        this.executed = executed;
    }
    
    private static int timeout(final ConnectionManager connectionManager, final BatchOptions options) {
        int result = connectionManager.getServiceManager().getConfig().getTimeout();
        if (options.getResponseTimeout() > 0L) {
            result = (int)options.getResponseTimeout();
        }
        if (options.getSyncSlaves() > 0) {
            result += (int)options.getSyncTimeout();
        }
        return result;
    }
    
    private static int retryInterval(final ConnectionManager connectionManager, final BatchOptions options) {
        if (options.getRetryInterval() > 0L) {
            return (int)options.getRetryInterval();
        }
        return connectionManager.getServiceManager().getConfig().getRetryInterval();
    }
    
    private static int retryAttempts(final ConnectionManager connectionManager, final BatchOptions options) {
        if (options.getRetryAttempts() >= 0) {
            return options.getRetryAttempts();
        }
        return connectionManager.getServiceManager().getConfig().getRetryAttempts();
    }
    
    protected final void addBatchCommandData(final Object[] batchParams) {
        final CommandBatchService.Entry entry = this.commands.computeIfAbsent(this.source, k -> new CommandBatchService.Entry());
        if (!this.readOnlyMode) {
            entry.setReadOnlyMode(false);
        }
        final Codec codecToUse = this.getCodec(this.codec);
        final BatchCommandData<V, R> commandData = new BatchCommandData<V, R>(this.mainPromise, codecToUse, this.command, batchParams, this.index.incrementAndGet());
        entry.addCommand(commandData);
    }
}
