// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.command;

import org.slf4j.LoggerFactory;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelFuture;
import io.netty.util.concurrent.GenericFutureListener;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandsData;
import java.util.List;
import io.netty.util.Timeout;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommands;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.BatchCommandData;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.CommandData;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.NodeSource;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;

public class RedisCommonBatchExecutor extends RedisExecutor<Object, Void>
{
    static final Logger log;
    private final CommandBatchService.Entry entry;
    private final AtomicInteger slots;
    private final BatchOptions options;
    
    public RedisCommonBatchExecutor(final NodeSource source, final CompletableFuture<Void> mainPromise, final ConnectionManager connectionManager, final BatchOptions options, final CommandBatchService.Entry entry, final AtomicInteger slots, final RedissonObjectBuilder.ReferenceType referenceType, final boolean noRetry) {
        super(entry.isReadOnlyMode(), source, null, null, null, mainPromise, false, connectionManager, null, referenceType, noRetry, retryAttempts(connectionManager, options), retryInterval(connectionManager, options), timeout(connectionManager, options), false);
        this.options = options;
        this.entry = entry;
        this.slots = slots;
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
    
    @Override
    protected void onException() {
        this.entry.clearErrors();
    }
    
    @Override
    protected void free() {
        this.free(this.entry);
    }
    
    private void free(final CommandBatchService.Entry entry) {
        for (final CommandData<?, ?> command : entry.getCommands()) {
            this.free(command.getParams());
        }
    }
    
    @Override
    protected void sendCommand(final CompletableFuture<Void> attemptPromise, final RedisConnection connection) {
        final boolean isAtomic = this.options.getExecutionMode() != BatchOptions.ExecutionMode.IN_MEMORY;
        final boolean isQueued = this.options.getExecutionMode() == BatchOptions.ExecutionMode.REDIS_READ_ATOMIC || this.options.getExecutionMode() == BatchOptions.ExecutionMode.REDIS_WRITE_ATOMIC;
        final List<CommandData<?, ?>> list = new ArrayList<CommandData<?, ?>>(this.entry.getCommands().size());
        if (this.source.getRedirect() == NodeSource.Redirect.ASK) {
            final CompletableFuture<Void> promise = new CompletableFuture<Void>();
            list.add(new CommandData<Object, Object>((CompletableFuture<Object>)promise, StringCodec.INSTANCE, (RedisCommand<Object>)RedisCommands.ASKING, new Object[0]));
        }
        for (final CommandData<?, ?> c : this.entry.getCommands()) {
            if ((c.getPromise().isCancelled() || (c.getPromise().isDone() && !c.getPromise().isCompletedExceptionally())) && !this.isWaitCommand(c) && !isAtomic) {
                continue;
            }
            list.add(c);
        }
        if (list.isEmpty()) {
            this.writeFuture = (ChannelFuture)connection.getChannel().newPromise();
            attemptPromise.complete(null);
            this.timeout.ifPresent(Timeout::cancel);
            return;
        }
        this.sendCommand(connection, attemptPromise, list);
    }
    
    private void sendCommand(final RedisConnection connection, final CompletableFuture<Void> attemptPromise, final List<CommandData<?, ?>> list) {
        final boolean isAtomic = this.options.getExecutionMode() != BatchOptions.ExecutionMode.IN_MEMORY;
        final boolean isQueued = this.options.getExecutionMode() == BatchOptions.ExecutionMode.REDIS_READ_ATOMIC || this.options.getExecutionMode() == BatchOptions.ExecutionMode.REDIS_WRITE_ATOMIC;
        final CommandData<?, ?> lastCommand = connection.getLastCommand();
        if (lastCommand != null && this.options.isSkipResult()) {
            this.writeFuture = (ChannelFuture)connection.getChannel().newPromise();
            lastCommand.getPromise().whenComplete((r, e) -> {
                final CommandData<?, ?> currentLastCommand = connection.getLastCommand();
                if (lastCommand != currentLastCommand && currentLastCommand != null) {
                    this.sendCommand(connection, attemptPromise, list);
                }
                else {
                    new CommandsData(attemptPromise, list, this.options.isSkipResult(), isAtomic, isQueued, this.options.getSyncSlaves() > 0);
                    final CommandsData data;
                    final ChannelFuture wf = connection.send(data);
                    wf.addListener((GenericFutureListener)(future -> {
                        if (future.isSuccess()) {
                            ((ChannelPromise)this.writeFuture).trySuccess((Object)future.getNow());
                        }
                        else {
                            ((ChannelPromise)this.writeFuture).tryFailure(future.cause());
                        }
                    }));
                }
            });
            return;
        }
        this.writeFuture = connection.send(new CommandsData(attemptPromise, list, this.options.isSkipResult(), isAtomic, isQueued, this.options.getSyncSlaves() > 0));
    }
    
    protected boolean isWaitCommand(final CommandData<?, ?> c) {
        return c.getCommand().getName().equals(RedisCommands.WAIT.getName()) || c.getCommand().getName().equals(RedisCommands.WAITAOF.getName());
    }
    
    @Override
    protected void handleResult(final CompletableFuture<Void> attemptPromise, final CompletableFuture<RedisConnection> connectionFuture) throws ReflectiveOperationException {
        if (attemptPromise.isDone() && !attemptPromise.isCompletedExceptionally()) {
            if (this.slots.decrementAndGet() == 0) {
                ((RedisExecutor<V, Void>)this).handleSuccess((CompletableFuture<Void>)this.mainPromise, connectionFuture, null);
            }
        }
        else {
            this.handleError(connectionFuture, this.cause(attemptPromise));
        }
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RedisCommonBatchExecutor.class);
    }
}
