// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.AbstractInitializer;

public class DiscriminatedEntityInitializer extends AbstractInitializer<DiscriminatedEntityInitializerData> implements EntityInitializer<DiscriminatedEntityInitializerData>
{
    protected final InitializerParent<?> parent;
    private final NavigablePath navigablePath;
    private final boolean isPartOfKey;
    private final DomainResultAssembler<?> discriminatorValueAssembler;
    private final DomainResultAssembler<?> keyValueAssembler;
    private final DiscriminatedAssociationModelPart fetchedPart;
    private final boolean eager;
    private final boolean resultInitializer;
    private final boolean keyIsEager;
    private final boolean hasLazySubInitializer;
    
    public DiscriminatedEntityInitializer(final InitializerParent<?> parent, final DiscriminatedAssociationModelPart fetchedPart, final NavigablePath fetchedNavigable, final Fetch discriminatorFetch, final Fetch keyFetch, final boolean eager, final boolean resultInitializer, final AssemblerCreationState creationState) {
        super(creationState);
        this.parent = parent;
        this.fetchedPart = fetchedPart;
        this.navigablePath = fetchedNavigable;
        this.isPartOfKey = Initializer.isPartOfKey(fetchedNavigable, parent);
        this.discriminatorValueAssembler = discriminatorFetch.createAssembler(this, creationState);
        this.keyValueAssembler = keyFetch.createAssembler(this, creationState);
        this.eager = eager;
        this.resultInitializer = resultInitializer;
        final Initializer<?> initializer = this.keyValueAssembler.getInitializer();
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
        return new DiscriminatedEntityInitializerData(rowProcessingState);
    }
    
    @Override
    public InitializerParent<?> getParent() {
        return this.parent;
    }
    
