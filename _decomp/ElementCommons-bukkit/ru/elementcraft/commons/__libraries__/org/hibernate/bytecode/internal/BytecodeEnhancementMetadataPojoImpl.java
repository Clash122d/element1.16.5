// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ManagedEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SelfDirtinessTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.NotInstrumentedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.BytecodeLazyAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeEnhancementMetadata;

public final class BytecodeEnhancementMetadataPojoImpl implements BytecodeEnhancementMetadata
{
    private final String entityName;
    private final Class<?> entityClass;
    private final Set<String> identifierAttributeNames;
    private final CompositeType nonAggregatedCidMapper;
    private final boolean enhancedForLazyLoading;
    private final LazyAttributesMetadata lazyAttributesMetadata;
    
    public static BytecodeEnhancementMetadata from(final PersistentClass persistentClass, final Set<String> identifierAttributeNames, final CompositeType nonAggregatedCidMapper, final boolean collectionsInDefaultFetchGroupEnabled, final Metadata metadata) {
        final Class<?> mappedClass = persistentClass.getMappedClass();
        final boolean enhancedForLazyLoading = ManagedTypeHelper.isPersistentAttributeInterceptableType(mappedClass);
        final LazyAttributesMetadata lazyAttributesMetadata = enhancedForLazyLoading ? LazyAttributesMetadata.from(persistentClass, true, collectionsInDefaultFetchGroupEnabled, metadata) : LazyAttributesMetadata.nonEnhanced(persistentClass.getEntityName());
        return new BytecodeEnhancementMetadataPojoImpl(persistentClass.getEntityName(), mappedClass, identifierAttributeNames, nonAggregatedCidMapper, enhancedForLazyLoading, lazyAttributesMetadata);
    }
    
    BytecodeEnhancementMetadataPojoImpl(final String entityName, final Class<?> entityClass, final Set<String> identifierAttributeNames, final CompositeType nonAggregatedCidMapper, final boolean enhancedForLazyLoading, final LazyAttributesMetadata lazyAttributesMetadata) {
        this.nonAggregatedCidMapper = nonAggregatedCidMapper;
        assert identifierAttributeNames != null;
        assert !identifierAttributeNames.isEmpty();
        this.entityName = entityName;
        this.entityClass = entityClass;
        this.identifierAttributeNames = identifierAttributeNames;
        this.enhancedForLazyLoading = enhancedForLazyLoading;
        this.lazyAttributesMetadata = lazyAttributesMetadata;
    }
    
    @Override
    public String getEntityName() {
        return this.entityName;
    }
    
    @Override
    public boolean isEnhancedForLazyLoading() {
        return this.enhancedForLazyLoading;
    }
    
    @Override
    public LazyAttributesMetadata getLazyAttributesMetadata() {
        return this.lazyAttributesMetadata;
    }
    
    @Override
    public boolean hasUnFetchedAttributes(final Object entity) {
        if (!this.enhancedForLazyLoading) {
            return false;
        }
        final BytecodeLazyAttributeInterceptor interceptor = this.extractLazyInterceptor(entity);
        if (interceptor instanceof LazyAttributeLoadingInterceptor) {
            return interceptor.hasAnyUninitializedAttributes();
        }
        return interceptor instanceof EnhancementAsProxyLazinessInterceptor;
    }
    
    @Override
    public boolean isAttributeLoaded(final Object entity, final String attributeName) {
        if (!this.enhancedForLazyLoading) {
            return true;
        }
        final BytecodeLazyAttributeInterceptor interceptor = this.extractLazyInterceptor(entity);
        return !(interceptor instanceof LazyAttributeLoadingInterceptor) || interceptor.isAttributeLoaded(attributeName);
    }
    
    @Override
    public LazyAttributeLoadingInterceptor extractInterceptor(final Object entity) throws NotInstrumentedException {
        return (LazyAttributeLoadingInterceptor)this.extractLazyInterceptor(entity);
    }
    
