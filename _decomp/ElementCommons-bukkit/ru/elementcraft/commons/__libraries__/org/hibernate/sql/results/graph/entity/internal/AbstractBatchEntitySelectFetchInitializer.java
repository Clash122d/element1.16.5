// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityFilterException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;

public abstract class AbstractBatchEntitySelectFetchInitializer<Data extends AbstractBatchEntitySelectFetchInitializerData> extends EntitySelectFetchInitializer<Data> implements EntityInitializer<Data>
{
    protected final EntityInitializer<InitializerData> owningEntityInitializer;
    
    public AbstractBatchEntitySelectFetchInitializer(final InitializerParent<?> parent, final ToOneAttributeMapping toOneMapping, final NavigablePath fetchedNavigable, final EntityPersister concreteDescriptor, final DomainResult<?> keyResult, final boolean affectedByFilter, final AssemblerCreationState creationState) {
        super(parent, toOneMapping, fetchedNavigable, concreteDescriptor, keyResult, affectedByFilter, creationState);
        this.owningEntityInitializer = (EntityInitializer<InitializerData>)Initializer.findOwningEntityInitializer(parent);
        assert this.owningEntityInitializer != null : "This initializer requires an owning parent entity initializer";
    }
    
    protected abstract void registerResolutionListener(final Data p0);
    
    @Override
    public void resolveKey(final Data data) {
        if (data.getState() != Initializer.State.UNINITIALIZED) {
            return;
        }
        data.entityKey = null;
        data.setInstance(null);
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final Initializer<InitializerData> initializer = (Initializer<InitializerData>)this.keyAssembler.getInitializer();
        if (initializer != null) {
            final InitializerData subData = initializer.getData(rowProcessingState);
            initializer.resolveKey(subData);
            data.entityIdentifier = null;
            data.setState((subData.getState() == Initializer.State.MISSING) ? Initializer.State.MISSING : Initializer.State.KEY_RESOLVED);
        }
        else {
            data.entityIdentifier = this.keyAssembler.assemble(rowProcessingState);
            data.setState((data.entityIdentifier == null) ? Initializer.State.MISSING : Initializer.State.KEY_RESOLVED);
        }
    }
    
    @Override
    public void resolveInstance(final Data data) {
        if (data.getState() != Initializer.State.KEY_RESOLVED) {
            return;
        }
        data.setState(Initializer.State.RESOLVED);
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        if (data.entityIdentifier == null) {
            data.entityIdentifier = this.keyAssembler.assemble(rowProcessingState);
            if (data.entityIdentifier == null) {
                data.entityKey = null;
                data.setInstance(null);
                data.setState(Initializer.State.MISSING);
                return;
            }
        }
        this.resolveInstanceFromIdentifier(data);
    }
    
    protected void resolveInstanceFromIdentifier(final Data data) {
        if (data.batchDisabled) {
            this.initialize(data);
        }
        else {
            data.entityKey = new EntityKey(data.entityIdentifier, this.concreteDescriptor);
            data.setInstance(this.getExistingInitializedInstance(data));
            if (data.getInstance() == null) {
                this.registerToBatchFetchQueue(data);
            }
        }
    }
    
    @Override
    public void resolveInstance(final Object instance, final Data data) {
        if (instance == null) {
            data.setState(Initializer.State.MISSING);
            data.entityKey = null;
            data.setInstance(null);
            return;
        }
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(instance);
        data.entityKey = null;
        data.entityIdentifier = null;
        if (lazyInitializer == null) {
            data.setInstance(instance);
            final PersistentAttributeInterceptor interceptor;
            if (this.concreteDescriptor.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading() && ManagedTypeHelper.isPersistentAttributeInterceptable(instance) && (interceptor = EntityInitializerImpl.getAttributeInterceptor(instance)) instanceof EnhancementAsProxyLazinessInterceptor) {
                final EnhancementAsProxyLazinessInterceptor enhancementInterceptor = (EnhancementAsProxyLazinessInterceptor)interceptor;
                if (enhancementInterceptor.isInitialized()) {
                    data.setState(Initializer.State.INITIALIZED);
                }
                else {
                    data.setState(Initializer.State.RESOLVED);
                    data.entityIdentifier = enhancementInterceptor.getIdentifier();
                }
            }
            else {
                data.setState(Initializer.State.RESOLVED);
                data.entityIdentifier = this.concreteDescriptor.getIdentifier(instance, rowProcessingState.getSession());
            }
            if (this.keyIsEager && data.entityIdentifier == null) {
                data.entityIdentifier = this.concreteDescriptor.getIdentifier(instance, rowProcessingState.getSession());
            }
        }
        else if (lazyInitializer.isUninitialized()) {
            data.setState(Initializer.State.RESOLVED);
            data.entityIdentifier = lazyInitializer.getIdentifier();
        }
        else {
            data.setState(Initializer.State.INITIALIZED);
            if (this.keyIsEager) {
                data.entityIdentifier = lazyInitializer.getIdentifier();
            }
            data.setInstance(lazyInitializer.getImplementation());
        }
        if (data.getState() == Initializer.State.RESOLVED) {
            this.resolveInstanceFromIdentifier(data);
        }
        if (this.keyIsEager) {
            final Initializer<?> initializer = this.keyAssembler.getInitializer();
            assert initializer != null;
            initializer.resolveInstance(data.entityIdentifier, rowProcessingState);
        }
        else if (rowProcessingState.needsResolveState()) {
            this.keyAssembler.resolveState(rowProcessingState);
        }
    }
    
