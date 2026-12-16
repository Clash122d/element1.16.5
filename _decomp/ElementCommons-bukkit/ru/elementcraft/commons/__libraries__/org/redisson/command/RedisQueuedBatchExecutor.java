// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.command;

import java.util.concurrent.CancellationException;
import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.LogHelper;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandsData;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.BatchCommandData;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.NodeSource;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.MasterSlaveEntry;
import java.util.concurrent.ConcurrentMap;

public class RedisQueuedBatchExecutor<V, R> extends BaseRedisBatchExecutor<V, R>
{
    private final ConcurrentMap<MasterSlaveEntry, CommandBatchService.ConnectionEntry> connections;
    private final Map<MasterSlaveEntry, CommandBatchService.Entry> aggregatedCommands;
    
    public RedisQueuedBatchExecutor(final boolean readOnlyMode, final NodeSource source, final Codec codec, final RedisCommand<V> command, final Object[] params, final CompletableFuture<R> mainPromise, final boolean ignoreRedirect, final ConnectionManager connectionManager, final RedissonObjectBuilder objectBuilder, final ConcurrentMap<NodeSource, CommandBatchService.Entry> commands, final ConcurrentMap<MasterSlaveEntry, CommandBatchService.ConnectionEntry> connections, final BatchOptions options, final AtomicInteger index, final AtomicBoolean executed, final RedissonObjectBuilder.ReferenceType referenceType, final boolean noRetry, final Map<MasterSlaveEntry, CommandBatchService.Entry> aggregatedCommands) {
        super(readOnlyMode, source, codec, command, params, mainPromise, ignoreRedirect, connectionManager, objectBuilder, commands, options, index, executed, referenceType, noRetry);
        this.aggregatedCommands = aggregatedCommands;
        this.connections = connections;
    }
    
    @Override
    public void execute() {
        try {
            if (this.source.getEntry() != null) {
                final CommandBatchService.Entry entry = this.aggregatedCommands.computeIfAbsent(this.source.getEntry(), k -> new CommandBatchService.Entry());
                if (!this.readOnlyMode) {
                    entry.setReadOnlyMode(false);
                }
                final Codec codecToUse = this.getCodec(this.codec);
                final BatchCommandData<V, R> commandData = new BatchCommandData<V, R>(this.mainPromise, codecToUse, this.command, null, this.index.incrementAndGet());
                entry.addCommand(commandData);
            }
            else {
                this.addBatchCommandData(null);
            }
            if (!this.readOnlyMode && this.options.getExecutionMode() == BatchOptions.ExecutionMode.REDIS_READ_ATOMIC) {
                throw new IllegalStateException("Data modification commands can't be used with queueStore=REDIS_READ_ATOMIC");
            }
        }
        catch (final Exception e) {
            this.free();
            this.handleError(this.connectionFuture, e);
            throw e;
        }
        super.execute();
    }
    
    @Override
    protected void releaseConnection(final CompletableFuture<R> attemptPromise, final CompletableFuture<RedisConnection> connectionFuture) {
        if (RedisCommands.EXEC.getName().equals(this.command.getName()) || RedisCommands.DISCARD.getName().equals(this.command.getName())) {
            if (this.attempt < this.attempts && attemptPromise.isCancelled()) {
                return;
            }
            super.releaseConnection(attemptPromise, connectionFuture);
        }
    }
    
    @Override
    protected void handleSuccess(final CompletableFuture<R> promise, final CompletableFuture<RedisConnection> connectionFuture, final R res) throws ReflectiveOperationException {
        if (RedisCommands.EXEC.getName().equals(this.command.getName())) {
            super.handleSuccess(promise, connectionFuture, res);
            return;
        }
        if (RedisCommands.DISCARD.getName().equals(this.command.getName())) {
            super.handleSuccess(promise, connectionFuture, null);
            return;
        }
        final BatchPromise<R> batchPromise = (BatchPromise)promise;
        final CompletableFuture sentPromise = batchPromise.getSentPromise();
        super.handleSuccess(sentPromise, connectionFuture, null);
    }
    
    @Override
    protected void handleError(final CompletableFuture<RedisConnection> connectionFuture, final Throwable cause) {
        if (this.mainPromise instanceof BatchPromise) {
            final BatchPromise<R> batchPromise = (BatchPromise)this.mainPromise;
            final CompletableFuture<?> sentPromise = batchPromise.getSentPromise();
            sentPromise.completeExceptionally(cause);
            this.mainPromise.completeExceptionally(cause);
            if (this.executed.compareAndSet(false, true)) {
                if (connectionFuture == null) {
                    return;
                }
                final RedisConnection c = this.getNow(connectionFuture);
                if (c != null) {
                    c.forceFastReconnectAsync().whenComplete((res, e) -> RedisExecutor.this.releaseConnection(this.mainPromise, connectionFuture));
                }
            }
            return;
        }
        super.handleError(connectionFuture, cause);
    }
    
