// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import java.util.concurrent.CompletionException;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.ReplayProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.redisson.api.options.ObjectParams;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core.RedissonObjectBuilder;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ConnectionManager;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncService;

public class CommandRxService extends CommandAsyncService implements CommandRxExecutor
{
    CommandRxService(final CommandAsyncExecutor executor, final boolean trackChanges) {
        super(executor, trackChanges);
    }
    
    CommandRxService(final ConnectionManager connectionManager, final RedissonObjectBuilder objectBuilder) {
        super(connectionManager, objectBuilder, RedissonObjectBuilder.ReferenceType.RXJAVA);
    }
    
    CommandRxService(final CommandAsyncExecutor executor, final ObjectParams objectParams) {
        super(executor, objectParams);
    }
    
    @Override
    public CommandRxExecutor copy(final boolean trackChanges) {
        return new CommandRxService(this, trackChanges);
    }
    
    @Override
    public CommandRxExecutor copy(final ObjectParams objectParams) {
        return new CommandRxService(this, objectParams);
    }
    
    @Override
    public <R> Flowable<R> flowable(final Callable<RFuture<R>> supplier) {
        final ReplayProcessor<R> p = ReplayProcessor.create();
        final AtomicReference<RFuture<R>> futureRef = new AtomicReference<RFuture<R>>();
        return p.doOnRequest(t -> {
            RFuture<Object> future;
            try {
                future = supplier.call();
                futureRef.set(future);
            }
            catch (final Exception e) {
                p.onError(e);
                return;
            }
            Exception e = null;
            future.whenComplete((res, e) -> {
                if (e != null) {
                    if (e instanceof CompletionException) {
                        e = e.getCause();
                    }
                    p.onError(e);
                }
                else {
                    if (res != null) {
                        p.onNext(res);
                    }
                    p.onComplete();
                }
            });
        }).doOnCancel(() -> {
            final RFuture<Object> future2 = futureRef.get();
            if (future2 != null) {
                future2.cancel(true);
            }
        });
    }
}
