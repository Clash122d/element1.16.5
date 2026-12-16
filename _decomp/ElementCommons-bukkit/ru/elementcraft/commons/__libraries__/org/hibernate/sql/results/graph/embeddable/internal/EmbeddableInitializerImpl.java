// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.CollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal.BatchEntityInsideEmbeddableSelectFetchInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.VirtualModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.NullValueAssembler;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.AbstractInitializer;

public class EmbeddableInitializerImpl extends AbstractInitializer<EmbeddableInitializerData> implements EmbeddableInitializer<EmbeddableInitializerData>
{
    private final NavigablePath navigablePath;
    private final EmbeddableValuedModelPart embedded;
    private final EmbeddableMappingType embeddableMappingType;
    private final InitializerParent<InitializerData> parent;
    private final boolean isResultInitializer;
    private final boolean isPartOfKey;
    private final boolean createEmptyCompositesEnabled;
    private final SessionFactoryImplementor sessionFactory;
    protected final DomainResultAssembler<?>[][] assemblers;
    protected final BasicResultAssembler<?> discriminatorAssembler;
    protected final Initializer<InitializerData>[][] subInitializers;
    protected final Initializer<InitializerData>[][] subInitializersForResolveFromInitialized;
    protected final Initializer<InitializerData>[][] collectionContainingSubInitializers;
    protected final boolean lazyCapable;
    protected final boolean hasLazySubInitializer;
    
    public EmbeddableInitializerImpl(final EmbeddableResultGraphNode resultDescriptor, final BasicFetch<?> discriminatorFetch, final InitializerParent<?> parent, final AssemblerCreationState creationState, final boolean isResultInitializer) {
        super(creationState);
        this.navigablePath = resultDescriptor.getNavigablePath();
        this.embedded = resultDescriptor.getReferencedMappingContainer();
        this.parent = (InitializerParent<InitializerData>)parent;
        this.isResultInitializer = isResultInitializer;
        this.embeddableMappingType = this.embedded.getEmbeddableTypeDescriptor();
        this.isPartOfKey = (this.embedded.isEntityIdentifierMapping() || Initializer.isPartOfKey(this.navigablePath, parent));
        this.createEmptyCompositesEnabled = (!this.isPartOfKey && this.embeddableMappingType.isCreateEmptyCompositesEnabled());
        this.sessionFactory = creationState.getSqlAstCreationContext().getSessionFactory();
        final Collection<EmbeddableMappingType.ConcreteEmbeddableType> concreteEmbeddableTypes = this.embeddableMappingType.getConcreteEmbeddableTypes();
        final DomainResultAssembler<?>[][] assemblers = new DomainResultAssembler[concreteEmbeddableTypes.isEmpty() ? 1 : concreteEmbeddableTypes.size()][];
        final Initializer<InitializerData>[][] subInitializers = new Initializer[assemblers.length][];
        final Initializer<InitializerData>[][] eagerSubInitializers = new Initializer[subInitializers.length][];
        final Initializer<InitializerData>[][] collectionContainingSubInitializers = new Initializer[subInitializers.length][];
        final int numberOfFetchables = this.embeddableMappingType.getNumberOfFetchables();
        Arrays.fill(subInitializers, Initializer.EMPTY_ARRAY);
        Arrays.fill(eagerSubInitializers, Initializer.EMPTY_ARRAY);
        Arrays.fill(collectionContainingSubInitializers, Initializer.EMPTY_ARRAY);
        for (int i = 0; i < assemblers.length; ++i) {
            assemblers[i] = new DomainResultAssembler[numberOfFetchables];
        }
        boolean lazyCapable = false;
        boolean hasLazySubInitializers = false;
        for (int stateArrayPosition = 0; stateArrayPosition < numberOfFetchables; ++stateArrayPosition) {
            final Fetchable stateArrayContributor = this.embeddableMappingType.getFetchable(stateArrayPosition);
            final Fetch fetch = resultDescriptor.findFetch(stateArrayContributor);
            final DomainResultAssembler<?> stateAssembler = (fetch == null) ? new NullValueAssembler<Object>(stateArrayContributor.getJavaType()) : fetch.createAssembler(this, creationState);
            if (concreteEmbeddableTypes.isEmpty()) {
                assemblers[0][stateArrayPosition] = stateAssembler;
            }
            else {
                for (final EmbeddableMappingType.ConcreteEmbeddableType concreteEmbeddableType : concreteEmbeddableTypes) {
                    if (concreteEmbeddableType.declaresAttribute(stateArrayPosition)) {
                        assemblers[concreteEmbeddableType.getSubclassId()][stateArrayPosition] = stateAssembler;
                    }
                }
            }
            final Initializer<InitializerData> subInitializer = (Initializer<InitializerData>)stateAssembler.getInitializer();
            if (subInitializer != null) {
                for (int subclassId = 0; subclassId < assemblers.length; ++subclassId) {
                    if (subInitializers[subclassId] == Initializer.EMPTY_ARRAY) {
                        subInitializers[subclassId] = new Initializer[numberOfFetchables];
                    }
                    subInitializers[subclassId][stateArrayPosition] = subInitializer;
                    if (subInitializer.isEager()) {
                        if (eagerSubInitializers[subclassId] == Initializer.EMPTY_ARRAY) {
                            eagerSubInitializers[subclassId] = new Initializer[numberOfFetchables];
                        }
                        eagerSubInitializers[subclassId][stateArrayPosition] = subInitializer;
                        hasLazySubInitializers = (hasLazySubInitializers || subInitializer.hasLazySubInitializers());
                        assert fetch != null;
                        final FetchParent fetchParent;
                        if (((fetchParent = fetch.asFetchParent()) != null && fetchParent.containsCollectionFetches()) || subInitializer.isCollectionInitializer()) {
                            if (collectionContainingSubInitializers[subclassId] == Initializer.EMPTY_ARRAY) {
                                collectionContainingSubInitializers[subclassId] = new Initializer[numberOfFetchables];
                            }
                            collectionContainingSubInitializers[subclassId][stateArrayPosition] = subInitializer;
                        }
                    }
                    else {
                        hasLazySubInitializers = true;
                    }
                    lazyCapable = (lazyCapable || subInitializer.isLazyCapable());
                }
            }
        }
        this.assemblers = assemblers;
        this.discriminatorAssembler = ((discriminatorFetch != null) ? ((BasicResultAssembler)discriminatorFetch.createAssembler(this, creationState)) : null);
        this.subInitializers = subInitializers;
        this.subInitializersForResolveFromInitialized = (isEnhancedForLazyLoading(this.embeddableMappingType) ? subInitializers : eagerSubInitializers);
        this.collectionContainingSubInitializers = collectionContainingSubInitializers;
        this.lazyCapable = lazyCapable;
        this.hasLazySubInitializer = hasLazySubInitializers;
    }
    