    @Override
    public ModelPart getInitializedPart() {
        return this.fetchedPart;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public void resolveKey(final DiscriminatedEntityInitializerData data) {
        if (data.getState() != Initializer.State.UNINITIALIZED) {
            return;
        }
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final Object discriminatorValue = this.discriminatorValueAssembler.assemble(rowProcessingState);
        if (discriminatorValue == null) {
            data.setState(Initializer.State.MISSING);
            data.concreteDescriptor = null;
            data.setInstance(data.entityIdentifier = null);
            assert this.keyValueAssembler.assemble(rowProcessingState) == null;
        }
        else {
            data.setState(Initializer.State.KEY_RESOLVED);
            data.concreteDescriptor = this.fetchedPart.resolveDiscriminatorValue(discriminatorValue).getEntityPersister();
            data.entityIdentifier = this.keyValueAssembler.assemble(rowProcessingState);
        }
    }
    
    @Override
    public void resolveState(final DiscriminatedEntityInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        this.discriminatorValueAssembler.resolveState(rowProcessingState);
        this.keyValueAssembler.resolveState(rowProcessingState);
    }
    
    @Override
    public void resolveFromPreviousRow(final DiscriminatedEntityInitializerData data) {
        if (data.getState() == Initializer.State.UNINITIALIZED) {
            if (data.getInstance() == null) {
                data.setState(Initializer.State.MISSING);
            }
            else {
                final Initializer<?> initializer = this.keyValueAssembler.getInitializer();
                if (initializer != null) {
                    initializer.resolveFromPreviousRow(data.getRowProcessingState());
                }
                data.setState(Initializer.State.INITIALIZED);
            }
        }
    }
    
    @Override
    public void resolveInstance(final DiscriminatedEntityInitializerData data) {
        if (data.getState() != Initializer.State.KEY_RESOLVED) {
            return;
        }
        data.setState(Initializer.State.INITIALIZED);
        final SharedSessionContractImplementor session = data.getRowProcessingState().getSession();
        final EntityKey entityKey = new EntityKey(data.entityIdentifier, data.concreteDescriptor);
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityHolder holder = persistenceContext.getEntityHolder(entityKey);
        if (holder != null) {
            final Object instance = holder.getEntity();
            data.setInstance(instance);
            if (holder.getEntityInitializer() == null) {
                if (instance != null && Hibernate.isInitialized(instance)) {
                    return;
                }
            }
            else {
                if (holder.getEntityInitializer() != this) {
                    return;
                }
                if (instance == null) {
                    assert holder.getProxy() == null : "How to handle this case?";
                    return;
                }
            }
        }
        data.setInstance(session.internalLoad(data.concreteDescriptor.getEntityName(), data.entityIdentifier, this.eager, false));
    }
    
    @Override
    public void resolveInstance(final Object instance, final DiscriminatedEntityInitializerData data) {
        if (instance == null) {
            data.setState(Initializer.State.MISSING);
            data.entityIdentifier = null;
            data.concreteDescriptor = null;
            data.setInstance(null);
        }
        else {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(instance);
            if (lazyInitializer == null) {
                data.setState(Initializer.State.INITIALIZED);
                if (this.keyIsEager) {
                    final SharedSessionContractImplementor session = rowProcessingState.getSession();
                    data.concreteDescriptor = session.getEntityPersister(null, instance);
                    data.entityIdentifier = data.concreteDescriptor.getIdentifier(instance, session);
                }
            }
            else if (lazyInitializer.isUninitialized()) {
                data.setState(this.eager ? Initializer.State.RESOLVED : Initializer.State.INITIALIZED);
                if (this.keyIsEager) {
                    final Object discriminatorValue = this.discriminatorValueAssembler.assemble(rowProcessingState);
                    data.concreteDescriptor = this.fetchedPart.resolveDiscriminatorValue(discriminatorValue).getEntityPersister();
                    data.entityIdentifier = lazyInitializer.getIdentifier();
                }
            }
            else {
                data.setState(Initializer.State.INITIALIZED);
                if (this.keyIsEager) {
                    data.concreteDescriptor = rowProcessingState.getSession().getEntityPersister(null, lazyInitializer.getImplementation());
                    data.entityIdentifier = lazyInitializer.getIdentifier();
                }
            }
            data.setInstance(instance);
            if (this.keyIsEager) {
                final Initializer<?> initializer = this.keyValueAssembler.getInitializer();
                assert initializer != null;
                initializer.resolveInstance(data.entityIdentifier, rowProcessingState);
            }
            else if (rowProcessingState.needsResolveState()) {
                this.discriminatorValueAssembler.resolveState(rowProcessingState);
                this.keyValueAssembler.resolveState(rowProcessingState);
            }
        }
    }
    
    @Override
    public void initializeInstance(final DiscriminatedEntityInitializerData data) {
        if (data.getState() != Initializer.State.RESOLVED) {
            return;
        }
        data.setState(Initializer.State.INITIALIZED);
        data.setInstance(data.getRowProcessingState().getSession().internalLoad(data.concreteDescriptor.getEntityName(), data.entityIdentifier, this.eager, false));
    }
    
    @Override
    public void initializeInstanceFromParent(final Object parentInstance, final DiscriminatedEntityInitializerData data) {
        final AttributeMapping attributeMapping = this.getInitializedPart().asAttributeMapping();
        final Object instance = (attributeMapping != null) ? attributeMapping.getValue(parentInstance) : parentInstance;
        if (instance == null) {
            data.setState(Initializer.State.MISSING);
            data.setInstance(null);
            data.entityIdentifier = null;
            data.concreteDescriptor = null;
        }
        else {
            data.setState(Initializer.State.INITIALIZED);
            data.setInstance(instance);
            data.entityIdentifier = null;
            data.concreteDescriptor = null;
            if (this.eager) {
                Hibernate.initialize(instance);
            }
        }
    }
    
    @Override
    protected void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> consumer, final InitializerData data) {
        final Initializer<?> initializer = this.keyValueAssembler.getInitializer();
        if (initializer != null) {
            consumer.accept(initializer, data.getRowProcessingState());
        }
    }
    
    @Override
    public EntityPersister getEntityDescriptor() {
        throw new UnsupportedOperationException("Discriminated association has no static entity type");
    }
    
    @Override
    public EntityPersister getConcreteDescriptor(final DiscriminatedEntityInitializerData data) {
        return data.concreteDescriptor;
    }
    
    @Override
    public Object getEntityIdentifier(final DiscriminatedEntityInitializerData data) {
        return data.entityIdentifier;
    }
    
    @Override
    public boolean isPartOfKey() {
        return this.isPartOfKey;
    }
    
    @Override
    public boolean isEager() {
        return this.eager || this.keyIsEager;
    }
    
    @Override
    public boolean hasLazySubInitializers() {
        return this.hasLazySubInitializer;
    }
    
    @Override
    public boolean isResultInitializer() {
        return this.resultInitializer;
    }
    
    @Override
    public String toString() {
        return "DiscriminatedEntityInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
    
    public static class DiscriminatedEntityInitializerData extends InitializerData
    {
        protected EntityPersister concreteDescriptor;
        protected Object entityIdentifier;
        
        public DiscriminatedEntityInitializerData(final RowProcessingState rowProcessingState) {
            super(rowProcessingState);
        }
    }
}
