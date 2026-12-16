// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.base;

import com.sekwah.advancedportals.shadowed.guava.annotations.VisibleForTesting;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.Beta;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.io.Serializable;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
public final class Suppliers
{
    private Suppliers() {
    }
    
    public static <F, T> Supplier<T> compose(final Function<? super F, T> function, final Supplier<F> supplier) {
        return new SupplierComposition<Object, T>(function, supplier);
    }
    
    public static <T> Supplier<T> memoize(final Supplier<T> delegate) {
        if (delegate instanceof NonSerializableMemoizingSupplier || delegate instanceof MemoizingSupplier) {
            return delegate;
        }
        return (delegate instanceof Serializable) ? new MemoizingSupplier<T>((Supplier<Object>)delegate) : new NonSerializableMemoizingSupplier<T>((Supplier<Object>)delegate);
    }
    
    public static <T> Supplier<T> memoizeWithExpiration(final Supplier<T> delegate, final long duration, final TimeUnit unit) {
        Preconditions.checkNotNull(delegate);
        Preconditions.checkArgument(duration > 0L, "duration (%s %s) must be > 0", duration, unit);
        return new ExpiringMemoizingSupplier<T>(delegate, unit.toNanos(duration));
    }
    
    @Beta
    @J2ktIncompatible
    @GwtIncompatible
    @IgnoreJRERequirement
    public static <T> Supplier<T> memoizeWithExpiration(final Supplier<T> delegate, final Duration duration) {
        Preconditions.checkNotNull(delegate);
        Preconditions.checkArgument(!duration.isNegative() && !duration.isZero(), "duration (%s) must be > 0", duration);
        return new ExpiringMemoizingSupplier<T>(delegate, Internal.toNanosSaturated(duration));
    }
    
    public static <T> Supplier<T> ofInstance(@ParametricNullness final T instance) {
        return new SupplierOfInstance<T>(instance);
    }
    
    public static <T> Supplier<T> synchronizedSupplier(final Supplier<T> delegate) {
        return new ThreadSafeSupplier<T>(delegate);
    }
    
    public static <T> Function<Supplier<T>, T> supplierFunction() {
        final SupplierFunction<T> sf = (SupplierFunction<T>)SupplierFunctionImpl.INSTANCE;
        return sf;
    }
    
    private static class SupplierComposition<F, T> implements Supplier<T>, Serializable
    {
        final Function<? super F, T> function;
        final Supplier<F> supplier;
        private static final long serialVersionUID = 0L;
        
        SupplierComposition(final Function<? super F, T> function, final Supplier<F> supplier) {
            this.function = Preconditions.checkNotNull(function);
            this.supplier = Preconditions.checkNotNull(supplier);
        }
        
        @ParametricNullness
        @Override
        public T get() {
            return this.function.apply(this.supplier.get());
        }
        
        @Override
        public boolean equals(@CheckForNull final Object obj) {
            if (obj instanceof SupplierComposition) {
                final SupplierComposition<?, ?> that = (SupplierComposition<?, ?>)obj;
                return this.function.equals(that.function) && this.supplier.equals(that.supplier);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.function, this.supplier);
        }
        
        @Override
        public String toString() {
            return "Suppliers.compose(" + this.function + ", " + this.supplier + ")";
        }
    }
    
    @VisibleForTesting
    static class MemoizingSupplier<T> implements Supplier<T>, Serializable
    {
        final Supplier<T> delegate;
        transient volatile boolean initialized;
        @CheckForNull
        transient T value;
        private static final long serialVersionUID = 0L;
        
        MemoizingSupplier(final Supplier<T> delegate) {
            this.delegate = Preconditions.checkNotNull(delegate);
        }
        
