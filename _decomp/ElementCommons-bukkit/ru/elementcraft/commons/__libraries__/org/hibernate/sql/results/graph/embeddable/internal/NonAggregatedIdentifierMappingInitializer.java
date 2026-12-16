// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.BatchEntityInsideEmbeddableSelectFetchInitializer;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.NullValueAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.AbstractInitializer;

public class NonAggregatedIdentifierMappingInitializer extends AbstractInitializer<NonAggregatedIdentifierMappingInitializerData> implements EmbeddableInitializer<NonAggregatedIdentifierMappingInitializerData>
{
    private final NavigablePath navigablePath;
    private final NonAggregatedIdentifierMapping embedded;
    private final EmbeddableMappingType virtualIdEmbeddable;
    private final EmbeddableMappingType representationEmbeddable;
    private final EmbeddableInstantiator embeddableInstantiator;
    private final InitializerParent<?> parent;
    private final SessionFactoryImplementor sessionFactory;
    private final boolean isResultInitializer;
    private final DomainResultAssembler<?>[] assemblers;
    private final Initializer<InitializerData>[] initializers;
    private final Initializer<InitializerData>[] subInitializersForResolveFromInitialized;
    private final Initializer<InitializerData>[] collectionContainingSubInitializers;
    private final boolean lazyCapable;
    private final boolean hasLazySubInitializer;
    private final boolean hasIdClass;
    
    public NonAggregatedIdentifierMappingInitializer(final EmbeddableResultGraphNode resultDescriptor, final InitializerParent<?> parent, final AssemblerCreationState creationState, final boolean isResultInitializer) {
        this(resultDescriptor, parent, creationState, isResultInitializer, Function.identity());
    }
    
    protected NonAggregatedIdentifierMappingInitializer(final EmbeddableResultGraphNode resultDescriptor, final InitializerParent<?> parent, final AssemblerCreationState creationState, final boolean isResultInitializer, final Function<Fetch, Fetch> fetchConverter) {
        super(creationState);
        this.navigablePath = resultDescriptor.getNavigablePath();
        this.embedded = (NonAggregatedIdentifierMapping)resultDescriptor.getReferencedMappingContainer();
        this.parent = parent;
        this.isResultInitializer = isResultInitializer;
        this.virtualIdEmbeddable = this.embedded.getEmbeddableTypeDescriptor();
        this.representationEmbeddable = this.embedded.getMappedIdEmbeddableTypeDescriptor();
        this.embeddableInstantiator = this.representationEmbeddable.getRepresentationStrategy().getInstantiator();
        this.hasIdClass = (this.embedded.hasContainingClass() && this.virtualIdEmbeddable != this.representationEmbeddable);
        this.sessionFactory = creationState.getSqlAstCreationContext().getSessionFactory();
        final int size = this.virtualIdEmbeddable.getNumberOfFetchables();
        final DomainResultAssembler<?>[] assemblers = new DomainResultAssembler[size];
        this.assemblers = assemblers;
        final Initializer<?>[] initializers = new Initializer[assemblers.length];
        final Initializer<?>[] eagerSubInitializers = new Initializer[assemblers.length];
        final Initializer<?>[] collectionContainingSubInitializers = new Initializer[assemblers.length];
        boolean empty = true;
        boolean emptyEager = true;
        boolean emptyCollectionInitializers = true;
        boolean lazyCapable = false;
        boolean hasLazySubInitializers = false;
        for (int i = 0; i < size; ++i) {
            final Fetchable stateArrayContributor = this.virtualIdEmbeddable.getFetchable(i);
            final Fetch fetch = fetchConverter.apply(resultDescriptor.findFetch(stateArrayContributor));
            final DomainResultAssembler<?> stateAssembler = (fetch == null) ? new NullValueAssembler<Object>(stateArrayContributor.getJavaType()) : fetch.createAssembler(this, creationState);
            assemblers[i] = stateAssembler;
            final Initializer<?> initializer = stateAssembler.getInitializer();
            if (initializer != null) {
                if (initializer.isEager()) {
                    eagerSubInitializers[i] = initializer;
                    hasLazySubInitializers = (hasLazySubInitializers || initializer.hasLazySubInitializers());
                    emptyEager = false;
                    assert fetch != null;
                    final FetchParent fetchParent;
                    if (((fetchParent = fetch.asFetchParent()) != null && fetchParent.containsCollectionFetches()) || initializer.isCollectionInitializer()) {
                        collectionContainingSubInitializers[i] = initializer;
                        emptyCollectionInitializers = false;
                    }
                }
                else {
                    hasLazySubInitializers = true;
                }
                lazyCapable = (lazyCapable || initializer.isLazyCapable());
                initializers[i] = initializer;
                empty = false;
            }
        }
        this.initializers = (Initializer<InitializerData>[])(empty ? Initializer.EMPTY_ARRAY : initializers);
        this.subInitializersForResolveFromInitialized = (Initializer<InitializerData>[])(emptyEager ? Initializer.EMPTY_ARRAY : initializers);
        this.collectionContainingSubInitializers = (Initializer<InitializerData>[])(emptyCollectionInitializers ? Initializer.EMPTY_ARRAY : collectionContainingSubInitializers);
        this.lazyCapable = lazyCapable;
        this.hasLazySubInitializer = hasLazySubInitializers;
    }
    
