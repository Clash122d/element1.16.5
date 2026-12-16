// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableSupplier;
import java.util.concurrent.atomic.AtomicReference;

public class AtomicSafeInitializer<T> extends AbstractConcurrentInitializer<T, ConcurrentException>
{
    private static final Object NO_INIT;
    private final AtomicReference<AtomicSafeInitializer<T>> factory;
    private final AtomicReference<T> reference;
    
    public static <T> Builder<AtomicSafeInitializer<T>, T> builder() {
        return new Builder<AtomicSafeInitializer<T>, T>();
    }
    
    public AtomicSafeInitializer() {
        this.factory = new AtomicReference<AtomicSafeInitializer<T>>();
        this.reference = new AtomicReference<T>(this.getNoInit());
    }
    
    private AtomicSafeInitializer(final FailableSupplier<T, ConcurrentException> initializer, final FailableConsumer<T, ConcurrentException> closer) {
        super(initializer, closer);
        this.factory = new AtomicReference<AtomicSafeInitializer<T>>();
        this.reference = new AtomicReference<T>(this.getNoInit());
    }
    
    @Override
    public final T get() throws ConcurrentException {
        T result;
        while ((result = this.reference.get()) == this.getNoInit()) {
            if (this.factory.compareAndSet(null, this)) {
                this.reference.set(this.initialize());
            }
        }
        return result;
    }
    
    private T getNoInit() {
        return (T)AtomicSafeInitializer.NO_INIT;
    }
    
    @Override
    protected ConcurrentException getTypedException(final Exception e) {
        return new ConcurrentException(e);
    }
    
    public boolean isInitialized() {
        return this.reference.get() != AtomicSafeInitializer.NO_INIT;
    }
    
    static {
        NO_INIT = new Object();
    }
    
    public static class Builder<I extends AtomicSafeInitializer<T>, T> extends AbstractBuilder<I, T, Builder<I, T>, ConcurrentException>
    {
        @Override
        public I get() {
            return (I)new AtomicSafeInitializer(this.getInitializer(), this.getCloser(), null);
        }
    }
}