    private static boolean isEnhancedForLazyLoading(final EmbeddableMappingType embeddableMappingType) {
        return ManagedTypeHelper.isPersistentAttributeInterceptableType(embeddableMappingType.getRepresentationStrategy().getMappedJavaType().getJavaTypeClass());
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
    public boolean isPartOfKey() {
        return this.isPartOfKey;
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
    
    @Override
    protected InitializerData createInitializerData(final RowProcessingState rowProcessingState) {
        return new EmbeddableInitializerData(this, rowProcessingState);
    }
    
    @Override
    public void resolveKey(final EmbeddableInitializerData data) {
        if (data.getState() != Initializer.State.UNINITIALIZED) {
            return;
        }
        data.setInstance(null);
        if (this.discriminatorAssembler != null) {
            assert this.embeddableMappingType.getDiscriminatorMapping() != null;
            final Object discriminatorValue = this.discriminatorAssembler.extractRawValue(data.getRowProcessingState());
            data.concreteEmbeddableType = ((discriminatorValue == null) ? null : this.embeddableMappingType.findSubtypeByDiscriminator(discriminatorValue));
        }
        if (this.isPartOfKey) {
            data.setState(Initializer.State.KEY_RESOLVED);
            if (this.subInitializers[data.getSubclassId()].length == 0) {
                this.resolveInstance(data);
            }
            else {
                this.resolveKeySubInitializers(data);
            }
        }
        else {
            super.resolveKey(data);
        }
    }
    
    @Override
    public void resetResolvedEntityRegistrations(final RowProcessingState rowProcessingState) {
        final EmbeddableInitializerData data = this.getData(rowProcessingState);
        for (final Initializer<InitializerData> initializer : this.subInitializers[data.getSubclassId()]) {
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
    
    private void resolveKeySubInitializers(final EmbeddableInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        for (final Initializer<InitializerData> initializer : this.subInitializers[data.getSubclassId()]) {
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
    
    @Override
    public void resolveFromPreviousRow(final EmbeddableInitializerData data) {
        if (data.getState() == Initializer.State.UNINITIALIZED) {
            if (data.getInstance() == null) {
                data.setState(Initializer.State.MISSING);
            }
            else {
                final RowProcessingState rowProcessingState = data.getRowProcessingState();
                for (final Initializer<InitializerData> initializer : this.collectionContainingSubInitializers[data.getSubclassId()]) {
                    if (initializer != null) {
                        initializer.resolveFromPreviousRow(rowProcessingState);
                    }
                }
                data.setState(Initializer.State.INITIALIZED);
            }
        }
    }
    
    @Override
    public void resolveInstance(final EmbeddableInitializerData data) {
        if (data.getState() != Initializer.State.KEY_RESOLVED) {
            return;
        }
        data.setState(Initializer.State.RESOLVED);
        this.extractRowState(data);
        this.prepareCompositeInstance(data);
    }
    
    @Override
    public void resolveInstance(final Object instance, final EmbeddableInitializerData data) {
        if (instance == null) {
            data.setState(Initializer.State.MISSING);
            data.setInstance(null);
        }
        else {
            data.setState(Initializer.State.INITIALIZED);
            data.setInstance(instance);
            final int subclassId = data.getSubclassId();
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            this.resolveInstanceSubInitializers(subclassId, instance, rowProcessingState);
            if (rowProcessingState.needsResolveState()) {
                for (final DomainResultAssembler<?> assembler : this.assemblers[subclassId]) {
                    assembler.resolveState(rowProcessingState);
                }
            }
        }
    }
    
    private void resolveInstanceSubInitializers(final int subclassId, final Object instance, final RowProcessingState rowProcessingState) {
        final Initializer<?>[] initializers = this.subInitializersForResolveFromInitialized[subclassId];
        for (int i = 0; i < initializers.length; ++i) {
            final Initializer<?> initializer = initializers[i];
            if (initializer != null) {
                final Object subInstance = this.embeddableMappingType.getValue(instance, i);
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
    public void initializeInstance(final EmbeddableInitializerData data) {
        if (data.getState() != Initializer.State.RESOLVED) {
            return;
        }
        data.setState(Initializer.State.INITIALIZED);
        if (this.embedded.getParentInjectionAttributePropertyAccess() != null || this.embedded instanceof VirtualModelPart) {
            this.handleParentInjection(data);
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(data.getInstance());
            if (lazyInitializer != null) {
                if (this.parent != null) {
                    this.embeddableMappingType.setValues(lazyInitializer.getImplementation(), data.rowState);
                }
                else {
                    final Object target = this.embeddableMappingType.getRepresentationStrategy().getInstantiator().instantiate(data, this.sessionFactory);
                    lazyInitializer.setImplementation(target);
                }
            }
            else {
                this.embeddableMappingType.setValues(data.getInstance(), data.rowState);
            }
        }
    }
    
    @Override
    protected void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> consumer, final InitializerData data) {
        final EmbeddableInitializerData embeddableInitializerData = (EmbeddableInitializerData)data;
        final RowProcessingState rowProcessingState = embeddableInitializerData.getRowProcessingState();
        if (embeddableInitializerData.concreteEmbeddableType == null) {
            for (final Initializer<InitializerData>[] array : this.subInitializers) {
                final Initializer<?>[] initializers = array;
                for (final Initializer<?> initializer : array) {
                    if (initializer != null) {
                        consumer.accept(initializer, rowProcessingState);
                    }
                }
            }
        }
        else {
            for (final Initializer<?> initializer2 : this.subInitializers[embeddableInitializerData.getSubclassId()]) {
                if (initializer2 != null) {
                    consumer.accept(initializer2, rowProcessingState);
                }
            }
        }
    }
    
    @Override
    public void initializeInstanceFromParent(final Object parentInstance, final EmbeddableInitializerData data) {
        final AttributeMapping attributeMapping = this.getInitializedPart().asAttributeMapping();
        final Object instance = (attributeMapping != null) ? attributeMapping.getValue(parentInstance) : parentInstance;
        data.setInstance(instance);
        if (instance == null) {
            data.setState(Initializer.State.MISSING);
        }
        else {
            data.setState(Initializer.State.INITIALIZED);
            final RowProcessingState rowProcessingState = data.getRowProcessingState();
            for (final Initializer<?> initializer : this.subInitializers[data.getSubclassId()]) {
                if (initializer != null) {
                    initializer.initializeInstanceFromParent(instance, rowProcessingState);
                }
            }
        }
    }
    
    private void prepareCompositeInstance(final EmbeddableInitializerData data) {
        if (this.parent != null && this.embedded instanceof VirtualModelPart && !this.isPartOfKey && data.getState() != Initializer.State.MISSING) {
            final InitializerData subData = this.parent.getData(data.getRowProcessingState());
            this.parent.resolveInstance(subData);
            data.setInstance(this.parent.getResolvedInstance(subData));
            if (data.getState() == Initializer.State.INITIALIZED) {
                return;
            }
        }
        if (data.getInstance() == null) {
            data.setInstance(this.createCompositeInstance(data));
        }
    }
    
    private void extractRowState(final EmbeddableInitializerData data) {
        boolean stateAllNull = true;
        final DomainResultAssembler<?>[] subAssemblers = this.assemblers[data.getSubclassId()];
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final Object[] rowState = data.rowState;
        for (int i = 0; i < subAssemblers.length; ++i) {
            final DomainResultAssembler<?> assembler = subAssemblers[i];
            final Object contributorValue = (assembler == null) ? null : assembler.assemble(rowProcessingState);
            if (contributorValue == BatchEntityInsideEmbeddableSelectFetchInitializer.BATCH_PROPERTY) {
                rowState[i] = null;
            }
            else {
                rowState[i] = contributorValue;
            }
            if (contributorValue != null) {
                stateAllNull = false;
            }
            else if (this.isPartOfKey) {
                stateAllNull = true;
                break;
            }
        }
        if (stateAllNull) {
            data.setState(Initializer.State.MISSING);
        }
    }
    
    @Override
    public void resolveState(final EmbeddableInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        for (final DomainResultAssembler<?> assembler : this.assemblers[data.getSubclassId()]) {
            assembler.resolveState(rowProcessingState);
        }
    }
    
    private Object createCompositeInstance(final EmbeddableInitializerData data) {
        if (data.getState() == Initializer.State.MISSING && !this.createEmptyCompositesEnabled) {
            return null;
        }
        final EmbeddableInstantiator instantiator = (data.concreteEmbeddableType == null) ? this.embeddableMappingType.getRepresentationStrategy().getInstantiator() : data.concreteEmbeddableType.getInstantiator();
        final Object instance = instantiator.instantiate(data, this.sessionFactory);
        data.setState(Initializer.State.RESOLVED);
        return instance;
    }
    
    private void handleParentInjection(final EmbeddableInitializerData data) {
        final PropertyAccess parentInjectionAccess = this.embedded.getParentInjectionAttributePropertyAccess();
        if (parentInjectionAccess == null) {
            return;
        }
        final Initializer<?> owningInitializer = this.determineOwningInitializer();
        final Object parent = this.determineParentInstance(owningInitializer, data.getRowProcessingState());
        if (parent == null) {
            return;
        }
        final Setter setter = parentInjectionAccess.getSetter();
        assert setter != null;
        setter.set(data.getInstance(), parent);
    }
    
    private Initializer<?> determineOwningInitializer() {
        for (InitializerParent<?> parent = this.parent; parent != null; parent = parent.getParent()) {
            if (!parent.isEmbeddableInitializer()) {
                return parent;
            }
        }
        throw new UnsupportedOperationException("Injection of parent instance into embeddable result is not possible");
    }
    
    private Object determineParentInstance(final Initializer<?> parentInitializer, final RowProcessingState rowProcessingState) {
        if (parentInitializer == null) {
            throw new UnsupportedOperationException("Cannot determine Embeddable: " + this.navigablePath + " parent instance, parent initializer is null");
        }
        final CollectionInitializer<?> collectionInitializer = parentInitializer.asCollectionInitializer();
        if (collectionInitializer != null) {
            return collectionInitializer.getCollectionInstance(rowProcessingState).getOwner();
        }
        final EntityInitializer<?> parentEntityInitializer = parentInitializer.asEntityInitializer();
        if (parentEntityInitializer != null) {
            return parentEntityInitializer.getTargetInstance(rowProcessingState);
        }
        throw new UnsupportedOperationException("The Embeddable: " + this.navigablePath + " parent initializer is neither an instance of an EntityInitializer nor of a CollectionInitializer");
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.navigablePath + ") : `" + this.getInitializedPart().getJavaType().getJavaTypeClass();
    }
    
    public static class EmbeddableInitializerData extends InitializerData implements ValueAccess
    {
        protected final InitializerData parentData;
        protected final Object[] rowState;
        protected EmbeddableMappingType.ConcreteEmbeddableType concreteEmbeddableType;
        
        public EmbeddableInitializerData(final EmbeddableInitializerImpl initializer, final RowProcessingState rowProcessingState) {
            super(rowProcessingState);
            this.parentData = ((initializer.parent == null) ? null : initializer.parent.getData(rowProcessingState));
            final int size = initializer.embeddableMappingType.getNumberOfFetchables();
            this.rowState = new Object[size];
        }
        
        @Override
        public Object[] getValues() {
            return (Object[])((this.getState() == Initializer.State.MISSING) ? null : this.rowState);
        }
        
        @Override
        public <T> T getValue(final int i, final Class<T> clazz) {
            return (this.getState() == Initializer.State.MISSING) ? null : clazz.cast(this.rowState[i]);
        }
        
        @Override
        public Object getOwner() {
            return (this.parentData == null) ? null : this.parentData.getInstance();
        }
        
        public int getSubclassId() {
            return (this.concreteEmbeddableType == null) ? 0 : this.concreteEmbeddableType.getSubclassId();
        }
    }
}