    @Override
    public PersistentAttributeInterceptable createEnhancedProxy(final EntityKey entityKey, final boolean addEmptyEntry, final SharedSessionContractImplementor session) {
        final EntityPersister persister = entityKey.getPersister();
        final Object identifier = entityKey.getIdentifier();
        final PersistenceContext persistenceContext = session.getPersistenceContext();
        final PersistentAttributeInterceptable entity = ManagedTypeHelper.asPersistentAttributeInterceptable(persister.instantiate(identifier, session));
        ManagedTypeHelper.processIfSelfDirtinessTracker(entity, BytecodeEnhancementMetadataPojoImpl::clearDirtyAttributes);
        ManagedTypeHelper.processIfManagedEntity(entity, BytecodeEnhancementMetadataPojoImpl::useTracker);
        persistenceContext.addEnhancedProxy(entityKey, entity);
        if (addEmptyEntry) {
            final EntityHolder entityHolder = persistenceContext.getEntityHolder(entityKey);
            final EntityEntry entityEntry = persistenceContext.addEntry(entity, Status.MANAGED, null, null, identifier, null, LockMode.NONE, true, persister, true);
            entityHolder.setEntityEntry(entityEntry);
        }
        persister.getEntityMetamodel().getBytecodeEnhancementMetadata().injectEnhancedEntityAsProxyInterceptor(entity, entityKey, session);
        return entity;
    }
    
    private static void clearDirtyAttributes(final SelfDirtinessTracker entity) {
        entity.$$_hibernate_clearDirtyAttributes();
    }
    
    private static void useTracker(final ManagedEntity entity) {
        entity.$$_hibernate_setUseTracker(true);
    }
    
    @Override
    public LazyAttributeLoadingInterceptor injectInterceptor(final Object entity, final Object identifier, final SharedSessionContractImplementor session) {
        if (!this.enhancedForLazyLoading) {
            throw new NotInstrumentedException("Entity class [" + this.entityClass.getName() + "] is not enhanced for lazy loading");
        }
        if (!this.entityClass.isInstance(entity)) {
            throw new IllegalArgumentException(String.format("Passed entity instance [%s] is not of expected type [%s]", entity, this.getEntityName()));
        }
        final LazyAttributeLoadingInterceptor interceptor = new LazyAttributeLoadingInterceptor(this.getEntityName(), identifier, this.lazyAttributesMetadata.getLazyAttributeNames(), session);
        this.injectInterceptor(entity, interceptor, session);
        return interceptor;
    }
    
    @Override
    public void injectEnhancedEntityAsProxyInterceptor(final Object entity, final EntityKey entityKey, final SharedSessionContractImplementor session) {
        this.injectInterceptor(entity, new EnhancementAsProxyLazinessInterceptor(this.entityName, this.identifierAttributeNames, this.nonAggregatedCidMapper, entityKey, session), session);
    }
    
    @Override
    public void injectInterceptor(final Object entity, final PersistentAttributeInterceptor interceptor, final SharedSessionContractImplementor session) {
        if (!this.enhancedForLazyLoading) {
            throw new NotInstrumentedException("Entity class [" + this.entityClass.getName() + "] is not enhanced for lazy loading");
        }
        if (!this.entityClass.isInstance(entity)) {
            throw new IllegalArgumentException(String.format("Passed entity instance [%s] is not of expected type [%s]", entity, this.getEntityName()));
        }
        ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_setInterceptor(interceptor);
    }
    
    @Override
    public BytecodeLazyAttributeInterceptor extractLazyInterceptor(final Object entity) throws NotInstrumentedException {
        if (!this.enhancedForLazyLoading) {
            throw new NotInstrumentedException("Entity class [" + this.entityClass.getName() + "] is not enhanced for lazy loading");
        }
        if (!this.entityClass.isInstance(entity)) {
            throw new IllegalArgumentException(String.format("Passed entity instance [%s] is not of expected type [%s]", entity, this.getEntityName()));
        }
        final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_getInterceptor();
        if (interceptor == null) {
            return null;
        }
        return (BytecodeLazyAttributeInterceptor)interceptor;
    }
}
