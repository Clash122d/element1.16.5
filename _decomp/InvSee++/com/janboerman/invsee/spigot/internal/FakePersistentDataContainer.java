// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal;

import java.io.IOException;
import java.net.UnknownServiceException;
import java.util.Objects;
import java.util.Iterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import java.util.HashMap;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;
import java.util.Map;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.bukkit.persistence.PersistentDataContainer;

public class FakePersistentDataContainer implements PersistentDataContainer
{
    private final PersistentDataAdapterContext context;
    private final Map<NamespacedKey, Map<PersistentDataType, Object>> map;
    
    public FakePersistentDataContainer() {
        this((PersistentDataAdapterContext)new FakePersistentDataAdapterContext());
    }
    
    FakePersistentDataContainer(final PersistentDataAdapterContext context) {
        this.map = new HashMap<NamespacedKey, Map<PersistentDataType, Object>>();
        this.context = context;
    }
    
    public <T, Z> void set(final NamespacedKey namespacedKey, final PersistentDataType<T, Z> persistentDataType, final Z z) {
        this.map.computeIfAbsent(namespacedKey, k -> new HashMap()).put((Object)persistentDataType, (Object)z);
    }
    
    public <T, Z> boolean has(final NamespacedKey namespacedKey, final PersistentDataType<T, Z> persistentDataType) {
        final Map<PersistentDataType, Object> inner = this.map.get(namespacedKey);
        return inner != null && inner.containsKey(persistentDataType);
    }
    
    public boolean has(@NotNull final NamespacedKey namespacedKey) {
        return this.map.containsKey(namespacedKey);
    }
    
    public <T, Z> Z get(final NamespacedKey namespacedKey, final PersistentDataType<T, Z> persistentDataType) {
        final Map<PersistentDataType, Object> inner = this.map.get(namespacedKey);
        if (inner == null) {
            return null;
        }
        return (Z)inner.get(persistentDataType);
    }
    
    public <T, Z> Z getOrDefault(final NamespacedKey namespacedKey, final PersistentDataType<T, Z> persistentDataType, final Z z) {
        final Map<PersistentDataType, Object> inner = this.map.get(namespacedKey);
        if (inner == null) {
            return z;
        }
        if (inner.containsKey(persistentDataType)) {
            return (Z)inner.get(persistentDataType);
        }
        return z;
    }
    
    public Set<NamespacedKey> getKeys() {
        return this.map.keySet();
    }
    
    public void remove(final NamespacedKey namespacedKey) {
        this.map.remove(namespacedKey);
    }
    
    public boolean isEmpty() {
        return this.map.isEmpty();
    }
    
    public void copyTo(@NotNull final PersistentDataContainer persistentDataContainer, final boolean replace) {
        final FakePersistentDataContainer other = (FakePersistentDataContainer)persistentDataContainer;
        if (replace) {
            other.map.putAll(this.map);
        }
        else {
            for (final Map.Entry<NamespacedKey, Map<PersistentDataType, Object>> entry : this.map.entrySet()) {
                other.map.putIfAbsent(entry.getKey(), entry.getValue());
            }
        }
    }
    
    public PersistentDataAdapterContext getAdapterContext() {
        return this.context;
    }
    
    @Override
    public int hashCode() {
        return 3 + this.map.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FakePersistentDataContainer) {
            final FakePersistentDataContainer fakeThat = (FakePersistentDataContainer)obj;
            return Objects.equals(this.map, fakeThat.map);
        }
        if (!(obj instanceof PersistentDataContainer)) {
            return false;
        }
        final PersistentDataContainer that = (PersistentDataContainer)obj;
        if (!Objects.equals(this.getKeys(), that.getKeys())) {
            return false;
        }
        for (final NamespacedKey key : this.getKeys()) {
            final Map<PersistentDataType, Object> innerMap = this.map.get(key);
            for (final Map.Entry<PersistentDataType, Object> entry : innerMap.entrySet()) {
                final PersistentDataType pdt = entry.getKey();
                final Object myValue = entry.getValue();
                final Object otherValue = that.get(key, pdt);
                if (!Objects.equals(myValue, otherValue)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public byte[] serializeToBytes() throws IOException {
        throw new UnknownServiceException("Can't serialize fake data");
    }
    
    public void readFromBytes(final byte[] bytes, final boolean b) throws IOException {
        throw new UnknownServiceException("Can't deserialize fake data");
    }
    
    public void readFromBytes(final byte[] bytes) throws IOException {
        super.readFromBytes(bytes);
    }
}
