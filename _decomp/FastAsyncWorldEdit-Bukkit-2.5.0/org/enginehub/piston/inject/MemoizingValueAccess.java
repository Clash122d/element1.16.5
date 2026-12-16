// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import org.enginehub.piston.util.ValueProvider;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.Optional;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;

public final class MemoizingValueAccess implements InjectedValueAccess
{
    private final ReadWriteLock lock;
    private final Map<Key<?>, Optional<?>> memory;
    private final InjectedValueAccess delegate;
    
    public static MemoizingValueAccess wrap(final InjectedValueAccess delegate) {
        if (delegate instanceof MemoizingValueAccess) {
            return (MemoizingValueAccess)delegate;
        }
        return new MemoizingValueAccess(delegate);
    }
    
    private MemoizingValueAccess(final InjectedValueAccess delegate) {
        this.lock = new ReentrantReadWriteLock();
        this.memory = new HashMap<Key<?>, Optional<?>>();
        this.delegate = delegate;
    }
    
    public InjectedValueAccess snapshotMemory() {
        final ImmutableMap.Builder<Key<?>, ValueProvider<InjectedValueAccess, ?>> snapshot = (ImmutableMap.Builder<Key<?>, ValueProvider<InjectedValueAccess, ?>>)ImmutableMap.builder();
        this.lock.readLock().lock();
        try {
            this.memory.forEach((k, v) -> snapshot.put((Object)k, (Object)ValueProvider.constant((Object)v.orElse(null))));
        }
        finally {
            this.lock.readLock().unlock();
        }
        return MapBackedValueStore.create((Map<Key<?>, ValueProvider<InjectedValueAccess, ?>>)snapshot.build());
    }
    
    @Override
    public <T> Optional<T> injectedValue(final Key<T> key, final InjectedValueAccess context) {
        this.lock.readLock().lock();
        try {
            final Optional<?> result = this.memory.get(key);
            if (result != null) {
                return (Optional<T>)result;
            }
        }
        finally {
            this.lock.readLock().unlock();
        }
        this.lock.writeLock().lock();
        try {
            Optional<?> result = this.memory.get(key);
            if (result == null) {
                result = this.delegate.injectedValue((Key<?>)key, context);
                this.memory.put(key, result);
            }
            return (Optional<T>)result;
        }
        finally {
            this.lock.writeLock().unlock();
        }
    }
}
