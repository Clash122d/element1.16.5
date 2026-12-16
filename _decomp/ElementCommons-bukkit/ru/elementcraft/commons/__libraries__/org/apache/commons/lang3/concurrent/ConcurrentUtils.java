// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.Validate;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception.ExceptionUtils;

public class ConcurrentUtils
{
    static Throwable checkedException(final Throwable ex) {
        Validate.isTrue(ExceptionUtils.isChecked(ex), "Not a checked exception: " + ex, new Object[0]);
        return ex;
    }
    
    public static <T> Future<T> constantFuture(final T value) {
        return new ConstantFuture<T>(value);
    }
    
    public static <K, V> V createIfAbsent(final ConcurrentMap<K, V> map, final K key, final ConcurrentInitializer<V> init) throws ConcurrentException {
        if (map == null || init == null) {
            return null;
        }
        final V value = map.get(key);
        if (value == null) {
            return putIfAbsent(map, key, init.get());
        }
        return value;
    }
    
    public static <K, V> V createIfAbsentUnchecked(final ConcurrentMap<K, V> map, final K key, final ConcurrentInitializer<V> init) {
        try {
            return (V)createIfAbsent((ConcurrentMap<Object, Object>)map, key, (ConcurrentInitializer<Object>)init);
        }
        catch (final ConcurrentException cex) {
            throw new ConcurrentRuntimeException(cex.getCause());
        }
    }
    
    public static ConcurrentException extractCause(final ExecutionException ex) {
        if (ex == null || ex.getCause() == null) {
            return null;
        }
        ExceptionUtils.throwUnchecked(ex.getCause());
        return new ConcurrentException(ex.getMessage(), ex.getCause());
    }
    
    public static ConcurrentRuntimeException extractCauseUnchecked(final ExecutionException ex) {
        if (ex == null || ex.getCause() == null) {
            return null;
        }
        ExceptionUtils.throwUnchecked(ex.getCause());
        return new ConcurrentRuntimeException(ex.getMessage(), ex.getCause());
    }
    
    public static void handleCause(final ExecutionException ex) throws ConcurrentException {
        final ConcurrentException cause = extractCause(ex);
        if (cause != null) {
            throw cause;
        }
    }
    
    public static void handleCauseUnchecked(final ExecutionException ex) {
        final ConcurrentRuntimeException cause = extractCauseUnchecked(ex);
        if (cause != null) {
            throw cause;
        }
    }
    
    public static <T> T initialize(final ConcurrentInitializer<T> initializer) throws ConcurrentException {
        return (initializer != null) ? initializer.get() : null;
    }
    
    public static <T> T initializeUnchecked(final ConcurrentInitializer<T> initializer) {
        try {
            return (T)initialize((ConcurrentInitializer<Object>)initializer);
        }
        catch (final ConcurrentException cex) {
            throw new ConcurrentRuntimeException(cex.getCause());
        }
    }
    
    public static <K, V> V putIfAbsent(final ConcurrentMap<K, V> map, final K key, final V value) {
        if (map == null) {
            return null;
        }
        final V result = map.putIfAbsent(key, value);
        return (result != null) ? result : value;
    }
    
    private ConcurrentUtils() {
    }
    
    static final class ConstantFuture<T> implements Future<T>
    {
        private final T value;
        
        ConstantFuture(final T value) {
            this.value = value;
        }
        
        @Override
        public boolean cancel(final boolean mayInterruptIfRunning) {
            return false;
        }
        
        @Override
        public T get() {
            return this.value;
        }
        
        @Override
        public T get(final long timeout, final TimeUnit unit) {
            return this.value;
        }
        
        @Override
        public boolean isCancelled() {
            return false;
        }
        
        @Override
        public boolean isDone() {
            return true;
        }
    }
}