    @Override
    public void initializeInstance(final Data data) {
        if (data.getState() != Initializer.State.RESOLVED) {
            return;
        }
        data.setState(Initializer.State.INITIALIZED);
        if (data.batchDisabled) {
            Hibernate.initialize(data.getInstance());
        }
    }
    
    protected Object getExistingInitializedInstance(final Data data) {
        final SharedSessionContractImplementor session = data.getRowProcessingState().getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityHolder holder = persistenceContext.getEntityHolder(data.entityKey);
        if (holder != null && holder.getEntity() != null && holder.isEventuallyInitialized()) {
            return holder.getEntity();
        }
        this.registerResolutionListener(data);
        return null;
    }
    
    protected void registerToBatchFetchQueue(final Data data) {
        assert data.entityKey != null;
        data.getRowProcessingState().getSession().getPersistenceContextInternal().getBatchFetchQueue().addBatchLoadableEntityKey(data.entityKey);
    }
    
    @Override
    public void initializeInstanceFromParent(final Object parentInstance, final Data data) {
        final AttributeMapping attributeMapping = this.getInitializedPart().asAttributeMapping();
        final Object instance = (attributeMapping != null) ? attributeMapping.getValue(parentInstance) : parentInstance;
        data.entityKey = null;
        data.setInstance(null);
        if (instance == null) {
            data.setState(Initializer.State.MISSING);
        }
        else {
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(instance);
            if (lazyInitializer != null && lazyInitializer.isUninitialized()) {
                data.entityKey = new EntityKey(lazyInitializer.getIdentifier(), this.concreteDescriptor);
                this.registerToBatchFetchQueue(data);
            }
            data.setState(Initializer.State.INITIALIZED);
        }
    }
    
    protected static Object loadInstance(final EntityKey entityKey, final ToOneAttributeMapping toOneMapping, final boolean affectedByFilter, final SharedSessionContractImplementor session) {
        final Object instance = session.internalLoad(entityKey.getEntityName(), entityKey.getIdentifier(), true, toOneMapping.isInternalLoadNullable());
        if (instance == null && toOneMapping.getNotFoundAction() != NotFoundAction.IGNORE) {
            if (affectedByFilter) {
                throw new EntityFilterException(entityKey.getEntityName(), entityKey.getIdentifier(), toOneMapping.getNavigableRole().getFullPath());
            }
            if (toOneMapping.getNotFoundAction() == NotFoundAction.EXCEPTION) {
                throw new FetchNotFoundException(entityKey.getEntityName(), entityKey.getIdentifier());
            }
        }
        return instance;
    }
    
    protected AttributeMapping[] getParentEntityAttributes(final String attributeName) {
        final EntityPersister entityDescriptor = this.owningEntityInitializer.getEntityDescriptor();
        final AttributeMapping[] parentEntityAttributes = new AttributeMapping[entityDescriptor.getRootEntityDescriptor().getSubclassEntityNames().size()];
        parentEntityAttributes[entityDescriptor.getSubclassId()] = getParentEntityAttribute(entityDescriptor, this.toOneMapping, attributeName);
        for (final EntityMappingType subMappingType : entityDescriptor.getSubMappingTypes()) {
            parentEntityAttributes[subMappingType.getSubclassId()] = getParentEntityAttribute(subMappingType, this.toOneMapping, attributeName);
        }
        return parentEntityAttributes;
    }
    
    protected static AttributeMapping getParentEntityAttribute(final EntityMappingType subMappingType, final ToOneAttributeMapping referencedModelPart, final String attributeName) {
        final AttributeMapping parentAttribute = subMappingType.findAttributeMapping(attributeName);
        if (parentAttribute != null && parentAttribute.getDeclaringType() == referencedModelPart.getDeclaringType().findContainingEntityMapping()) {
            return parentAttribute;
        }
        return null;
    }
    
    public abstract static class AbstractBatchEntitySelectFetchInitializerData extends EntitySelectFetchInitializerData
    {
        final boolean batchDisabled;
        protected EntityKey entityKey;
        
        public AbstractBatchEntitySelectFetchInitializerData(final AbstractBatchEntitySelectFetchInitializer<?> initializer, final RowProcessingState rowProcessingState) {
            super(initializer, rowProcessingState);
            this.batchDisabled = (rowProcessingState.isScrollResult() || !rowProcessingState.getLoadQueryInfluencers().effectivelyBatchLoadable(initializer.toOneMapping.getEntityMappingType().getEntityPersister()));
        }
    }
}