    @Override
    public EmbeddableValuedModelPart getInitializedPart() {
        return this.embedded;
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
    public boolean isResultInitializer() {
        return this.isResultInitializer;
    }
    
    @Override
    protected InitializerData createInitializerData(final RowProcessingState rowProcessingState) {
        return new NonAggregatedIdentifierMappingInitializerData(this, rowProcessingState);
    }
    
    @Override
    public void resolveKey(final NonAggregatedIdentifierMappingInitializerData data) {
        if (data.getState() != Initializer.State.UNINITIALIZED) {
            return;
        }
        data.setInstance(null);
        data.setState(Initializer.State.KEY_RESOLVED);
        if (this.initializers.length == 0) {
            this.resolveInstance(data);
        }
        else {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            for (final Initializer<InitializerData> initializer : this.initializers) {
                if (initializer != null) {
                    final InitializerData subData = initializer.getData(rowProcessingState);
                    initializer.resolveKey(subData);
                    if (subData.getState() == Initializer.State.MISSING) {
                        data.setState(Initializer.State.MISSING);
                        return;
                    }
                }
            }
        }
    }
    
    @Override
    public void resetResolvedEntityRegistrations(final RowProcessingState rowProcessingState) {
        final NonAggregatedIdentifierMappingInitializerData data = this.getData(rowProcessingState);
        for (final Initializer<InitializerData> initializer : this.initializers) {
            if (initializer != null) {
                final EntityInitializer<?> entityInitializer = initializer.asEntityInitializer();
                if (entityInitializer != null) {
                    entityInitializer.resetResolvedEntityRegistrations(rowProcessingState);
                }
                else {
                    final EmbeddableInitializer<?> embeddableInitializer;
                    if ((embeddableInitializer = initializer.asEmbeddableInitializer()) != null) {
                        embeddableInitializer.resetResolvedEntityRegistrations(rowProcessingState);
                    }
                }
            }
        }
    }
    
    @Override
    public void resolveFromPreviousRow(final NonAggregatedIdentifierMappingInitializerData data) {
        if (data.getState() == Initializer.State.UNINITIALIZED) {
            if (data.getInstance() == null) {
                data.setState(Initializer.State.MISSING);
            }
            else {
                final RowProcessingState rowProcessingState = data.getRowProcessingState();
                for (final Initializer<InitializerData> initializer : this.collectionContainingSubInitializers) {
                    if (initializer != null) {
                        initializer.resolveFromPreviousRow(rowProcessingState);
                    }
                }
                data.setState(Initializer.State.INITIALIZED);
            }
        }
    }
    
    @Override
    public void resolveInstance(final NonAggregatedIdentifierMappingInitializerData data) {
        if (data.getState() != Initializer.State.KEY_RESOLVED) {
            return;
        }
        if (data.isFindByIdLookup) {
            data.setInstance(data.getRowProcessingState().getEntityId());
            data.setState(Initializer.State.INITIALIZED);
            return;
        }
        data.setState(Initializer.State.RESOLVED);
        this.extractRowState(data);
        if (data.getState() == Initializer.State.MISSING) {
            data.setInstance(null);
        }
        else {
            data.setInstance(this.embeddableInstantiator.instantiate(data, this.sessionFactory));
        }
        if (this.parent == null) {
            data.setState(Initializer.State.INITIALIZED);
        }
    }
    
    @Override
    public void resolveInstance(final Object instance, final NonAggregatedIdentifierMappingInitializerData data) {
        if (instance == null) {
            data.setState(Initializer.State.MISSING);
            data.setInstance(null);
        }
        else {
            data.setState(Initializer.State.INITIALIZED);
            data.setInstance(instance);
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            this.resolveInstanceSubInitializers(instance, rowProcessingState);
            if (rowProcessingState.needsResolveState()) {
                for (final DomainResultAssembler<?> assembler : this.assemblers) {
                    assembler.resolveState(rowProcessingState);
                }
            }
        }
    }
    
    private void resolveInstanceSubInitializers(final Object instance, final RowProcessingState rowProcessingState) {
        for (int i = 0; i < this.subInitializersForResolveFromInitialized.length; ++i) {
            final Initializer<InitializerData> initializer = this.subInitializersForResolveFromInitialized[i];
            if (initializer != null) {
                final Object subInstance = this.virtualIdEmbeddable.getValue(instance, i);
                if (subInstance == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                    initializer.resolveKey(rowProcessingState);
                }
                else {
                    initializer.resolveInstance(subInstance, rowProcessingState);
                }
            }
        }
    }
    
    @Override
    public void initializeInstance(final NonAggregatedIdentifierMappingInitializerData data) {
        if (data.getState() != Initializer.State.RESOLVED) {
            return;
        }
        data.setState(Initializer.State.INITIALIZED);
        if (this.parent != null) {
            assert this.parent.isEntityInitializer();
            final Object parentInstance = this.parent.getResolvedInstance(data.getRowProcessingState());
            assert parentInstance != null;
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(parentInstance);
            if (lazyInitializer != null) {
                this.virtualIdEmbeddable.setValues(lazyInitializer.getImplementation(), data.virtualIdState);
            }
            else {
                this.virtualIdEmbeddable.setValues(parentInstance, data.virtualIdState);
            }
        }
    }
    
    @Override
    protected void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> consumer, final InitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        for (final Initializer<?> initializer : this.initializers) {
            if (initializer != null) {
                consumer.accept(initializer, rowProcessingState);
            }
        }
    }
    
