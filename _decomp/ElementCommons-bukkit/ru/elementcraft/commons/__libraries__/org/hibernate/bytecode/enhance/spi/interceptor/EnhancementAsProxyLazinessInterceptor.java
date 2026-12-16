// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.BytecodeLogging;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.util.Set;

public class EnhancementAsProxyLazinessInterceptor extends AbstractLazyLoadInterceptor
{
    private final Set<String> identifierAttributeNames;
    private final CompositeType nonAggregatedCidMapper;
    private final EntityKey entityKey;
    private final boolean inLineDirtyChecking;
    private Set<String> writtenFieldNames;
    private Set<String> collectionAttributeNames;
    private Status status;
    private final boolean initializeBeforeWrite;
    
    public EnhancementAsProxyLazinessInterceptor(final String entityName, final Set<String> identifierAttributeNames, final CompositeType nonAggregatedCidMapper, final EntityKey entityKey, final SharedSessionContractImplementor session) {
        super(entityName, session);
        this.identifierAttributeNames = identifierAttributeNames;
        assert identifierAttributeNames != null;
        this.nonAggregatedCidMapper = nonAggregatedCidMapper;
        assert identifierAttributeNames.size() == 1;
        this.entityKey = entityKey;
        final EntityPersister entityPersister = session.getFactory().getMappingMetamodel().getEntityDescriptor(entityName);
        if (entityPersister.hasCollections()) {
            final Type[] propertyTypes = entityPersister.getPropertyTypes();
            final String[] propertyNames = entityPersister.getPropertyNames();
            this.collectionAttributeNames = new HashSet<String>();
            for (int i = 0; i < propertyTypes.length; ++i) {
                final Type propertyType = propertyTypes[i];
                if (propertyType instanceof CollectionType) {
                    this.collectionAttributeNames.add(propertyNames[i]);
                }
            }
        }
        this.inLineDirtyChecking = ManagedTypeHelper.isSelfDirtinessTrackerType(entityPersister.getMappedClass());
        this.initializeBeforeWrite = (!this.inLineDirtyChecking || !entityPersister.getEntityMetamodel().isDynamicUpdate() || entityPersister.isVersioned());
        this.status = Status.UNINITIALIZED;
    }
    
    public EntityKey getEntityKey() {
        return this.entityKey;
    }
    
    @Override
    protected Object handleRead(final Object target, final String attributeName, final Object value) {
        if (this.isInitialized()) {
            throw new IllegalStateException("EnhancementAsProxyLazinessInterceptor interception on an initialized instance");
        }
        if (this.identifierAttributeNames.contains(attributeName)) {
            return this.extractIdValue(target, attributeName);
        }
        return EnhancementHelper.performWork((BytecodeLazyAttributeInterceptor)this, (session, isTempSession) -> this.read(target, attributeName, session, isTempSession), this.getEntityName(), attributeName);
    }
    
    private Object read(final Object target, final String attributeName, final SharedSessionContractImplementor session, final Boolean isTempSession) {
        final EntityPersister entityPersister = session.getFactory().getMappingMetamodel().getEntityDescriptor(this.getEntityName());
        Object[] writtenAttributeValues;
        AttributeMapping[] writtenAttributeMappings;
        if (this.writtenFieldNames != null && !this.writtenFieldNames.isEmpty()) {
            if (this.writtenFieldNames.contains(attributeName)) {
                return entityPersister.getPropertyValue(target, attributeName);
            }
            writtenAttributeValues = new Object[this.writtenFieldNames.size()];
            writtenAttributeMappings = new AttributeMapping[this.writtenFieldNames.size()];
            int index = 0;
            for (final String writtenFieldName : this.writtenFieldNames) {
                writtenAttributeMappings[index] = entityPersister.findAttributeMapping(writtenFieldName);
                writtenAttributeValues[index] = writtenAttributeMappings[index].getValue(target);
                ++index;
            }
        }
        else {
            writtenAttributeValues = null;
            writtenAttributeMappings = null;
        }
        final Object initializedValue = this.forceInitialize(target, attributeName, session, isTempSession);
        this.setInitialized();
        if (writtenAttributeValues != null) {
            for (int i = 0; i < writtenAttributeMappings.length; ++i) {
                final AttributeMapping attribute = writtenAttributeMappings[i];
                attribute.setValue(target, writtenAttributeValues[i]);
                if (this.inLineDirtyChecking) {
                    ManagedTypeHelper.asSelfDirtinessTracker(target).$$_hibernate_trackChange(attribute.getAttributeName());
                }
            }
            this.writtenFieldNames.clear();
        }
        return initializedValue;
    }
    
    private Object extractIdValue(final Object target, final String attributeName) {
        if (this.nonAggregatedCidMapper == null) {
            return this.getIdentifier();
        }
        return this.nonAggregatedCidMapper.getPropertyValue(target, this.nonAggregatedCidMapper.getPropertyIndex(attributeName), this.getLinkedSession());
    }
    
