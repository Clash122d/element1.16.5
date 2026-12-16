// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reactive;

import me.lucko.helper.config.util.CheckedFunction;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import me.lucko.helper.config.util.CheckedSupplier;

public interface Publisher<V>
{
    default <V, E extends Exception> Publisher<V> execute(final CheckedSupplier<V, E> action) {
        return execute(action, ForkJoinPool.commonPool());
    }
    
    default <V, E extends Exception> Publisher<V> execute(final CheckedSupplier<V, E> action, final Executor executor) {
        return new ExecutePublisher<V>(Objects.requireNonNull(action, "action"), Objects.requireNonNull(executor, "executor"));
    }
    
    Disposable subscribe(final Subscriber<? super V> subscriber);
    
    boolean hasSubscribers();
    
    default <R> Publisher<R> map(final CheckedFunction<? super V, ? extends R, TransactionFailedException> mapper) {
        return new MappedProcessor<Object, R>(mapper, this);
    }
    
    default Cached<V> cache() {
        return this.cache(null);
    }
    
    default Cached<V> cache(final V initialValue) {
        return new PublisherCached<V>(this, initialValue);
    }
    
    Executor getExecutor();
    
    public interface Cached<V> extends Publisher<V>
    {
        V get();
        
        void submit(final V value);
    }
}
