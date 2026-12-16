// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AttributeNodeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityUniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.AbstractInitializer;

public class EntityDelayedFetchInitializer extends AbstractInitializer<EntityDelayedFetchInitializerData> implements EntityInitializer<EntityDelayedFetchInitializerData>
{
    private final InitializerParent<?> parent;
    private final NavigablePath navigablePath;
    private final boolean isPartOfKey;
    private final ToOneAttributeMapping referencedModelPart;
    private final boolean selectByUniqueKey;
    private final DomainResultAssembler<?> identifierAssembler;
    private final BasicResultAssembler<?> discriminatorAssembler;
    private final boolean keyIsEager;
    private final boolean hasLazySubInitializer;
    
    public EntityDelayedFetchInitializer(final InitializerParent<?> parent, final NavigablePath fetchedNavigable, final ToOneAttributeMapping referencedModelPart, final boolean selectByUniqueKey, final DomainResult<?> keyResult, final BasicFetch<?> discriminatorResult, final AssemblerCreationState creationState) {
        super(creationState);
        assert !(!referencedModelPart.getEntityMappingType().isConcreteProxy());
        this.parent = parent;
        this.navigablePath = fetchedNavigable;
        this.isPartOfKey = Initializer.isPartOfKey(fetchedNavigable, parent);
        this.referencedModelPart = referencedModelPart;
        this.selectByUniqueKey = selectByUniqueKey;
        this.identifierAssembler = keyResult.createResultAssembler(this, creationState);
        this.discriminatorAssembler = ((discriminatorResult == null) ? null : ((BasicResultAssembler)discriminatorResult.createResultAssembler(this, creationState)));
        final Initializer<?> initializer;
        if (this.identifierAssembler == null || (initializer = this.identifierAssembler.getInitializer()) == null) {
            this.keyIsEager = false;
            this.hasLazySubInitializer = false;
        }
        else {
            this.keyIsEager = initializer.isEager();
            this.hasLazySubInitializer = (!initializer.isEager() || initializer.hasLazySubInitializers());
        }
    }
    
