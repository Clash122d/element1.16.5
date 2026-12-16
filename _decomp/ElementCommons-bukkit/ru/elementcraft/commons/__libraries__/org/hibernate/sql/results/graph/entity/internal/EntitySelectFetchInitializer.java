// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityFilterException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.AbstractInitializer;

public class EntitySelectFetchInitializer<Data extends EntitySelectFetchInitializerData> extends AbstractInitializer<Data> implements EntityInitializer<Data>
{
    protected final InitializerParent<?> parent;
    private final NavigablePath navigablePath;
    private final boolean isPartOfKey;
    private final boolean isEnhancedForLazyLoading;
    protected final EntityPersister concreteDescriptor;
    protected final DomainResultAssembler<?> keyAssembler;
    protected final ToOneAttributeMapping toOneMapping;
    protected final boolean affectedByFilter;
    protected final boolean keyIsEager;
    protected final boolean hasLazySubInitializer;
    
    public EntitySelectFetchInitializer(final InitializerParent<?> parent, final ToOneAttributeMapping toOneMapping, final NavigablePath fetchedNavigable, final EntityPersister concreteDescriptor, final DomainResult<?> keyResult, final boolean affectedByFilter, final AssemblerCreationState creationState) {
        super(creationState);
        this.parent = parent;
        this.toOneMapping = toOneMapping;
        this.navigablePath = fetchedNavigable;
        this.isPartOfKey = Initializer.isPartOfKey(fetchedNavigable, parent);
        this.concreteDescriptor = concreteDescriptor;
        this.keyAssembler = keyResult.createResultAssembler(this, creationState);
        this.isEnhancedForLazyLoading = concreteDescriptor.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading();
        this.affectedByFilter = affectedByFilter;
        final Initializer<?> initializer = this.keyAssembler.getInitializer();
        if (initializer == null) {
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
        return new EntitySelectFetchInitializerData(this, rowProcessingState);
    }
    
    @Override
    public ModelPart getInitializedPart() {
        return this.toOneMapping;
    }
    
    @Override
    public InitializerParent<?> getParent() {
        return this.parent;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public void resolveFromPreviousRow(final Data data) {
        if (data.getState() == Initializer.State.UNINITIALIZED) {
            if (data.getInstance() == null) {
                data.setState(Initializer.State.MISSING);
            }
            else {
                final Initializer<?> initializer = this.keyAssembler.getInitializer();
                if (initializer != null) {
                    initializer.resolveFromPreviousRow(data.getRowProcessingState());
                }
                data.setState(Initializer.State.INITIALIZED);
            }
        }
    }
    
    @Override
    public void resolveInstance(final Data data) {
        if (data.getState() != Initializer.State.KEY_RESOLVED) {
            return;
        }
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        data.entityIdentifier = this.keyAssembler.assemble(rowProcessingState);
        if (data.entityIdentifier == null) {
            data.setState(Initializer.State.MISSING);
            data.setInstance(null);
            return;
        }
        data.setState(Initializer.State.INITIALIZED);
        this.initialize(data);
    }
    
    @Override
    public void resolveInstance(final Object instance, final Data data) {
        if (instance == null) {
            data.setState(Initializer.State.MISSING);
            data.setInstance(data.entityIdentifier = null);
        }
        else {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(data.getInstance());
            if (lazyInitializer == null) {
                data.setState(Initializer.State.INITIALIZED);
                if (this.keyIsEager) {
                    data.entityIdentifier = this.concreteDescriptor.getIdentifier(instance, rowProcessingState.getSession());
                }
            }
            else if (lazyInitializer.isUninitialized()) {
                data.setState(Initializer.State.RESOLVED);
                if (this.keyIsEager) {
                    data.entityIdentifier = lazyInitializer.getIdentifier();
                }
            }
            else {
                data.setState(Initializer.State.INITIALIZED);
                if (this.keyIsEager) {
                    data.entityIdentifier = lazyInitializer.getIdentifier();
                }
            }
            data.setInstance(instance);
            if (this.keyIsEager) {
                final Initializer<?> initializer = this.keyAssembler.getInitializer();
                assert initializer != null;
                initializer.resolveInstance(data.entityIdentifier, rowProcessingState);
            }
            else if (rowProcessingState.needsResolveState()) {
                this.keyAssembler.resolveState(rowProcessingState);
            }
        }
    }
    
    @Override
    public void initializeInstance(final Data data) {
        if (data.getState() != Initializer.State.RESOLVED) {
            return;
        }
        data.setState(Initializer.State.INITIALIZED);
        Hibernate.initialize(data.getInstance());
    }
    
    protected void initialize(final EntitySelectFetchInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final SharedSessionContractImplementor session = rowProcessingState.getSession();
        final EntityKey entityKey = new EntityKey(data.entityIdentifier, this.concreteDescriptor);
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityHolder holder = persistenceContext.getEntityHolder(entityKey);
        if (holder != null) {
            data.setInstance(persistenceContext.proxyFor(holder, this.concreteDescriptor));
            if (holder.getEntityInitializer() == null) {
                if (data.getInstance() != null && Hibernate.isInitialized(data.getInstance())) {
                    data.setState(Initializer.State.INITIALIZED);
                    return;
                }
            }
            else {
                if (holder.getEntityInitializer() != this) {
                    data.setState(Initializer.State.INITIALIZED);
                    return;
                }
                if (data.getInstance() == null) {
                    assert holder.getProxy() == null : "How to handle this case?";
                    data.setState(Initializer.State.INITIALIZED);
                    return;
                }
            }
        }
        data.setState(Initializer.State.INITIALIZED);
        final String entityName = this.concreteDescriptor.getEntityName();
        final Object instance = session.internalLoad(entityName, data.entityIdentifier, true, this.toOneMapping.isInternalLoadNullable());
        data.setInstance(instance);
        if (instance == null) {
            if (this.toOneMapping.getNotFoundAction() != NotFoundAction.IGNORE) {
                if (this.affectedByFilter) {
                    throw new EntityFilterException(entityName, data.entityIdentifier, this.toOneMapping.getNavigableRole().getFullPath());
                }
                if (this.toOneMapping.getNotFoundAction() == NotFoundAction.EXCEPTION) {
                    throw new FetchNotFoundException(entityName, data.entityIdentifier);
                }
            }
            persistenceContext.claimEntityHolderIfPossible(new EntityKey(data.entityIdentifier, this.concreteDescriptor), instance, rowProcessingState.getJdbcValuesSourceProcessingState(), this);
        }
        final boolean unwrapProxy = this.toOneMapping.isUnwrapProxy() && this.isEnhancedForLazyLoading;
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(data.getInstance());
        if (lazyInitializer != null) {
            lazyInitializer.setUnwrap(unwrapProxy);
        }
    }
    
    @Override
    public void initializeInstanceFromParent(final Object parentInstance, final Data data) {
        final AttributeMapping attributeMapping = this.getInitializedPart().asAttributeMapping();
        final Object instance = (attributeMapping != null) ? attributeMapping.getValue(parentInstance) : parentInstance;
        if (instance == null) {
            data.setState(Initializer.State.MISSING);
            data.setInstance(data.entityIdentifier = null);
        }
        else {
            data.setState(Initializer.State.INITIALIZED);
            data.entityIdentifier = null;
            data.setInstance(instance);
            Hibernate.initialize(instance);
        }
    }
    
    @Override
    protected void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> consumer, final InitializerData data) {
        final Initializer<?> initializer = this.keyAssembler.getInitializer();
        if (initializer != null) {
            consumer.accept(initializer, data.getRowProcessingState());
        }
    }
    
    @Override
    public EntityPersister getEntityDescriptor() {
        return this.concreteDescriptor;
    }
    
    @Override
    public EntityPersister getConcreteDescriptor(final Data data) {
        return this.concreteDescriptor;
    }
    
    @Override
    public Object getEntityIdentifier(final Data data) {
        return data.entityIdentifier;
    }
    
    @Override
    public boolean isPartOfKey() {
        return this.isPartOfKey;
    }
    
    @Override
    public boolean isEager() {
        return true;
    }
    
    @Override
    public void resolveState(final EntitySelectFetchInitializerData data) {
        this.keyAssembler.resolveState(data.getRowProcessingState());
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
    public String toString() {
        return "EntitySelectFetchInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
    
    public DomainResultAssembler<?> getKeyAssembler() {
        return this.keyAssembler;
    }
    
    public static class EntitySelectFetchInitializerData extends InitializerData
    {
        protected Object entityIdentifier;
        
        public EntitySelectFetchInitializerData(final EntitySelectFetchInitializer<?> initializer, final RowProcessingState rowProcessingState) {
            super(rowProcessingState);
        }
        
        public EntitySelectFetchInitializerData(final EntitySelectFetchInitializerData original) {
            super(original);
            this.entityIdentifier = original.entityIdentifier;
        }
    }
}
