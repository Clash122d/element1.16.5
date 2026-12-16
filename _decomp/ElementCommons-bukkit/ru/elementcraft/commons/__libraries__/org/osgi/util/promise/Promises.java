// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.util.promise;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Collection;

public class Promises
{
    private Promises() {
    }
    
    public static <T> Promise<T> resolved(final T value) {
        return new PromiseImpl<T>(value, null);
    }
    
    public static <T> Promise<T> failed(final Throwable failure) {
        return new PromiseImpl<T>(null, PromiseImpl.requireNonNull(failure));
    }
    
    public static <T, S extends T> Promise<List<T>> all(final Collection<Promise<S>> promises) {
        if (promises.isEmpty()) {
            final List<T> result = new ArrayList<T>();
            return resolved(result);
        }
        final List<Promise<? extends T>> list = new ArrayList<Promise<? extends T>>((Collection<? extends Promise<? extends T>>)promises);
        final PromiseImpl<List<T>> chained = new PromiseImpl<List<T>>();
        final All<T> all = new All<T>(chained, list);
        for (final Promise<? extends T> promise : list) {
            promise.onResolve(all);
        }
        return chained;
    }
    
    public static <T> Promise<List<T>> all(final Promise<? extends T>... promises) {
        final List<Promise<T>> list = Arrays.asList((Promise<T>[])promises);
        return all(list);
    }
    
    private static final class All<T> implements Runnable
    {
        private final PromiseImpl<List<T>> chained;
        private final List<Promise<? extends T>> promises;
        private final AtomicInteger promiseCount;
        
        All(final PromiseImpl<List<T>> chained, final List<Promise<? extends T>> promises) {
            this.chained = chained;
            this.promises = promises;
            this.promiseCount = new AtomicInteger(promises.size());
        }
        
        public void run() {
            if (this.promiseCount.decrementAndGet() != 0) {
                return;
            }
            final List<T> result = new ArrayList<T>(this.promises.size());
            final List<Promise<?>> failed = new ArrayList<Promise<?>>(this.promises.size());
            Throwable cause = null;
            for (final Promise<? extends T> promise : this.promises) {
                Throwable failure;
                T value;
                try {
                    failure = promise.getFailure();
                    value = ((failure != null) ? null : promise.getValue());
                }
                catch (final Throwable e) {
                    this.chained.resolve(null, e);
                    return;
                }
                if (failure != null) {
                    failed.add(promise);
                    if (cause != null) {
                        continue;
                    }
                    cause = failure;
                }
                else {
                    result.add(value);
                }
            }
            if (failed.isEmpty()) {
                this.chained.resolve(result, null);
            }
            else {
                this.chained.resolve(null, new FailedPromisesException(failed, cause));
            }
        }
    }
}
