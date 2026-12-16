// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.FluxSink;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import java.util.concurrent.CompletionException;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ObjectParams;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncService;

public class CommandReactiveService extends CommandAsyncService implements CommandReactiveExecutor
{
    CommandReactiveService(final CommandAsyncExecutor executor, final boolean trackChanges) {
        super(executor, trackChanges);
    }
    
    CommandReactiveService(final ConnectionManager connectionManager, final RedissonObjectBuilder objectBuilder) {
        super(connectionManager, objectBuilder, RedissonObjectBuilder.ReferenceType.REACTIVE);
    }
    
    CommandReactiveService(final CommandAsyncExecutor executor, final ObjectParams objectParams) {
        super(executor, objectParams);
    }
    
    @Override
    public CommandReactiveExecutor copy(final boolean trackChanges) {
        return new CommandReactiveService(this, trackChanges);
    }
    
    @Override
    public CommandReactiveExecutor copy(final ObjectParams objectParams) {
        return new CommandReactiveService(this, objectParams);
    }
    
    @Override
    public <R> Mono<R> reactive(final Callable<RFuture<R>> supplier) {
        return Flux.create(emitter -> emitter.onRequest(n -> {
            RFuture<Object> future;
            try {
                future = supplier.call();
            }
            catch (final Exception e) {
                emitter.error(e);
                return;
            }
            emitter.onDispose(() -> future.cancel(true));
            Exception e = null;
            future.whenComplete((v, e) -> {
                if (e != null) {
                    if (e instanceof CompletionException) {
                        e = e.getCause();
                    }
                    emitter.error(e);
                }
                else {
                    if (v != null) {
                        emitter.next(v);
                    }
                    emitter.complete();
                }
            });
        })).next();
    }
}
