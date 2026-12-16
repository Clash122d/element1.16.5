// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableSupplier;

public class LazyInitializer<T> extends AbstractConcurrentInitializer<T, ConcurrentException>
{
    private static final Object NO_INIT;
    private volatile T object;
    
    public static <T> Builder<LazyInitializer<T>, T> builder() {
        return new Builder<LazyInitializer<T>, T>();
    }
    
    public LazyInitializer() {
        this.object = (T)LazyInitializer.NO_INIT;
    }
    
    private LazyInitializer(final FailableSupplier<T, ConcurrentException> initializer, final FailableConsumer<T, ConcurrentException> closer) {
        super(initializer, closer);
        this.object = (T)LazyInitializer.NO_INIT;
    }
    
    @Override
    public T get() throws ConcurrentException {
        T result = this.object;
        if (result == LazyInitializer.NO_INIT) {
            synchronized (this) {
                result = this.object;
                if (result == LazyInitializer.NO_INIT) {
                    result = (this.object = this.initialize());
                }
            }
        }
        return result;
    }
    
    @Override
    protected ConcurrentException getTypedException(final Exception e) {
        return new ConcurrentException(e);
    }
    
    public boolean isInitialized() {
        return this.object != LazyInitializer.NO_INIT;
    }
    
    static {
        NO_INIT = new Object();
    }
    
    public static class Builder<I extends LazyInitializer<T>, T> extends AbstractBuilder<I, T, Builder<I, T>, ConcurrentException>
    {
        @Override
        public I get() {
            return (I)new LazyInitializer(this.getInitializer(), this.getCloser(), null);
        }
    }
}
