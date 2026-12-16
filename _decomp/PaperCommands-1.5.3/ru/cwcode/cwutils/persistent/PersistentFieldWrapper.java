// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.persistent;

import org.bukkit.persistence.PersistentDataHolder;
import java.util.Optional;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataType;

public class PersistentFieldWrapper<Z>
{
    private final PersistentDataType<?, Z> type;
    private final NamespacedKey key;
    
    public PersistentFieldWrapper(final PersistentDataType<?, Z> type, final NamespacedKey key) {
        this.type = type;
        this.key = key;
    }
    
    public PersistentFieldWrapper(final PersistentDataType<?, Z> type, final String key) {
        this(type, NamespacedKey.fromString(key));
    }
    
    public Z getOrNull(final PersistentDataContainer container) {
        return (Z)container.get(this.key, (PersistentDataType)this.type);
    }
    
    public Optional<Z> get(final PersistentDataContainer container) {
        return Optional.ofNullable(this.getOrNull(container));
    }
    
    public Optional<Z> set(final PersistentDataContainer container, final Z value) {
        final Optional<Z> previous = this.get(container);
        container.set(this.key, (PersistentDataType)this.type, (Object)value);
        return previous;
    }
    
    public Optional<Z> remove(final PersistentDataContainer container) {
        final Optional<Z> previous = this.get(container);
        container.remove(this.key);
        return previous;
    }
    
    public Z getOrNull(final PersistentDataHolder holder) {
        return this.getOrNull(holder.getPersistentDataContainer());
    }
    
    public Optional<Z> get(final PersistentDataHolder holder) {
        return this.get(holder.getPersistentDataContainer());
    }
    
    public Optional<Z> set(final PersistentDataHolder holder, final Z value) {
        return this.set(holder.getPersistentDataContainer(), value);
    }
    
    public Optional<Z> remove(final PersistentDataHolder holder) {
        return this.remove(holder.getPersistentDataContainer());
    }
}
