// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.Collections;
import java.util.Set;
import java.util.IdentityHashMap;
import java.util.Map;

public class MergeContext implements Map<Object, Object>
{
    private final EventSource session;
    private final EntityCopyObserver entityCopyObserver;
    private final Map<Object, Object> mergeToManagedEntityXref;
    private final Map<Object, Object> managedToMergeEntityXref;
    private final Map<Object, Boolean> mergeEntityToOperatedOnFlagMap;
    
    public MergeContext(final EventSource session, final EntityCopyObserver entityCopyObserver) {
        this.mergeToManagedEntityXref = new IdentityHashMap<Object, Object>(10);
        this.managedToMergeEntityXref = new IdentityHashMap<Object, Object>(10);
        this.mergeEntityToOperatedOnFlagMap = new IdentityHashMap<Object, Boolean>(10);
        this.session = session;
        this.entityCopyObserver = entityCopyObserver;
    }
    
    @Override
    public void clear() {
        this.mergeToManagedEntityXref.clear();
        this.managedToMergeEntityXref.clear();
        this.mergeEntityToOperatedOnFlagMap.clear();
    }
    
    @Override
    public boolean containsKey(final Object mergeEntity) {
        if (mergeEntity == null) {
            throw new NullPointerException("null entities are not supported by " + this.getClass().getName());
        }
        return this.mergeToManagedEntityXref.containsKey(mergeEntity);
    }
    
    @Override
    public boolean containsValue(final Object managedEntity) {
        if (managedEntity == null) {
            throw new NullPointerException("null copies are not supported by " + this.getClass().getName());
        }
        return this.managedToMergeEntityXref.containsKey(managedEntity);
    }
    
    @Override
    public Set<Entry<Object, Object>> entrySet() {
        return Collections.unmodifiableSet((Set<? extends Entry<Object, Object>>)this.mergeToManagedEntityXref.entrySet());
    }
    
    @Override
    public Object get(final Object mergeEntity) {
        if (mergeEntity == null) {
            throw new NullPointerException("null entities are not supported by " + this.getClass().getName());
        }
        return this.mergeToManagedEntityXref.get(mergeEntity);
    }
    
    @Override
    public boolean isEmpty() {
        return this.mergeToManagedEntityXref.isEmpty();
    }
    
    @Override
    public Set<Object> keySet() {
        return Collections.unmodifiableSet((Set<?>)this.mergeToManagedEntityXref.keySet());
    }
    
    @Override
    public Object put(final Object mergeEntity, final Object managedEntity) {
        return this.put(mergeEntity, managedEntity, Boolean.FALSE);
    }
    
    public Object put(final Object mergeEntity, final Object managedEntity, final boolean isOperatedOn) {
        if (mergeEntity == null || managedEntity == null) {
            throw new NullPointerException("null merge and managed entities are not supported by " + this.getClass().getName());
        }
        final Object oldManagedEntity = this.mergeToManagedEntityXref.put(mergeEntity, managedEntity);
        final Boolean oldOperatedOn = this.mergeEntityToOperatedOnFlagMap.put(mergeEntity, isOperatedOn);
        final Object oldMergeEntity = this.managedToMergeEntityXref.put(managedEntity, mergeEntity);
        if (oldManagedEntity == null) {
            if (oldMergeEntity != null) {
                this.entityCopyObserver.entityCopyDetected(managedEntity, mergeEntity, oldMergeEntity, this.session);
            }
            if (oldOperatedOn != null) {
                throw new IllegalStateException("MergeContext#mergeEntityToOperatedOnFlagMap contains a merge entity " + this.printEntity(mergeEntity) + ", but MergeContext#mergeToManagedEntityXref does not.");
            }
        }
        else {
            if (oldManagedEntity != managedEntity) {
                throw new IllegalArgumentException("Error occurred while storing a merge Entity " + this.printEntity(mergeEntity) + ". It was previously associated with managed entity " + this.printEntity(oldManagedEntity) + ". Attempted to replace managed entity with " + this.printEntity(managedEntity));
            }
            if (oldOperatedOn == null) {
                throw new IllegalStateException("MergeContext#mergeToManagedEntityXref contained a merge entity " + this.printEntity(mergeEntity) + ", but MergeContext#mergeEntityToOperatedOnFlagMap did not.");
            }
        }
        return oldManagedEntity;
    }
    
    @Override
    public void putAll(final Map<?, ?> map) {
        for (final Entry<?, ?> entry : map.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }
    
    @Override
    public Object remove(final Object mergeEntity) {
        throw new UnsupportedOperationException(String.format("Operation not supported: %s.remove()", this.getClass().getName()));
    }
    
    @Override
    public int size() {
        return this.mergeToManagedEntityXref.size();
    }
    
    @Override
    public Collection<Object> values() {
        return Collections.unmodifiableSet((Set<?>)this.managedToMergeEntityXref.keySet());
    }
    
    public boolean isOperatedOn(final Object mergeEntity) {
        if (mergeEntity == null) {
            throw new NullPointerException("null merge entities are not supported by " + this.getClass().getName());
        }
        final Boolean isOperatedOn = this.mergeEntityToOperatedOnFlagMap.get(mergeEntity);
        return isOperatedOn != null && isOperatedOn;
    }
    
    public void setOperatedOn(final Object mergeEntity, final boolean isOperatedOn) {
        if (mergeEntity == null) {
            throw new NullPointerException("null entities are not supported by " + this.getClass().getName());
        }
        if (!this.mergeEntityToOperatedOnFlagMap.containsKey(mergeEntity) || !this.mergeToManagedEntityXref.containsKey(mergeEntity)) {
            throw new IllegalStateException("called MergeContext#setOperatedOn() for mergeEntity not found in MergeContext");
        }
        this.mergeEntityToOperatedOnFlagMap.put(mergeEntity, isOperatedOn);
    }
    
    public Map<Object, Object> invertMap() {
        return Collections.unmodifiableMap((Map<?, ?>)this.managedToMergeEntityXref);
    }
    
    private String printEntity(final Object entity) {
        if (this.session.getPersistenceContextInternal().getEntry(entity) != null) {
            return MessageHelper.infoString(this.session.getEntityName(entity), this.session.getIdentifier(entity));
        }
        return "[" + entity;
    }
    
    public EventSource getEventSource() {
        return this.session;
    }
}
