// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import com.google.common.collect.ImmutableMap;
import java.util.function.Supplier;
import java.util.function.Consumer;
import com.google.common.collect.Maps;
import java.util.Optional;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.Nonnull;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.Map;

final class MetadataMapImpl implements MetadataMap
{
    private final Map<MetadataKey<?>, Object> map;
    private final ReentrantLock lock;
    
    MetadataMapImpl() {
        this.map = new HashMap<MetadataKey<?>, Object>();
        this.lock = new ReentrantLock();
    }
    
    @Override
    public <T> void put(@Nonnull final MetadataKey<T> key, @Nonnull final T value) {
        this.internalPut(key, value);
    }
    
    @Override
    public <T> void put(@Nonnull final MetadataKey<T> key, @Nonnull final TransientValue<T> value) {
        this.internalPut(key, value);
    }
    
    private void internalPut(final MetadataKey<?> key, final Object value) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        this.lock.lock();
        try {
            MetadataKey<?> existing = null;
            for (final MetadataKey<?> k : this.map.keySet()) {
                if (k.equals(key)) {
                    existing = k;
                    break;
                }
            }
            if (existing != null && !existing.getType().equals((Object)key.getType())) {
                throw new ClassCastException("Cannot cast key with id " + key.getId() + " with type " + key.getType().getRawType() + " to existing stored type " + existing.getType().getRawType());
            }
            this.map.put(key, value);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public <T> void forcePut(@Nonnull final MetadataKey<T> key, @Nonnull final T value) {
        this.internalForcePut(key, value);
    }
    
    @Override
    public <T> void forcePut(@Nonnull final MetadataKey<T> key, @Nonnull final TransientValue<T> value) {
        this.internalForcePut(key, value);
    }
    
    private void internalForcePut(final MetadataKey<?> key, final Object value) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        this.lock.lock();
        try {
            this.map.put(key, value);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public <T> boolean putIfAbsent(@Nonnull final MetadataKey<T> key, @Nonnull final T value) {
        return this.internalPutIfAbsent(key, value);
    }
    
    @Override
    public <T> boolean putIfAbsent(@Nonnull final MetadataKey<T> key, @Nonnull final TransientValue<T> value) {
        return this.internalPutIfAbsent(key, value);
    }
    
    private boolean internalPutIfAbsent(final MetadataKey<?> key, final Object value) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        this.lock.lock();
        try {
            this.cleanup();
            return this.map.putIfAbsent(key, value) == null;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Nonnull
    @Override
    public <T> Optional<T> get(@Nonnull final MetadataKey<T> key) {
        Objects.requireNonNull(key, "key");
        this.lock.lock();
        try {
            Map.Entry<MetadataKey<?>, Object> existing = null;
            final Iterator<Map.Entry<MetadataKey<?>, Object>> it = this.map.entrySet().iterator();
            while (it.hasNext()) {
                final Map.Entry<MetadataKey<?>, Object> kv = it.next();
                if (kv.getValue() instanceof TransientValue) {
                    final TransientValue<?> transientValue = kv.getValue();
                    final Object unboxed = transientValue.getOrNull();
                    if (unboxed == null) {
                        it.remove();
                    }
                    else {
                        if (kv.getKey().equals(key)) {
                            existing = Maps.immutableEntry((Object)kv.getKey(), unboxed);
                            break;
                        }
                        continue;
                    }
                }
                else {
                    if (kv.getKey().equals(key)) {
                        existing = kv;
                        break;
                    }
                    continue;
                }
            }
            if (existing == null) {
                return Optional.empty();
            }
            if (!existing.getKey().getType().equals((Object)key.getType())) {
                throw new ClassCastException("Cannot cast key with id " + key.getId() + " with type " + key.getType().getRawType() + " to existing stored type " + existing.getKey().getType().getRawType());
            }
            return Optional.of(key.cast(existing.getValue()));
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Nonnull
    @Override
    public <T> boolean ifPresent(@Nonnull final MetadataKey<T> key, @Nonnull final Consumer<? super T> action) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(action, "action");
        final Optional<T> opt = this.get(key);
        if (!opt.isPresent()) {
            return false;
        }
        action.accept(opt.get());
        return true;
    }
    
    @Override
    public <T> T getOrNull(@Nonnull final MetadataKey<T> key) {
        Objects.requireNonNull(key, "key");
        return this.get(key).orElse(null);
    }
    
    @Nonnull
    @Override
    public <T> T getOrDefault(@Nonnull final MetadataKey<T> key, final T def) {
        Objects.requireNonNull(key, "key");
        return this.get(key).orElse(def);
    }
    
    @Nonnull
    @Override
    public <T> T getOrPut(@Nonnull final MetadataKey<T> key, @Nonnull final Supplier<? extends T> def) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(def, "def");
        this.lock.lock();
        try {
            Map.Entry<MetadataKey<?>, Object> existing = null;
            final Iterator<Map.Entry<MetadataKey<?>, Object>> it = this.map.entrySet().iterator();
            while (it.hasNext()) {
                final Map.Entry<MetadataKey<?>, Object> kv = it.next();
                if (kv.getValue() instanceof TransientValue) {
                    final TransientValue<?> transientValue = kv.getValue();
                    final Object unboxed = transientValue.getOrNull();
                    if (unboxed == null) {
                        it.remove();
                    }
                    else {
                        if (kv.getKey().equals(key)) {
                            existing = Maps.immutableEntry((Object)kv.getKey(), unboxed);
                            break;
                        }
                        continue;
                    }
                }
                else {
                    if (kv.getKey().equals(key)) {
                        existing = kv;
                        break;
                    }
                    continue;
                }
            }
            if (existing == null) {
                final T t = (T)def.get();
                Objects.requireNonNull(t, "supplied def");
                this.map.put(key, t);
                return t;
            }
            if (!existing.getKey().getType().equals((Object)key.getType())) {
                throw new ClassCastException("Cannot cast key with id " + key.getId() + " with type " + key.getType().getRawType() + " to existing stored type " + existing.getKey().getType().getRawType());
            }
            return key.cast(existing.getValue());
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Nonnull
    @Override
    public <T> T getOrPutExpiring(@Nonnull final MetadataKey<T> key, @Nonnull final Supplier<? extends TransientValue<T>> def) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(def, "def");
        this.lock.lock();
        try {
            Map.Entry<MetadataKey<?>, Object> existing = null;
            final Iterator<Map.Entry<MetadataKey<?>, Object>> it = this.map.entrySet().iterator();
            while (it.hasNext()) {
                final Map.Entry<MetadataKey<?>, Object> kv = it.next();
                if (kv.getValue() instanceof TransientValue) {
                    final TransientValue<?> transientValue = kv.getValue();
                    final Object unboxed = transientValue.getOrNull();
                    if (unboxed == null) {
                        it.remove();
                    }
                    else {
                        if (kv.getKey().equals(key)) {
                            existing = Maps.immutableEntry((Object)kv.getKey(), unboxed);
                            break;
                        }
                        continue;
                    }
                }
                else {
                    if (kv.getKey().equals(key)) {
                        existing = kv;
                        break;
                    }
                    continue;
                }
            }
            if (existing == null) {
                final TransientValue<T> t = (TransientValue<T>)def.get();
                Objects.requireNonNull(t, "supplied def");
                final T value = t.getOrNull();
                if (value == null) {
                    throw new IllegalArgumentException("Transient value already expired: " + t);
                }
                this.map.put(key, t);
                return value;
            }
            else {
                if (!existing.getKey().getType().equals((Object)key.getType())) {
                    throw new ClassCastException("Cannot cast key with id " + key.getId() + " with type " + key.getType().getRawType() + " to existing stored type " + existing.getKey().getType().getRawType());
                }
                return key.cast(existing.getValue());
            }
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public boolean has(@Nonnull final MetadataKey<?> key) {
        Objects.requireNonNull(key, "key");
        this.lock.lock();
        try {
            Map.Entry<MetadataKey<?>, Object> existing = null;
            final Iterator<Map.Entry<MetadataKey<?>, Object>> it = this.map.entrySet().iterator();
            while (it.hasNext()) {
                final Map.Entry<MetadataKey<?>, Object> kv = it.next();
                if (kv.getValue() instanceof TransientValue) {
                    final TransientValue<?> transientValue = kv.getValue();
                    if (transientValue.shouldExpire()) {
                        it.remove();
                        continue;
                    }
                }
                if (kv.getKey().equals(key)) {
                    existing = kv;
                    break;
                }
            }
            return existing != null && existing.getKey().getType().equals((Object)key.getType());
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public boolean remove(@Nonnull final MetadataKey<?> key) {
        Objects.requireNonNull(key, "key");
        this.lock.lock();
        try {
            return this.map.remove(key) != null;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public void clear() {
        this.lock.lock();
        try {
            this.map.clear();
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Nonnull
    @Override
    public ImmutableMap<MetadataKey<?>, Object> asMap() {
        this.lock.lock();
        try {
            return (ImmutableMap<MetadataKey<?>, Object>)ImmutableMap.copyOf((Map)this.map);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public boolean isEmpty() {
        this.lock.lock();
        try {
            this.cleanup();
            return this.map.isEmpty();
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public void cleanup() {
        this.lock.lock();
        try {
            this.map.values().removeIf(o -> o instanceof TransientValue && ((TransientValue)o).shouldExpire());
        }
        finally {
            this.lock.unlock();
        }
    }
}