    private void extractRowState(final NonAggregatedIdentifierMappingInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        for (int i = 0; i < this.assemblers.length; ++i) {
            final Object contributorValue = this.assemblers[i].assemble(rowProcessingState);
            if (contributorValue == null) {
                data.setState(Initializer.State.MISSING);
                return;
            }
            if (contributorValue == BatchEntityInsideEmbeddableSelectFetchInitializer.BATCH_PROPERTY) {
                data.virtualIdState[i] = null;
                data.idClassState[i] = null;
            }
            else {
                data.virtualIdState[i] = contributorValue;
                data.idClassState[i] = contributorValue;
                if (this.hasIdClass) {
                    final AttributeMapping virtualIdAttribute = this.virtualIdEmbeddable.getAttributeMapping(i);
                    final AttributeMapping mappedIdAttribute = this.representationEmbeddable.getAttributeMapping(i);
                    if (virtualIdAttribute instanceof ToOneAttributeMapping && !(mappedIdAttribute instanceof ToOneAttributeMapping)) {
                        final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)virtualIdAttribute;
                        final ForeignKeyDescriptor fkDescriptor = toOneAttributeMapping.getForeignKeyDescriptor();
                        final Object associationKey = fkDescriptor.getAssociationKeyFromSide(data.virtualIdState[i], toOneAttributeMapping.getSideNature().inverse(), rowProcessingState.getSession());
                        data.idClassState[i] = associationKey;
                    }
                }
            }
        }
    }
    
    @Override
    public void resolveState(final NonAggregatedIdentifierMappingInitializerData data) {
        if (!data.isFindByIdLookup) {
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            for (final DomainResultAssembler<?> assembler : this.assemblers) {
                assembler.resolveState(rowProcessingState);
            }
        }
    }
    
    @Override
    public boolean isPartOfKey() {
        return true;
    }
    
    @Override
    public boolean isEager() {
        return true;
    }
    
    @Override
    public boolean isLazyCapable() {
        return this.lazyCapable;
    }
    
    @Override
    public boolean hasLazySubInitializers() {
        return this.hasLazySubInitializer;
    }
    
    protected Initializer<InitializerData>[] getInitializers() {
        return this.initializers;
    }
    
    @Override
    public String toString() {
        return "NonAggregatedIdentifierMappingInitializer(" + this.navigablePath + ") : `" + this.getInitializedPart().getJavaType().getJavaTypeClass();
    }
    
    public static class NonAggregatedIdentifierMappingInitializerData extends InitializerData implements ValueAccess
    {
        protected final boolean isFindByIdLookup;
        protected final InitializerData parentData;
        protected final Object[] virtualIdState;
        protected final Object[] idClassState;
        
        public NonAggregatedIdentifierMappingInitializerData(final NonAggregatedIdentifierMappingInitializer initializer, final RowProcessingState rowProcessingState) {
            super(rowProcessingState);
            this.isFindByIdLookup = (!initializer.hasIdClass && rowProcessingState.getEntityId() != null && initializer.navigablePath.getParent().getParent() == null && initializer.navigablePath instanceof EntityIdentifierNavigablePath);
            this.parentData = ((initializer.parent == null) ? null : initializer.parent.getData(rowProcessingState));
            final EmbeddableMappingType virtualIdEmbeddable = initializer.embedded.getEmbeddableTypeDescriptor();
            final int size = virtualIdEmbeddable.getNumberOfFetchables();
            this.virtualIdState = new Object[size];
            this.idClassState = new Object[size];
        }
        
        @Override
        public Object[] getValues() {
            assert this.getState() == Initializer.State.RESOLVED;
            return this.idClassState;
        }
        
        @Override
        public <T> T getValue(final int i, final Class<T> clazz) {
            assert this.getState() == Initializer.State.RESOLVED;
            return clazz.cast(this.idClassState[i]);
        }
        
        @Override
        public Object getOwner() {
            return (this.parentData == null) ? null : this.parentData.getInstance();
        }
    }
}
