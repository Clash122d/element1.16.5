// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.Map;

public final class NonNullableTransientDependencies
{
    private Map<Object, Set<String>> propertyPathsByTransientEntity;
    
    public void add(final String propertyName, final Object transientEntity) {
        if (this.propertyPathsByTransientEntity == null) {
            this.propertyPathsByTransientEntity = new IdentityHashMap<Object, Set<String>>();
        }
        Set<String> propertyPaths = this.propertyPathsByTransientEntity.get(transientEntity);
        if (propertyPaths == null) {
            propertyPaths = new HashSet<String>();
            this.propertyPathsByTransientEntity.put(transientEntity, propertyPaths);
        }
        propertyPaths.add(propertyName);
    }
    
    public Iterable<Object> getNonNullableTransientEntities() {
        if (this.propertyPathsByTransientEntity == null) {
            return Collections.emptyList();
        }
        return this.propertyPathsByTransientEntity.keySet();
    }
    
    public Iterable<String> getNonNullableTransientPropertyPaths(final Object entity) {
        if (this.propertyPathsByTransientEntity == null) {
            return (Iterable<String>)Collections.emptyList();
        }
        return this.propertyPathsByTransientEntity.get(entity);
    }
    
    public boolean isEmpty() {
        return this.propertyPathsByTransientEntity == null || this.propertyPathsByTransientEntity.isEmpty();
    }
    
    public void resolveNonNullableTransientEntity(final Object entity) {
        if (this.propertyPathsByTransientEntity != null && this.propertyPathsByTransientEntity.remove(entity) == null) {
            throw new IllegalStateException("Attempt to resolve a non-nullable, transient entity that is not a dependency.");
        }
    }
    
    public String toLoggableString(final SharedSessionContractImplementor session) {
        final StringBuilder sb = new StringBuilder(this.getClass().getSimpleName()).append('[');
        if (this.propertyPathsByTransientEntity != null) {
            for (final Map.Entry<Object, Set<String>> entry : this.propertyPathsByTransientEntity.entrySet()) {
                sb.append("transientEntityName=").append(session.bestGuessEntityName(entry.getKey()));
                sb.append(" requiredBy=").append(entry.getValue());
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
