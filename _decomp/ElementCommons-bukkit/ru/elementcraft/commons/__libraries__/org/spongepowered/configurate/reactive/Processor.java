// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedFunction;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;

public interface Processor<I, O> extends Publisher<O>, Subscriber<I>
{
    default <V> Iso<V> create() {
        return create(ForkJoinPool.commonPool());
    }
    
    default <V> Iso<V> create(final Executor executor) {
        return (Iso<V>)new ProcessorImpl(executor);
    }
    
    default <V> TransactionalIso<V> createTransactional() {
        return createTransactional(ForkJoinPool.commonPool());
    }
    
    default <V> TransactionalIso<V> createTransactional(final Executor exec) {
        return new TransactionalProcessorImpl<V>(exec);
    }
    
    default <R> Processor<O, R> map(final CheckedFunction<? super O, ? extends R, TransactionFailedException> mapper) {
        return new MappedProcessor<O, R>(mapper, this);
    }
    
    void inject(final O element);
    
    void fallbackHandler(final Subscriber<O> subscriber);
    
    boolean closeIfUnsubscribed();
    
    public interface Iso<V> extends Processor<V, V>
    {
        default void inject(final V element) {
            this.submit(element);
        }
    }
    
    public interface TransactionalIso<V> extends Transactional<V, V>, Iso<V>
    {
    }
    
    public interface Transactional<I, O> extends Processor<I, O>, Publisher<O>, TransactionalSubscriber<I>
    {
    }
}
