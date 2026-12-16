// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.RedisCommand;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.NodeSource;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.CompletableFutureWrapper;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;
import ru.elementcraft.commons.__libraries__.org.redisson.command.BatchService;

public class CommandReactiveBatchService extends CommandReactiveService implements BatchService
{
    private final CommandBatchService batchService;
    
    public CommandReactiveBatchService(final ConnectionManager connectionManager, final CommandReactiveExecutor commandExecutor, final BatchOptions options) {
        super(connectionManager, commandExecutor.getObjectBuilder());
        this.batchService = new CommandBatchService(commandExecutor, options, RedissonObjectBuilder.ReferenceType.REACTIVE);
    }
    
    @Override
    public <R> Mono<R> reactive(final Callable<RFuture<R>> supplier) {
        final Mono<R> mono = super.reactive((Callable<RFuture<R>>)new Callable<RFuture<R>>() {
            final CompletableFuture<R> future = new CompletableFuture<R>();
            final AtomicBoolean lock = new AtomicBoolean();
            
            @Override
            public RFuture<R> call() throws Exception {
                if (this.lock.compareAndSet(false, true)) {
                    CommandReactiveBatchService.this.transfer(supplier.call().toCompletableFuture(), this.future);
                }
                return new CompletableFutureWrapper<R>(this.future);
            }
        });
        mono.subscribe();
        return mono;
    }
    
    @Override
    protected <R> CompletableFuture<R> createPromise() {
        return this.batchService.createPromise();
    }
    
    @Override
    public <V, R> RFuture<R> async(final boolean readOnlyMode, final NodeSource nodeSource, final Codec codec, final RedisCommand<V> command, final Object[] params, final boolean ignoreRedirect, final boolean noRetry) {
        return this.batchService.async(readOnlyMode, nodeSource, codec, command, params, ignoreRedirect, noRetry);
    }
    
    public RFuture<BatchResult<?>> executeAsync() {
        return this.batchService.executeAsync();
    }
    
    @Override
    protected boolean isEvalCacheActive() {
        return false;
    }
    
    public RFuture<Void> discardAsync() {
        return this.batchService.discardAsync();
    }
}
