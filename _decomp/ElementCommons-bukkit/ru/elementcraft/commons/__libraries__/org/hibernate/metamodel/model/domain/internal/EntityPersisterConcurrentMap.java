// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.concurrent.ConcurrentHashMap;

public final class EntityPersisterConcurrentMap
{
    private final ConcurrentHashMap<String, EntityPersisterHolder> map;
    private volatile EntityPersister[] values;
    private volatile String[] keys;
    
    public EntityPersisterConcurrentMap() {
        this.map = new ConcurrentHashMap<String, EntityPersisterHolder>();
        this.values = new EntityPersister[0];
        this.keys = new String[0];
    }
    
    public EntityPersister get(final String name) {
        final EntityPersisterHolder entityPersisterHolder = this.map.get(name);
        if (entityPersisterHolder != null) {
            return entityPersisterHolder.entityPersister;
        }
        return null;
    }
    
    public EntityPersister[] values() {
        return this.values;
    }
    
    public synchronized void put(final String name, final EntityPersister entityPersister) {
        this.map.put(name, new EntityPersisterHolder(entityPersister));
        this.recomputeValues();
    }
    
    public synchronized void putIfAbsent(final String name, final EntityPersister entityPersister) {
        this.map.putIfAbsent(name, new EntityPersisterHolder(entityPersister));
        this.recomputeValues();
    }
    
    public boolean containsKey(final String name) {
        return this.map.containsKey(name);
    }
    
    public String[] keys() {
        return this.keys;
    }
    
    private void recomputeValues() {
        final int size = this.map.size();
        final EntityPersister[] newValues = new EntityPersister[size];
        final String[] newKeys = new String[size];
        int i = 0;
        for (final Map.Entry<String, EntityPersisterHolder> e : this.map.entrySet()) {
            newValues[i] = e.getValue().entityPersister;
            newKeys[i] = e.getKey();
            ++i;
        }
        this.values = newValues;
        this.keys = newKeys;
    }
    
    @Deprecated(forRemoval = true)
    public Map<String, EntityPersister> convertToMap() {
        return this.map.entrySet().stream().collect(Collectors.toUnmodifiableMap((Function<? super Object, ? extends String>)Map.Entry::getKey, e -> e.getValue().entityPersister));
    }
    
    private static final class EntityPersisterHolder
    {
        private final EntityPersister entityPersister;
        
        EntityPersisterHolder(final EntityPersister entityPersister) {
            Objects.requireNonNull(entityPersister);
            this.entityPersister = entityPersister;
        }
    }
}