        @ParametricNullness
        @Override
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    if (!this.initialized) {
                        final T t = this.delegate.get();
                        this.value = t;
                        this.initialized = true;
                        return t;
                    }
                }
            }
            return NullnessCasts.uncheckedCastNullableTToT(this.value);
        }
        
        @Override
        public String toString() {
            return "Suppliers.memoize(" + (this.initialized ? ("<supplier that returned " + this.value + ">") : this.delegate) + ")";
        }
    }
    
    @VisibleForTesting
    static class NonSerializableMemoizingSupplier<T> implements Supplier<T>
    {
        private static final Supplier<Void> SUCCESSFULLY_COMPUTED;
        private volatile Supplier<T> delegate;
        @CheckForNull
        private T value;
        
        NonSerializableMemoizingSupplier(final Supplier<T> delegate) {
            this.delegate = Preconditions.checkNotNull(delegate);
        }
        
        @ParametricNullness
        @Override
        public T get() {
            if (this.delegate != NonSerializableMemoizingSupplier.SUCCESSFULLY_COMPUTED) {
                synchronized (this) {
                    if (this.delegate != NonSerializableMemoizingSupplier.SUCCESSFULLY_COMPUTED) {
                        final T t = this.delegate.get();
                        this.value = t;
                        this.delegate = (Supplier<T>)NonSerializableMemoizingSupplier.SUCCESSFULLY_COMPUTED;
                        return t;
                    }
                }
            }
            return NullnessCasts.uncheckedCastNullableTToT(this.value);
        }
        
        @Override
        public String toString() {
            final Supplier<T> delegate = this.delegate;
            return "Suppliers.memoize(" + ((delegate == NonSerializableMemoizingSupplier.SUCCESSFULLY_COMPUTED) ? ("<supplier that returned " + this.value + ">") : delegate) + ")";
        }
        
        static {
            SUCCESSFULLY_COMPUTED = (() -> {
                throw new IllegalStateException();
            });
        }
    }
    
    @VisibleForTesting
    static class ExpiringMemoizingSupplier<T> implements Supplier<T>, Serializable
    {
        final Supplier<T> delegate;
        final long durationNanos;
        @CheckForNull
        transient volatile T value;
        transient volatile long expirationNanos;
        private static final long serialVersionUID = 0L;
        
        ExpiringMemoizingSupplier(final Supplier<T> delegate, final long durationNanos) {
            this.delegate = delegate;
            this.durationNanos = durationNanos;
        }
        
        @ParametricNullness
        @Override
        public T get() {
            long nanos = this.expirationNanos;
            final long now = System.nanoTime();
            if (nanos == 0L || now - nanos >= 0L) {
                synchronized (this) {
                    if (nanos == this.expirationNanos) {
                        final T t = this.delegate.get();
                        this.value = t;
                        nanos = now + this.durationNanos;
                        this.expirationNanos = ((nanos == 0L) ? 1L : nanos);
                        return t;
                    }
                }
            }
            return NullnessCasts.uncheckedCastNullableTToT(this.value);
        }
        
        @Override
        public String toString() {
            return "Suppliers.memoizeWithExpiration(" + this.delegate + ", " + this.durationNanos + ", NANOS)";
        }
    }
    
    private static class SupplierOfInstance<T> implements Supplier<T>, Serializable
    {
        @ParametricNullness
        final T instance;
        private static final long serialVersionUID = 0L;
        
        SupplierOfInstance(@ParametricNullness final T instance) {
            this.instance = instance;
        }
        
        @ParametricNullness
        @Override
        public T get() {
            return this.instance;
        }
        
        @Override
        public boolean equals(@CheckForNull final Object obj) {
            if (obj instanceof SupplierOfInstance) {
                final SupplierOfInstance<?> that = (SupplierOfInstance<?>)obj;
                return Objects.equal(this.instance, that.instance);
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.instance);
        }
        
        @Override
        public String toString() {
            return "Suppliers.ofInstance(" + this.instance + ")";
        }
    }
    
    private static class ThreadSafeSupplier<T> implements Supplier<T>, Serializable
    {
        final Supplier<T> delegate;
        private static final long serialVersionUID = 0L;
        
        ThreadSafeSupplier(final Supplier<T> delegate) {
            this.delegate = Preconditions.checkNotNull(delegate);
        }
        
        @ParametricNullness
        @Override
        public T get() {
            synchronized (this.delegate) {
                return this.delegate.get();
            }
        }
        
        @Override
        public String toString() {
            return "Suppliers.synchronizedSupplier(" + this.delegate + ")";
        }
    }
    
    private enum SupplierFunctionImpl implements SupplierFunction<Object>
    {
        INSTANCE;
        
        @CheckForNull
        @Override
        public Object apply(final Supplier<Object> input) {
            return input.get();
        }
        
        @Override
        public String toString() {
            return "Suppliers.supplierFunction()";
        }
    }
    
    private interface SupplierFunction<T> extends Function<Supplier<T>, T>
    {
    }
}
