// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableSupplier;
import java.util.concurrent.atomic.AtomicReference;

public class AtomicInitializer<T> extends AbstractConcurrentInitializer<T, ConcurrentException>
{
    private static final Object NO_INIT;
    private final AtomicReference<T> reference;
    
    public static <T> Builder<AtomicInitializer<T>, T> builder() {
        return new Builder<AtomicInitializer<T>, T>();
    }
    
    public AtomicInitializer() {
        this.reference = new AtomicReference<T>(this.getNoInit());
    }
    
    private AtomicInitializer(final FailableSupplier<T, ConcurrentException> initializer, final FailableConsumer<T, ConcurrentException> closer) {
        super(initializer, closer);
        this.reference = new AtomicReference<T>(this.getNoInit());
    }
    
    @Override
    public T get() throws ConcurrentException {
        T result = this.reference.get();
        if (result == this.getNoInit()) {
            result = this.initialize();
            if (!this.reference.compareAndSet(this.getNoInit(), result)) {
                result = this.reference.get();
            }
        }
        return result;
    }
    
    private T getNoInit() {
        return (T)AtomicInitializer.NO_INIT;
    }
    
    @Override
    protected ConcurrentException getTypedException(final Exception e) {
        return new ConcurrentException(e);
    }
    
    public boolean isInitialized() {
        return this.reference.get() != AtomicInitializer.NO_INIT;
    }
    
    static {
        NO_INIT = new Object();
    }
    
    public static class Builder<I extends AtomicInitializer<T>, T> extends AbstractBuilder<I, T, Builder<I, T>, ConcurrentException>
    {
        @Override
        public I get() {
            return (I)new AtomicInitializer(this.getInitializer(), this.getCloser(), null);
        }
    }
}
