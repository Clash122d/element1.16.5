// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception.ExceptionUtils;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.concurrent.Future;
import java.util.concurrent.ConcurrentMap;

public class Memoizer<I, O> implements Computable<I, O>
{
    private final ConcurrentMap<I, Future<O>> cache;
    private final Function<? super I, ? extends Future<O>> mappingFunction;
    private final boolean recalculate;
    
    public Memoizer(final Computable<I, O> computable) {
        this(computable, false);
    }
    
    public Memoizer(final Computable<I, O> computable, final boolean recalculate) {
        this.cache = new ConcurrentHashMap<I, Future<O>>();
        this.recalculate = recalculate;
        this.mappingFunction = (Function<? super I, ? extends Future<O>>)(k -> FutureTasks.run(() -> computable.compute(k)));
    }
    
    public Memoizer(final Function<I, O> function) {
        this(function, false);
    }
    
    public Memoizer(final Function<I, O> function, final boolean recalculate) {
        this.cache = new ConcurrentHashMap<I, Future<O>>();
        this.recalculate = recalculate;
        this.mappingFunction = (Function<? super I, ? extends Future<O>>)(k -> FutureTasks.run(() -> function.apply(k)));
    }
    
    @Override
    public O compute(final I arg) throws InterruptedException {
        while (true) {
            final Future<O> future = this.cache.computeIfAbsent(arg, this.mappingFunction);
            try {
                return future.get();
            }
            catch (final CancellationException e) {
                this.cache.remove(arg, future);
            }
            catch (final ExecutionException e2) {
                if (this.recalculate) {
                    this.cache.remove(arg, future);
                }
                throw this.launderException(e2.getCause());
            }
        }
    }
    
    private RuntimeException launderException(final Throwable throwable) {
        throw new IllegalStateException("Unchecked exception", ExceptionUtils.throwUnchecked(throwable));
    }
}