    @Override
    protected InitializerData createInitializerData(final RowProcessingState rowProcessingState) {
        return new EntityDelayedFetchInitializerData(rowProcessingState);
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ModelPart getInitializedPart() {
        return this.referencedModelPart;
    }
    
    @Override
    public void resolveFromPreviousRow(final EntityDelayedFetchInitializerData data) {
        if (data.getState() == Initializer.State.UNINITIALIZED) {
            if (data.getInstance() == null) {
                data.setState(Initializer.State.MISSING);
            }
            else {
                final Initializer<?> initializer = this.identifierAssembler.getInitializer();
                if (initializer != null) {
                    initializer.resolveFromPreviousRow(data.getRowProcessingState());
                }
                data.setState(Initializer.State.INITIALIZED);
            }
        }
    }
    
    @Override
    public void resolveInstance(final EntityDelayedFetchInitializerData data) {
        if (data.getState() != Initializer.State.KEY_RESOLVED) {
            return;
        }
        data.setState(Initializer.State.INITIALIZED);
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        data.entityIdentifier = this.identifierAssembler.assemble(rowProcessingState);
        if (data.entityIdentifier == null) {
            data.setInstance(null);
            data.setState(Initializer.State.MISSING);
        }
        else {
            final SharedSessionContractImplementor session = rowProcessingState.getSession();
            final EntityPersister entityPersister = this.getEntityDescriptor();
            EntityPersister concreteDescriptor;
            if (this.discriminatorAssembler != null) {
                concreteDescriptor = EntityInitializerImpl.determineConcreteEntityDescriptor(rowProcessingState, this.discriminatorAssembler, entityPersister);
                if (concreteDescriptor == null) {
                    if (!this.referencedModelPart.isOptional()) {
                        throw new FetchNotFoundException(entityPersister.getEntityName(), data.entityIdentifier);
                    }
                    data.setInstance(null);
                    data.setState(Initializer.State.MISSING);
                    return;
                }
            }
            else {
                concreteDescriptor = entityPersister;
            }
            final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
            if (this.selectByUniqueKey) {
                final String uniqueKeyPropertyName = this.referencedModelPart.getReferencedPropertyName();
                final Type uniqueKeyPropertyType = (this.referencedModelPart.getReferencedPropertyName() == null) ? concreteDescriptor.getIdentifierType() : session.getFactory().getReferencedPropertyType(concreteDescriptor.getEntityName(), uniqueKeyPropertyName);
                final EntityUniqueKey euk = new EntityUniqueKey(concreteDescriptor.getEntityName(), uniqueKeyPropertyName, data.entityIdentifier, uniqueKeyPropertyType, session.getFactory());
                Object instance = persistenceContext.getEntity(euk);
                if (instance == null) {
                    if (this.referencedModelPart.isLazy()) {
                        instance = LazyPropertyInitializer.UNFETCHED_PROPERTY;
                    }
                    else if (this.getParent().isEntityInitializer() && this.isLazyByGraph(rowProcessingState)) {
                        final Object resolvedInstance = this.getParent().asEntityInitializer().getResolvedInstance(rowProcessingState);
                        final LazyAttributeLoadingInterceptor persistentAttributeInterceptor = (LazyAttributeLoadingInterceptor)ManagedTypeHelper.asPersistentAttributeInterceptable(resolvedInstance).$$_hibernate_getInterceptor();
                        persistentAttributeInterceptor.addLazyFieldByGraph(this.navigablePath.getLocalName());
                        instance = LazyPropertyInitializer.UNFETCHED_PROPERTY;
                    }
                    else {
                        instance = concreteDescriptor.loadByUniqueKey(uniqueKeyPropertyName, data.entityIdentifier, session);
                        if (instance != null) {
                            persistenceContext.addEntity(euk, instance);
                        }
                    }
                }
                if (instance != null) {
                    instance = persistenceContext.proxyFor(instance);
                }
                data.setInstance(instance);
            }
            else {
                final EntityKey entityKey = new EntityKey(data.entityIdentifier, concreteDescriptor);
                final EntityHolder holder = persistenceContext.getEntityHolder(entityKey);
                Object instance2;
                if (holder != null && holder.getEntity() != null) {
                    instance2 = persistenceContext.proxyFor(holder, concreteDescriptor);
                }
                else if (this.referencedModelPart.isOptional() && this.referencedModelPart.isLazy()) {
                    instance2 = LazyPropertyInitializer.UNFETCHED_PROPERTY;
                }
                else {
                    instance2 = session.internalLoad(concreteDescriptor.getEntityName(), data.entityIdentifier, false, false);
                    final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(instance2);
                    if (lazyInitializer != null) {
                        lazyInitializer.setUnwrap(this.referencedModelPart.isUnwrapProxy() && concreteDescriptor.isInstrumented());
                    }
                }
                data.setInstance(instance2);
            }
        }
    }
    
    private boolean isLazyByGraph(final RowProcessingState rowProcessingState) {
        final AppliedGraph appliedGraph = rowProcessingState.getQueryOptions().getAppliedGraph();
        if (appliedGraph != null && appliedGraph.getSemantic() == GraphSemantic.FETCH) {
            final AttributeNodeImplementor<Object> attributeNode = appliedGraph.getGraph().findAttributeNode(this.navigablePath.getLocalName());
            return attributeNode == null || attributeNode.getAttributeDescriptor() != this.getInitializedPart().asAttributeMapping();
        }
        return false;
    }
    
    @Override
    public void resolveInstance(final Object instance, final EntityDelayedFetchInitializerData data) {
        if (instance == null) {
            data.setState(Initializer.State.MISSING);
            data.setInstance(data.entityIdentifier = null);
        }
        else {
            data.setState(Initializer.State.INITIALIZED);
            data.setInstance(instance);
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            if (this.keyIsEager) {
                data.entityIdentifier = this.getEntityDescriptor().getIdentifier(instance, rowProcessingState.getSession());
                final Initializer<?> initializer = this.identifierAssembler.getInitializer();
                assert initializer != null;
                initializer.resolveInstance(data.entityIdentifier, rowProcessingState);
            }
            else if (rowProcessingState.needsResolveState()) {
                this.identifierAssembler.resolveState(rowProcessingState);
            }
        }
    }
    
    @Override
    protected void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> consumer, final InitializerData data) {
        final Initializer<?> initializer = this.identifierAssembler.getInitializer();
        if (initializer != null) {
            consumer.accept(initializer, data.getRowProcessingState());
        }
    }
    
    @Override
    public EntityPersister getEntityDescriptor() {
        return this.referencedModelPart.getEntityMappingType().getEntityPersister();
    }
    
    @Override
    public InitializerParent<?> getParent() {
        return this.parent;
    }
    
    @Override
    public boolean isPartOfKey() {
        return this.isPartOfKey;
    }
    
    @Override
    public boolean isEager() {
        return this.keyIsEager;
    }
    
    @Override
    public boolean hasLazySubInitializers() {
        return this.hasLazySubInitializer;
    }
    
    @Override
    public boolean isResultInitializer() {
        return false;
    }
    
    @Override
    public EntityPersister getConcreteDescriptor(final EntityDelayedFetchInitializerData data) {
        return this.getEntityDescriptor();
    }
    
    @Override
    public void resolveState(final EntityDelayedFetchInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        this.identifierAssembler.resolveState(rowProcessingState);
        if (this.discriminatorAssembler != null) {
            this.discriminatorAssembler.resolveState(rowProcessingState);
        }
    }
    
    @Override
    public Object getEntityIdentifier(final EntityDelayedFetchInitializerData data) {
        return data.entityIdentifier;
    }
    
    @Override
    public String toString() {
        return "EntityDelayedFetchInitializer(" + LoggingHelper.toLoggableString(this.navigablePath);
    }
    
    protected boolean isSelectByUniqueKey() {
        return this.selectByUniqueKey;
    }
    
    protected DomainResultAssembler<?> getIdentifierAssembler() {
        return this.identifierAssembler;
    }
    
    protected BasicResultAssembler<?> getDiscriminatorAssembler() {
        return this.discriminatorAssembler;
    }
    
    public static class EntityDelayedFetchInitializerData extends InitializerData
    {
        protected Object entityIdentifier;
        
        public EntityDelayedFetchInitializerData(final RowProcessingState rowProcessingState) {
            super(rowProcessingState);
        }
    }
}