    @Override
    protected void sendCommand(final CompletableFuture<R> attemptPromise, final RedisConnection connection) {
        final MasterSlaveEntry msEntry = this.getEntry();
        final CommandBatchService.ConnectionEntry connectionEntry = this.connections.get(msEntry);
        final boolean syncSlaves = this.options.getSyncSlaves() > 0;
        if (this.source.getRedirect() == NodeSource.Redirect.ASK) {
            final List<CommandData<?, ?>> list = new ArrayList<CommandData<?, ?>>(2);
            final CompletableFuture<Void> promise = new CompletableFuture<Void>();
            list.add(new CommandData<Object, Object>((CompletableFuture<Object>)promise, this.codec, (RedisCommand<Object>)RedisCommands.ASKING, new Object[0]));
            if (connectionEntry.isFirstCommand()) {
                list.add(new CommandData<Object, Object>((CompletableFuture<Object>)promise, this.codec, (RedisCommand<Object>)RedisCommands.MULTI, new Object[0]));
                connectionEntry.setFirstCommand(false);
            }
            list.add(new CommandData<Object, Object>((CompletableFuture<Object>)attemptPromise, this.codec, (RedisCommand<Object>)this.command, this.params));
            final CompletableFuture<Void> main = new CompletableFuture<Void>();
            this.writeFuture = connection.send(new CommandsData(main, list, true, syncSlaves));
        }
        else {
            if (RedisQueuedBatchExecutor.log.isDebugEnabled()) {
                RedisQueuedBatchExecutor.log.debug("acquired connection for {} from slot: {} using node: {}... {}", new Object[] { LogHelper.toString(this.command, this.params), this.source, connection.getRedisClient().getAddr(), connection });
            }
            if (connectionEntry.isFirstCommand()) {
                final List<CommandData<?, ?>> list = new ArrayList<CommandData<?, ?>>(2);
                list.add(new CommandData<Object, Object>(new CompletableFuture<Object>(), this.codec, (RedisCommand<Object>)RedisCommands.MULTI, new Object[0]));
                list.add(new CommandData<Object, Object>((CompletableFuture<Object>)attemptPromise, this.codec, (RedisCommand<Object>)this.command, this.params));
                final CompletableFuture<Void> main2 = new CompletableFuture<Void>();
                this.writeFuture = connection.send(new CommandsData(main2, list, true, syncSlaves));
                connectionEntry.setFirstCommand(false);
            }
            else if (RedisCommands.EXEC.getName().equals(this.command.getName())) {
                final CommandBatchService.Entry entry = this.aggregatedCommands.get(msEntry);
                final List<CommandData<?, ?>> list2 = new ArrayList<CommandData<?, ?>>();
                if (this.options.isSkipResult()) {
                    list2.add(new CommandData<Object, Object>(new CompletableFuture<Object>(), this.codec, (RedisCommand<Object>)RedisCommands.CLIENT_REPLY, new Object[] { "OFF" }));
                }
                list2.add(new CommandData<Object, Object>((CompletableFuture<Object>)attemptPromise, this.codec, (RedisCommand<Object>)this.command, this.params));
                if (this.options.isSkipResult()) {
                    list2.add(new CommandData<Object, Object>(new CompletableFuture<Object>(), this.codec, (RedisCommand<Object>)RedisCommands.CLIENT_REPLY, new Object[] { "ON" }));
                }
                if (this.options.getSyncSlaves() > 0) {
                    BatchCommandData<?, ?> waitCommand;
                    if (this.options.isSyncAOF()) {
                        waitCommand = new BatchCommandData<Object, Object>(RedisCommands.WAITAOF, new Object[] { this.options.getSyncLocals(), this.options.getSyncSlaves(), this.options.getSyncTimeout() }, this.index.incrementAndGet());
                    }
                    else {
                        waitCommand = new BatchCommandData<Object, Object>(RedisCommands.WAIT, new Object[] { this.options.getSyncSlaves(), this.options.getSyncTimeout() }, this.index.incrementAndGet());
                    }
                    list2.add(waitCommand);
                    entry.add(waitCommand);
                }
                final CompletableFuture<Void> main = new CompletableFuture<Void>();
                this.writeFuture = connection.send(new CommandsData(main, list2, new ArrayList<CommandData<?, ?>>(entry.getCommands()), this.options.isSkipResult(), false, true, syncSlaves));
            }
            else {
                final CompletableFuture<Void> main3 = new CompletableFuture<Void>();
                final List<CommandData<?, ?>> list2 = new ArrayList<CommandData<?, ?>>();
                list2.add(new CommandData<Object, Object>((CompletableFuture<Object>)attemptPromise, this.codec, (RedisCommand<Object>)this.command, this.params));
                this.writeFuture = connection.send(new CommandsData(main3, list2, true, syncSlaves));
            }
        }
    }
    
    @Override
    protected CompletableFuture<RedisConnection> getConnection(final CompletableFuture<R> attemptPromise) {
        final MasterSlaveEntry msEntry = this.getEntry();
        final CommandBatchService.ConnectionEntry entry = this.connections.computeIfAbsent(msEntry, k -> {
            if (!this.reuseConnection) {
                if (this.options.getExecutionMode() == BatchOptions.ExecutionMode.REDIS_WRITE_ATOMIC) {
                    this.connectionFuture = this.connectionWriteOp(null, attemptPromise);
                }
                else {
                    this.connectionFuture = this.connectionReadOp(null, attemptPromise);
                }
            }
            final CommandBatchService.ConnectionEntry ce = new CommandBatchService.ConnectionEntry(this.connectionFuture);
            ce.setCancelCallback(() -> this.handleError(this.connectionFuture, new CancellationException()));
            return ce;
        });
        return entry.getConnectionFuture();
    }
    
    private MasterSlaveEntry getEntry() {
        if (this.source.getSlot() == null) {
            return this.entry = this.source.getEntry();
        }
        this.entry = this.connectionManager.getWriteEntry(this.source.getSlot());
        if (this.entry == null) {
            throw this.connectionManager.getServiceManager().createNodeNotFoundException(this.source);
        }
        return this.entry;
    }
}
