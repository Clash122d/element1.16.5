// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder.AbstractSupplier;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception.ExceptionUtils;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableSupplier;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer;

public abstract class AbstractConcurrentInitializer<T, E extends Exception> implements ConcurrentInitializer<T>
{
    private final FailableConsumer<? super T, ? extends Exception> closer;
    private final FailableSupplier<? extends T, ? extends Exception> initializer;
    
    public AbstractConcurrentInitializer() {
        this(FailableSupplier.nul(), FailableConsumer.nop());
    }
    
    AbstractConcurrentInitializer(final FailableSupplier<? extends T, ? extends Exception> initializer, final FailableConsumer<? super T, ? extends Exception> closer) {
        this.closer = Objects.requireNonNull(closer, "closer");
        this.initializer = Objects.requireNonNull(initializer, "initializer");
    }
    
    public void close() throws ConcurrentException {
        if (this.isInitialized()) {
            try {
                this.closer.accept(this.get());
            }
            catch (final Exception e) {
                throw new ConcurrentException(ExceptionUtils.throwUnchecked(e));
            }
        }
    }
    
    protected abstract E getTypedException(final Exception p0);
    
    protected T initialize() throws E, Exception {
        try {
            return (T)this.initializer.get();
        }
        catch (final Exception e) {
            ExceptionUtils.throwUnchecked(e);
            final E typedException = this.getTypedException(e);
            if (typedException.getClass().isAssignableFrom(e.getClass())) {
                throw e;
            }
            throw typedException;
        }
    }
    
    protected abstract boolean isInitialized();
    
    public abstract static class AbstractBuilder<I extends AbstractConcurrentInitializer<T, E>, T, B extends AbstractBuilder<I, T, B, E>, E extends Exception> extends AbstractSupplier<I, B, E>
    {
        private FailableConsumer<T, ? extends Exception> closer;
        private FailableSupplier<T, ? extends Exception> initializer;
        
        public AbstractBuilder() {
            this.closer = FailableConsumer.nop();
            this.initializer = FailableSupplier.nul();
        }
        
        public FailableConsumer<T, ? extends Exception> getCloser() {
            return this.closer;
        }
        
        public FailableSupplier<T, ? extends Exception> getInitializer() {
            return this.initializer;
        }
        
        public B setCloser(final FailableConsumer<T, ? extends Exception> closer) {
            this.closer = ((closer != null) ? closer : FailableConsumer.nop());
            return this.asThis();
        }
        
        public B setInitializer(final FailableSupplier<T, ? extends Exception> initializer) {
            this.initializer = ((initializer != null) ? initializer : FailableSupplier.nul());
            return this.asThis();
        }
    }
}