    public Object forceInitialize(final Object target, final String attributeName) {
        if (BytecodeLogging.LOGGER.isTraceEnabled()) {
            BytecodeLogging.LOGGER.tracef("EnhancementAsProxyLazinessInterceptor#forceInitialize : %s#%s -> %s )", this.entityKey.getEntityName(), this.entityKey.getIdentifier(), attributeName);
        }
        return EnhancementHelper.performWork((BytecodeLazyAttributeInterceptor)this, (session, isTemporarySession) -> this.forceInitialize(target, attributeName, session, isTemporarySession), this.getEntityName(), attributeName);
    }
    
    public Object forceInitialize(final Object target, final String attributeName, final SharedSessionContractImplementor session, final boolean isTemporarySession) {
        if (BytecodeLogging.LOGGER.isTraceEnabled()) {
            BytecodeLogging.LOGGER.tracef("EnhancementAsProxyLazinessInterceptor#forceInitialize : %s#%s -> %s )", this.entityKey.getEntityName(), this.entityKey.getIdentifier(), attributeName);
        }
        final EntityPersister persister = session.getFactory().getMappingMetamodel().getEntityDescriptor(this.getEntityName());
        if (isTemporarySession) {
            session.getPersistenceContext().addEnhancedProxy(this.entityKey, ManagedTypeHelper.asPersistentAttributeInterceptable(target));
        }
        return persister.initializeEnhancedEntityUsedAsProxy(target, attributeName, session);
    }
    
    @Override
    protected Object handleWrite(final Object target, final String attributeName, final Object oldValue, final Object newValue) {
        if (this.isInitialized()) {
            throw new IllegalStateException("EnhancementAsProxyLazinessInterceptor interception on an initialized instance");
        }
        if (!this.identifierAttributeNames.contains(attributeName)) {
            if (!this.initializeBeforeWrite) {
                if (this.collectionAttributeNames == null || !this.collectionAttributeNames.contains(attributeName)) {
                    if (this.writtenFieldNames == null) {
                        this.writtenFieldNames = new HashSet<String>();
                    }
                    this.writtenFieldNames.add(attributeName);
                    ManagedTypeHelper.asSelfDirtinessTracker(target).$$_hibernate_trackChange(attributeName);
                    return newValue;
                }
            }
            try {
                this.forceInitialize(target, attributeName);
            }
            finally {
                this.setInitialized();
            }
            if (this.inLineDirtyChecking) {
                ManagedTypeHelper.asSelfDirtinessTracker(target).$$_hibernate_trackChange(attributeName);
            }
            return newValue;
        }
        boolean changed;
        if (this.nonAggregatedCidMapper == null) {
            changed = !this.entityKey.getPersister().getIdentifierType().isEqual(oldValue, newValue);
        }
        else {
            final int subAttrIndex = this.nonAggregatedCidMapper.getPropertyIndex(attributeName);
            final Type subAttrType = this.nonAggregatedCidMapper.getSubtypes()[subAttrIndex];
            changed = !subAttrType.isEqual(oldValue, newValue);
        }
        if (changed) {
            throw new HibernateException("identifier of an instance of " + this.entityKey.getEntityName() + " was altered from " + oldValue + " to " + newValue);
        }
        return newValue;
    }
    
    @Override
    public Set<String> getInitializedLazyAttributeNames() {
        return Collections.emptySet();
    }
    
    @Override
    public void attributeInitialized(final String name) {
        if (this.status == Status.INITIALIZED) {
            throw new UnsupportedOperationException("Expected call to EnhancementAsProxyLazinessInterceptor#attributeInitialized");
        }
    }
    
    @Override
    public boolean isAttributeLoaded(final String fieldName) {
        if (this.isInitialized()) {
            throw new UnsupportedOperationException("Call to EnhancementAsProxyLazinessInterceptor#isAttributeLoaded on an interceptor which is marked as initialized");
        }
        return this.identifierAttributeNames.contains(fieldName);
    }
    
    @Override
    public boolean hasAnyUninitializedAttributes() {
        if (this.isInitialized()) {
            throw new UnsupportedOperationException("Call to EnhancementAsProxyLazinessInterceptor#hasAnyUninitializedAttributes on an interceptor which is marked as initialized");
        }
        return true;
    }
    
    @Override
    public Object getIdentifier() {
        return this.entityKey.getIdentifier();
    }
    
    public boolean isInitializing() {
        return this.status == Status.INITIALIZING;
    }
    
    public void setInitializing() {
        this.status = Status.INITIALIZING;
    }
    
    public boolean isInitialized() {
        return this.status == Status.INITIALIZED;
    }
    
    private void setInitialized() {
        this.status = Status.INITIALIZED;
    }
    
    public boolean hasWrittenFieldNames() {
        return this.writtenFieldNames != null && !this.writtenFieldNames.isEmpty();
    }
    
    private enum Status
    {
        UNINITIALIZED, 
        INITIALIZING, 
        INITIALIZED;
    }
}
