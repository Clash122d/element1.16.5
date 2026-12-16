// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.repository.yml;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSetter;
import java.util.Iterator;
import ru.cwcode.tkach.config.server.ServerPlatform;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonGetter;
import java.util.List;
import java.util.function.Function;
import java.util.Set;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import java.util.LinkedHashMap;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.repository.Repository;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

public class YmlRepository<K, E extends RepositoryEntry<K>> extends YmlConfig implements Repository<K, E>, Reloadable
{
    LinkedHashMap<K, E> entries;
    
    public YmlRepository() {
        this.entries = new LinkedHashMap<K, E>();
    }
    
    @Nullable
    @Override
    public E getOrNull(final K key) {
        return this.entries.get(key);
    }
    
    @Override
    public boolean put(final K key, final E entry) {
        return this.entries.put(key, entry) != null;
    }
    
    @Override
    public boolean remove(final K key) {
        return this.entries.remove(key) != null;
    }
    
    @Override
    public Collection<E> list() {
        return this.entries.values();
    }
    
    @Override
    public Set<K> keys() {
        return this.entries.keySet();
    }
    
    @Override
    public E computeIfAbsent(final K key, final Function<? super K, ? extends E> mappingFunction) {
        return this.entries.computeIfAbsent(key, mappingFunction);
    }
    
    @Override
    public boolean reload() {
        return this.manager.load(this.name(), this.getClass()) != null;
    }
    
    @JsonGetter("entries")
    private List<E> serialize() {
        return List.copyOf((Collection<? extends E>)this.entries.values());
    }
    
    @JsonSetter("entries")
    private void deserialize(final List<E> entries) {
        this.entries.clear();
        for (final E entry : entries) {
            if (this.entries.put(entry.getKey(), entry) != null) {
                this.manager.platform().warning(ServerPlatform.l10n.get("repository.duplicate", new Object[] { this.name(), ((RepositoryEntry<Object>)entry).getKey() }));
            }
        }
    }
}
