// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive;

import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedFunction;
import java.util.concurrent.atomic.AtomicReference;

class MappedProcessor<I, O> implements Processor.Transactional<I, O>
{
    private final Processor.TransactionalIso<O> processor;
    private final AtomicReference<Disposable> disposable;
    private final CheckedFunction<? super I, ? extends O, TransactionFailedException> mapper;
    private final Publisher<I> parent;
    
    MappedProcessor(final CheckedFunction<? super I, ? extends O, TransactionFailedException> mapper, final Publisher<I> parent) {
        this.disposable = new AtomicReference<Disposable>();
        this.processor = ((parent == null) ? Processor.createTransactional() : Processor.createTransactional(parent.executor()));
        this.mapper = mapper;
        this.parent = parent;
    }
    
    @Override
    public Disposable subscribe(final Subscriber<? super O> subscriber) {
        final Disposable ret = this.processor.subscribe(subscriber);
        if (ret == NoOpDisposable.INSTANCE) {
            return ret;
        }
        final Disposable ours = this.disposable.updateAndGet(it -> (it == null && this.parent != null) ? this.parent.subscribe(this) : it);
        if (ours == NoOpDisposable.INSTANCE) {
            this.processor.onClose();
            return NoOpDisposable.INSTANCE;
        }
        return () -> {
            ret.dispose();
            if (!this.hasSubscribers()) {
                final Disposable disposable2 = this.disposable.getAndSet(null);
                disposable2.dispose();
            }
        };
    }
    
    @Override
    public boolean hasSubscribers() {
        return this.processor.hasSubscribers();
    }
    
    @Override
    public Executor executor() {
        return this.processor.executor();
    }
    
    @Override
    public void beginTransaction(final I newValue) throws TransactionFailedException {
        this.processor.beginTransaction((O)this.mapper.apply(newValue));
    }
    
    @Override
    public void commit() {
        this.processor.commit();
    }
    
    @Override
    public void rollback() {
        this.processor.rollback();
    }
    
    @Override
    public void onError(final Throwable thrown) {
        this.processor.onError(thrown);
    }
    
    @Override
    public void onClose() {
        final Disposable disposable = this.disposable.getAndSet(null);
        if (disposable != null) {
            disposable.dispose();
        }
        this.processor.onClose();
    }
    
    @Override
    public void inject(final O element) {
        this.processor.submit(element);
    }
    
    @Override
    public void fallbackHandler(final Subscriber<O> subscriber) {
        this.processor.fallbackHandler(subscriber);
    }
    
    @Override
    public boolean closeIfUnsubscribed() {
        if (this.processor.closeIfUnsubscribed()) {
            final Disposable disposable = this.disposable.getAndSet(null);
            if (disposable != null) {
                disposable.dispose();
            }
            return true;
        }
        return false;
    }
}
