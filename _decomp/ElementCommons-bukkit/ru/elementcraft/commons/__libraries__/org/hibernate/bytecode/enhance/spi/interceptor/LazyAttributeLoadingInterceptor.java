// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import java.util.Collections;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.CollectionTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Set;

public class LazyAttributeLoadingInterceptor extends AbstractLazyLoadInterceptor
{
    private final Object identifier;
    private Set<String> lazyFields;
    private Set<String> initializedLazyFields;
    private Set<String> mutableLazyFields;
    
    public LazyAttributeLoadingInterceptor(final String entityName, final Object identifier, final Set<String> lazyFields, final SharedSessionContractImplementor session) {
        super(entityName, session);
        this.identifier = identifier;
        this.lazyFields = CollectionHelper.toSmallSet(lazyFields);
    }
    
    @Override
    public Object getIdentifier() {
        return this.identifier;
    }
    
    @Override
    protected Object handleRead(final Object target, final String attributeName, final Object value) {
        if (!this.isAttributeLoaded(attributeName)) {
            final Object loadedValue = this.fetchAttribute(target, attributeName);
            this.attributeInitialized(attributeName);
            return loadedValue;
        }
        return value;
    }
    
    @Override
    protected Object handleWrite(final Object target, final String attributeName, final Object oldValue, final Object newValue) {
        if (!this.isAttributeLoaded(attributeName)) {
            this.attributeInitialized(attributeName);
        }
        return newValue;
    }
    
    public Object fetchAttribute(final Object target, final String attributeName) {
        return this.loadAttribute(target, attributeName);
    }
    
    protected Object loadAttribute(final Object target, final String attributeName) {
        return EnhancementHelper.performWork((BytecodeLazyAttributeInterceptor)this, (session, isTemporarySession) -> {
            final EntityPersister persister = session.getFactory().getMappingMetamodel().getEntityDescriptor(this.getEntityName());
            if (isTemporarySession) {
                final Object id = persister.getIdentifier(target, session);
                final Object[] loadedState = null;
                final boolean existsInDb = true;
                session.getPersistenceContextInternal().addEntity(target, Status.READ_ONLY, loadedState, session.generateEntityKey(id, persister), persister.getVersion(target), LockMode.NONE, true, persister, true);
            }
            final LazyPropertyInitializer initializer = (LazyPropertyInitializer)persister;
            final Object loadedValue = initializer.initializeLazyProperty(attributeName, target, session);
            this.takeCollectionSizeSnapshot(target, attributeName, loadedValue);
            return loadedValue;
        }, this.getEntityName(), attributeName);
    }
    
    @Override
    public boolean isAttributeLoaded(final String fieldName) {
        return !this.isLazyAttribute(fieldName) || this.isInitializedLazyField(fieldName);
    }
    
    private boolean isLazyAttribute(final String fieldName) {
        return this.lazyFields.contains(fieldName);
    }
    
    private boolean isInitializedLazyField(final String fieldName) {
        return this.initializedLazyFields != null && this.initializedLazyFields.contains(fieldName);
    }
    
    @Override
    public boolean hasAnyUninitializedAttributes() {
        if (this.lazyFields.isEmpty()) {
            return false;
        }
        if (this.initializedLazyFields == null) {
            return true;
        }
        for (final String fieldName : this.lazyFields) {
            if (!this.initializedLazyFields.contains(fieldName)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(entityName=" + this.getEntityName() + " ,lazyFields=" + this.lazyFields;
    }
    
    private void takeCollectionSizeSnapshot(final Object target, final String fieldName, final Object value) {
        if (value instanceof Collection && ManagedTypeHelper.isSelfDirtinessTracker(target)) {
            final SelfDirtinessTracker targetSDT = ManagedTypeHelper.asSelfDirtinessTracker(target);
            CollectionTracker tracker = targetSDT.$$_hibernate_getCollectionTracker();
            if (tracker == null) {
                targetSDT.$$_hibernate_clearDirtyAttributes();
                tracker = targetSDT.$$_hibernate_getCollectionTracker();
            }
            if (value instanceof PersistentCollection && !((PersistentCollection)value).wasInitialized()) {
                return;
            }
            tracker.add(fieldName, ((Collection)value).size());
        }
    }
    
    @Override
    public void attributeInitialized(final String name) {
        if (!this.isLazyAttribute(name)) {
            return;
        }
        if (this.initializedLazyFields == null) {
            this.initializedLazyFields = new HashSet<String>();
        }
        this.initializedLazyFields.add(name);
    }
    
    @Override
    public Set<String> getInitializedLazyAttributeNames() {
        return (this.initializedLazyFields == null) ? Collections.emptySet() : this.initializedLazyFields;
    }
    
    public void addLazyFieldByGraph(final String fieldName) {
        if (this.mutableLazyFields == null) {
            this.mutableLazyFields = new HashSet<String>(this.lazyFields);
            this.lazyFields = this.mutableLazyFields;
        }
        this.mutableLazyFields.add(fieldName);
    }
    
    public void clearInitializedLazyFields() {
        this.initializedLazyFields = null;
    }
}
