// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.LoggingHelper;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreLoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PreLoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ForeignKeys;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.UniqueKeyEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CacheEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CachedDomainDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.EntityDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.CacheEntityLoaderHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.StaleObjectStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.map.MapProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityUniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorValueDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.WrongClassException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBackRefImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityFilterException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Status;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.AbstractImmediateCollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import java.util.function.Function;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.NullValueAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CompositeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResultGraphNode;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ImmutableBitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.NotFoundAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal.AbstractInitializer;

public class EntityInitializerImpl extends AbstractInitializer<EntityInitializerData> implements EntityInitializer<EntityInitializerData>
{
    private final EntityValuedModelPart referencedModelPart;
    private final EntityPersister entityDescriptor;
    private final EntityPersister rootEntityDescriptor;
    private final Type keyTypeForEqualsHashCode;
    private final NavigablePath navigablePath;
    private final String sourceAlias;
    private final InitializerParent<?> parent;
    private final NotFoundAction notFoundAction;
    private final boolean affectedByFilter;
    private final boolean isPartOfKey;
    private final boolean isResultInitializer;
    private final boolean hasKeyManyToOne;
    private final boolean previousRowReuse;
    private final boolean couldUseEmbeddedIdentifierInstanceAsEntity;
    private final DomainResultAssembler<?> keyAssembler;
    private final DomainResultAssembler<?> identifierAssembler;
    private final BasicResultAssembler<?> discriminatorAssembler;
    private final DomainResultAssembler<?> versionAssembler;
    private final DomainResultAssembler<Object> rowIdAssembler;
    private final DomainResultAssembler<?>[][] assemblers;
    private final Initializer<?>[] allInitializers;
    private final Initializer<?>[][] subInitializers;
    private final Initializer<?>[][] subInitializersForResolveFromInitialized;
    private final Initializer<?>[][] collectionContainingSubInitializers;
    private final MutabilityPlan<Object>[][] updatableAttributeMutabilityPlans;
    private final ImmutableBitSet[] lazySets;
    private final ImmutableBitSet[] maybeLazySets;
    private final boolean hasLazySubInitializers;
    private final ConcurrentHashMap<String, Type[]> parentEntityAttributeTypes;
    
    public EntityInitializerImpl(final EntityResultGraphNode resultDescriptor, final String sourceAlias, final Fetch identifierFetch, final Fetch discriminatorFetch, final DomainResult<?> keyResult, final DomainResult<Object> rowIdResult, final NotFoundAction notFoundAction, final boolean affectedByFilter, final InitializerParent<?> parent, final boolean isResultInitializer, final AssemblerCreationState creationState) {
        super(creationState);
        this.parentEntityAttributeTypes = new ConcurrentHashMap<String, Type[]>();
        this.referencedModelPart = resultDescriptor.getEntityValuedModelPart();
        this.entityDescriptor = (EntityPersister)this.referencedModelPart.getEntityMappingType();
        final String rootEntityName = this.entityDescriptor.getRootEntityName();
        this.rootEntityDescriptor = ((rootEntityName == null || rootEntityName.equals(this.entityDescriptor.getEntityName())) ? this.entityDescriptor : this.entityDescriptor.getRootEntityDescriptor().getEntityPersister());
        this.keyTypeForEqualsHashCode = this.entityDescriptor.getIdentifierType().getTypeForEqualsHashCode();
        this.couldUseEmbeddedIdentifierInstanceAsEntity = (this.entityDescriptor.getIdentifierMapping() instanceof CompositeIdentifierMapping && !((CompositeIdentifierMapping)this.entityDescriptor.getIdentifierMapping()).hasContainingClass());
        this.navigablePath = resultDescriptor.getNavigablePath();
        this.sourceAlias = sourceAlias;
        this.parent = parent;
        this.isResultInitializer = isResultInitializer;
        this.isPartOfKey = Initializer.isPartOfKey(this.navigablePath, parent);
        this.previousRowReuse = (!isPreviousRowReuse(parent) && (resultDescriptor.containsCollectionFetches() || creationState.containsMultipleCollectionFetches()));
        assert !(!isResultInitializer) : "Identifier must be fetched, unless this is a result initializer";
        if (identifierFetch == null) {
            this.identifierAssembler = null;
            this.hasKeyManyToOne = false;
        }
        else {
            this.identifierAssembler = identifierFetch.createAssembler(this, creationState);
            final Initializer<?> initializer = this.identifierAssembler.getInitializer();
            this.hasKeyManyToOne = (initializer != null && initializer.isLazyCapable());
        }
        assert this.entityDescriptor.hasSubclasses() == (discriminatorFetch != null) : "Discriminator should only be fetched if the entity has subclasses";
        this.discriminatorAssembler = ((discriminatorFetch != null) ? ((BasicResultAssembler)discriminatorFetch.createAssembler(this, creationState)) : null);
        final EntityVersionMapping versionMapping = this.entityDescriptor.getVersionMapping();
        if (versionMapping != null) {
            final Fetch versionFetch = resultDescriptor.findFetch(versionMapping);
            assert versionFetch != null;
            this.versionAssembler = versionFetch.createAssembler(this, creationState);
        }
        else {
            this.versionAssembler = null;
        }
        this.rowIdAssembler = ((rowIdResult != null) ? rowIdResult.createResultAssembler(this, creationState) : null);
        final int fetchableCount = this.entityDescriptor.getNumberOfFetchables();
        final Collection<EntityMappingType> subMappingTypes = this.rootEntityDescriptor.getSubMappingTypes();
        final DomainResultAssembler<?>[][] assemblers = new DomainResultAssembler[subMappingTypes.size() + 1][];
        final Initializer<?>[] allInitializers = new Initializer[fetchableCount];
        final Initializer<?>[][] subInitializers = new Initializer[subMappingTypes.size() + 1][];
        final Initializer<?>[][] eagerSubInitializers = new Initializer[subMappingTypes.size() + 1][];
        final Initializer<?>[][] collectionContainingSubInitializers = new Initializer[subMappingTypes.size() + 1][];
        final BitSet[] lazySets = new BitSet[subMappingTypes.size() + 1];
        final BitSet[] maybeLazySets = new BitSet[subMappingTypes.size() + 1];
        final MutabilityPlan[][] updatableAttributeMutabilityPlans = new MutabilityPlan[subMappingTypes.size() + 1][];
        assemblers[this.rootEntityDescriptor.getSubclassId()] = new DomainResultAssembler[this.rootEntityDescriptor.getNumberOfFetchables()];
        updatableAttributeMutabilityPlans[this.rootEntityDescriptor.getSubclassId()] = new MutabilityPlan[this.rootEntityDescriptor.getNumberOfAttributeMappings()];
        for (final EntityMappingType subMappingType : subMappingTypes) {
            assemblers[subMappingType.getSubclassId()] = new DomainResultAssembler[subMappingType.getNumberOfFetchables()];
            updatableAttributeMutabilityPlans[subMappingType.getSubclassId()] = new MutabilityPlan[subMappingType.getNumberOfAttributeMappings()];
        }
        boolean hasLazySubInitializers = false;
        for (int i = 0; i < fetchableCount; ++i) {
            final AttributeMapping attributeMapping = this.entityDescriptor.getFetchable(i).asAttributeMapping();
            final Fetch fetch = resultDescriptor.findFetch(attributeMapping);
            final DomainResultAssembler<?> stateAssembler = (fetch == null) ? new NullValueAssembler<Object>(attributeMapping.getMappedType().getMappedJavaType()) : fetch.createAssembler(this, creationState);
            final int stateArrayPosition = attributeMapping.getStateArrayPosition();
            final EntityMappingType declaringType = attributeMapping.getDeclaringType().asEntityMappingType();
            final int subclassId = declaringType.getSubclassId();
            final Initializer<?> subInitializer = stateAssembler.getInitializer();
            if (subInitializer != null) {
                allInitializers[i] = subInitializer;
                if (subInitializers[subclassId] == null) {
                    subInitializers[subclassId] = new Initializer[fetchableCount];
                    eagerSubInitializers[subclassId] = new Initializer[fetchableCount];
                    collectionContainingSubInitializers[subclassId] = new Initializer[fetchableCount];
                    lazySets[subclassId] = new BitSet(fetchableCount);
                    maybeLazySets[subclassId] = new BitSet(fetchableCount);
                }
                subInitializers[subclassId][stateArrayPosition] = subInitializer;
                if (subInitializer.isEager()) {
                    eagerSubInitializers[subclassId][stateArrayPosition] = subInitializer;
                    if (subInitializer.hasLazySubInitializers()) {
                        maybeLazySets[subclassId].set(stateArrayPosition);
                        hasLazySubInitializers = true;
                    }
                    assert fetch != null;
                    final FetchParent fetchParent;
                    if (((fetchParent = fetch.asFetchParent()) != null && fetchParent.containsCollectionFetches()) || subInitializer.isCollectionInitializer()) {
                        collectionContainingSubInitializers[subclassId][stateArrayPosition] = subInitializer;
                    }
                }
                else {
                    lazySets[subclassId].set(stateArrayPosition);
                    maybeLazySets[subclassId].set(stateArrayPosition);
                    hasLazySubInitializers = true;
                }
            }
            assemblers[subclassId][stateArrayPosition] = stateAssembler;
            final AttributeMetadata attributeMetadata = attributeMapping.getAttributeMetadata();
            if (attributeMetadata.isUpdatable()) {
                updatableAttributeMutabilityPlans[subclassId][stateArrayPosition] = attributeMetadata.getMutabilityPlan();
            }
            for (final EntityMappingType subMappingType2 : declaringType.getSubMappingTypes()) {
                assemblers[subMappingType2.getSubclassId()][stateArrayPosition] = stateAssembler;
                updatableAttributeMutabilityPlans[subMappingType2.getSubclassId()][stateArrayPosition] = updatableAttributeMutabilityPlans[subclassId][stateArrayPosition];
                if (subInitializer != null) {
                    if (subInitializers[subMappingType2.getSubclassId()] == null) {
                        subInitializers[subMappingType2.getSubclassId()] = new Initializer[fetchableCount];
                        eagerSubInitializers[subMappingType2.getSubclassId()] = new Initializer[fetchableCount];
                        collectionContainingSubInitializers[subMappingType2.getSubclassId()] = new Initializer[fetchableCount];
                        lazySets[subMappingType2.getSubclassId()] = new BitSet(fetchableCount);
                        maybeLazySets[subMappingType2.getSubclassId()] = new BitSet(fetchableCount);
                    }
                    subInitializers[subMappingType2.getSubclassId()][stateArrayPosition] = subInitializer;
                    eagerSubInitializers[subMappingType2.getSubclassId()][stateArrayPosition] = eagerSubInitializers[subclassId][stateArrayPosition];
                    collectionContainingSubInitializers[subMappingType2.getSubclassId()][stateArrayPosition] = collectionContainingSubInitializers[subclassId][stateArrayPosition];
                    if (lazySets[subclassId].get(stateArrayPosition)) {
                        lazySets[subMappingType2.getSubclassId()].set(stateArrayPosition);
                    }
                    if (!maybeLazySets[subclassId].get(stateArrayPosition)) {
                        continue;
                    }
                    maybeLazySets[subMappingType2.getSubclassId()].set(stateArrayPosition);
                }
            }
        }
        final BitSet emptyBitSet = new BitSet();
        for (int j = 0; j < subInitializers.length; ++j) {
            boolean emptySubInitializers = true;
            if (subInitializers[j] != null) {
                for (final Initializer<?> initializer2 : subInitializers[j]) {
                    if (initializer2 != null) {
                        emptySubInitializers = false;
                        break;
                    }
                }
            }
            if (emptySubInitializers) {
                subInitializers[j] = Initializer.EMPTY_ARRAY;
                maybeLazySets[j] = (lazySets[j] = emptyBitSet);
            }
            boolean emptyContainingSubInitializers = true;
            if (collectionContainingSubInitializers[j] != null) {
                for (final Initializer<?> initializer3 : collectionContainingSubInitializers[j]) {
                    if (initializer3 != null) {
                        emptyContainingSubInitializers = false;
                        break;
                    }
                }
            }
            if (emptyContainingSubInitializers) {
                collectionContainingSubInitializers[j] = Initializer.EMPTY_ARRAY;
            }
            boolean emptyEagerSubInitializers = true;
            if (eagerSubInitializers[j] != null) {
                for (final Initializer<?> initializer4 : eagerSubInitializers[j]) {
                    if (initializer4 != null) {
                        emptyEagerSubInitializers = false;
                        break;
                    }
                }
            }
            if (emptyEagerSubInitializers) {
                eagerSubInitializers[j] = Initializer.EMPTY_ARRAY;
            }
        }
        this.assemblers = assemblers;
        this.allInitializers = allInitializers;
        this.subInitializers = subInitializers;
        this.subInitializersForResolveFromInitialized = (this.rootEntityDescriptor.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading() ? subInitializers : eagerSubInitializers);
        this.collectionContainingSubInitializers = collectionContainingSubInitializers;
        this.lazySets = Arrays.stream(lazySets).map((Function<? super BitSet, ?>)ImmutableBitSet::valueOf).toArray(ImmutableBitSet[]::new);
        this.maybeLazySets = Arrays.stream(maybeLazySets).map((Function<? super BitSet, ?>)ImmutableBitSet::valueOf).toArray(ImmutableBitSet[]::new);
        this.hasLazySubInitializers = hasLazySubInitializers;
        this.updatableAttributeMutabilityPlans = updatableAttributeMutabilityPlans;
        this.notFoundAction = notFoundAction;
        this.keyAssembler = ((keyResult == null) ? null : keyResult.createResultAssembler(this, creationState));
        this.affectedByFilter = affectedByFilter;
    }
    
    private static boolean isPreviousRowReuse(InitializerParent<?> parent) {
        while (parent != null) {
            if (parent instanceof EntityInitializerImpl) {
                return ((EntityInitializerImpl)parent).isPreviousRowReuse();
            }
            if (parent instanceof AbstractImmediateCollectionInitializer) {
                return false;
            }
            parent = parent.getParent();
        }
        return false;
    }
    
    @Override
    protected EntityInitializerData createInitializerData(final RowProcessingState rowProcessingState) {
        return new EntityInitializerData(this, rowProcessingState);
    }
    
    @Override
    public void resolveKey(final EntityInitializerData data) {
        this.resolveKey(data, false);
    }
    
    @Override
    public Object getEntityIdentifier(final EntityInitializerData data) {
        return (data.entityKey == null) ? null : data.entityKey.getIdentifier();
    }
    
    @Override
    public EntityKey resolveEntityKeyOnly(final RowProcessingState rowProcessingState) {
        assert this.identifierAssembler != null;
        final EntityInitializerData data = this.getData(rowProcessingState);
        this.resolveKey(data, true);
        try {
            if (data.getState() == Initializer.State.MISSING) {
                return null;
            }
            if (data.entityKey == null) {
                final Object id = this.identifierAssembler.assemble(rowProcessingState);
                if (id == null) {
                    this.setMissing(data);
                    return null;
                }
                this.resolveEntityKey(data, id);
            }
            return data.entityKey;
        }
        finally {
            final Initializer<?> initializer = this.identifierAssembler.getInitializer();
            if (this.hasKeyManyToOne && initializer != null) {
                final EmbeddableInitializer<?> embeddableInitializer = initializer.asEmbeddableInitializer();
                assert embeddableInitializer != null;
                embeddableInitializer.resetResolvedEntityRegistrations(rowProcessingState);
            }
        }
    }
    
    @Override
    public void resetResolvedEntityRegistrations(final RowProcessingState rowProcessingState) {
        final EntityInitializerData data = this.getData(rowProcessingState);
        if (data.getState() == Initializer.State.RESOLVED) {
            rowProcessingState.getSession().getPersistenceContextInternal().removeEntityHolder(data.entityKey);
            rowProcessingState.getJdbcValuesSourceProcessingState().getLoadingEntityHolders().remove(data.entityHolder);
            data.entityKey = null;
            data.entityHolder = null;
            data.setInstance(data.entityInstanceForNotify = null);
        }
    }
    
    protected void resolveKey(final EntityInitializerData data, final boolean entityKeyOnly) {
        if (data.getState() != Initializer.State.UNINITIALIZED) {
            return;
        }
        data.setState(Initializer.State.KEY_RESOLVED);
        final EntityKey oldEntityKey = data.entityKey;
        final Object oldEntityInstance = data.getInstance();
        final Object oldEntityInstanceForNotify = data.entityInstanceForNotify;
        final EntityHolder oldEntityHolder = data.entityHolder;
        final EntityPersister defaultConcreteDescriptor = data.defaultConcreteDescriptor;
        data.concreteDescriptor = defaultConcreteDescriptor;
        final EntityPersister concreteDescriptor = defaultConcreteDescriptor;
        data.entityKey = null;
        data.setInstance(null);
        data.entityInstanceForNotify = null;
        data.entityHolder = null;
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        Object id;
        if (this.identifierAssembler == null) {
            id = rowProcessingState.getEntityId();
            assert id != null : "Initializer requires a not null id for loading";
        }
        else {
            final Initializer<InitializerData> initializer = (Initializer<InitializerData>)this.identifierAssembler.getInitializer();
            if (initializer != null) {
                final InitializerData subData = initializer.getData(rowProcessingState);
                initializer.resolveKey(subData);
                if (subData.getState() == Initializer.State.MISSING) {
                    this.setMissing(data);
                    return;
                }
                if (concreteDescriptor == null) {
                    data.concreteDescriptor = determineConcreteEntityDescriptor(rowProcessingState, this.discriminatorAssembler, this.entityDescriptor);
                    assert data.concreteDescriptor != null;
                }
                if (this.hasKeyManyToOne) {
                    if (!data.shallowCached && !entityKeyOnly) {
                        this.resolveKeySubInitializers(data);
                    }
                    return;
                }
            }
            id = this.identifierAssembler.assemble(rowProcessingState);
            if (id == null) {
                this.setMissing(data);
                return;
            }
        }
        if (oldEntityKey != null && this.previousRowReuse && oldEntityInstance != null && this.areKeysEqual(oldEntityKey.getIdentifier(), id) && !oldEntityHolder.isDetached()) {
            data.setState(Initializer.State.INITIALIZED);
            data.entityKey = oldEntityKey;
            data.setInstance(oldEntityInstance);
            data.entityInstanceForNotify = oldEntityInstanceForNotify;
            data.concreteDescriptor = oldEntityKey.getPersister();
            data.entityHolder = oldEntityHolder;
            if (!entityKeyOnly) {
                this.notifySubInitializersToReusePreviousRowInstance(data);
            }
            return;
        }
        this.resolveEntityKey(data, id);
        if (!entityKeyOnly) {
            this.resolveInstance(data);
            if (!data.shallowCached) {
                if (data.getState() == Initializer.State.INITIALIZED) {
                    if (data.entityHolder.getEntityInitializer() == null) {
                        this.resolveInstanceSubInitializers(data);
                    }
                    else {
                        this.resolveKeySubInitializers(data);
                    }
                }
                else {
                    this.resolveKeySubInitializers(data);
                }
            }
        }
    }
    
    private boolean areKeysEqual(final Object key1, final Object key2) {
        return (this.keyTypeForEqualsHashCode == null) ? key1.equals(key2) : this.keyTypeForEqualsHashCode.isEqual(key1, key2);
    }
    
    protected void resolveInstanceSubInitializers(final EntityInitializerData data) {
        final int subclassId = data.concreteDescriptor.getSubclassId();
        final EntityEntry entityEntry = data.entityHolder.getEntityEntry();
        assert entityEntry != null : "This method should only be called if the entity is already initialized";
        Initializer<?>[] initializers;
        ImmutableBitSet maybeLazySet;
        if (data.entityHolder.getEntityInitializer() == this) {
            initializers = this.collectionContainingSubInitializers[subclassId];
            maybeLazySet = null;
        }
        else {
            initializers = this.subInitializersForResolveFromInitialized[subclassId];
            maybeLazySet = entityEntry.getMaybeLazySet();
            if (initializers.length == 0 || (maybeLazySet != null && this.lazySets[subclassId].contains(maybeLazySet))) {
                return;
            }
        }
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final PersistenceContext persistenceContext = rowProcessingState.getSession().getPersistenceContextInternal();
        assert entityEntry == persistenceContext.getEntry(data.entityInstanceForNotify);
        final Object[] loadedState = entityEntry.getLoadedState();
        Object[] state;
        if (loadedState == null) {
            if (entityEntry.getStatus() == Status.READ_ONLY) {
                state = data.concreteDescriptor.getValues(data.entityInstanceForNotify);
            }
            else {
                assert entityEntry.getStatus() == Status.LOADING;
                return;
            }
        }
        else {
            state = loadedState;
        }
        for (int i = 0; i < initializers.length; ++i) {
            final Initializer<?> initializer = initializers[i];
            if (initializer != null && (maybeLazySet == null || maybeLazySet.get(i))) {
                final Object subInstance = state[i];
                if (subInstance == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                    initializer.resolveKey(rowProcessingState);
                }
                else {
                    initializer.resolveInstance(subInstance, rowProcessingState);
                }
            }
        }
    }
    
    private void notifySubInitializersToReusePreviousRowInstance(final EntityInitializerData data) {
        final EntityEntry entityEntry = data.entityHolder.getEntityEntry();
        Initializer<?>[] subInitializer;
        ImmutableBitSet maybeLazySet;
        if (data.entityHolder.getEntityInitializer() == this) {
            subInitializer = this.collectionContainingSubInitializers[data.concreteDescriptor.getSubclassId()];
            maybeLazySet = null;
        }
        else {
            subInitializer = this.subInitializersForResolveFromInitialized[data.concreteDescriptor.getSubclassId()];
            maybeLazySet = ((entityEntry == null) ? null : entityEntry.getMaybeLazySet());
        }
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        for (int i = 0; i < subInitializer.length; ++i) {
            final Initializer<?> initializer = subInitializer[i];
            if (initializer != null && (maybeLazySet == null || maybeLazySet.get(i))) {
                initializer.resolveFromPreviousRow(rowProcessingState);
            }
        }
    }
    
    protected void resolveKeySubInitializers(final EntityInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        for (final Initializer<?> initializer : this.subInitializers[data.concreteDescriptor.getSubclassId()]) {
            if (initializer != null) {
                initializer.resolveKey(rowProcessingState);
            }
        }
    }
    
    @EnsuresNonNull({ "data.entityKey" })
    protected void resolveEntityKey(final EntityInitializerData data, final Object id) {
        EntityPersister concreteDescriptor = data.concreteDescriptor;
        if (concreteDescriptor == null) {
            final EntityPersister determineConcreteEntityDescriptor = determineConcreteEntityDescriptor(data.getRowProcessingState(), this.discriminatorAssembler, this.entityDescriptor);
            data.concreteDescriptor = determineConcreteEntityDescriptor;
            concreteDescriptor = determineConcreteEntityDescriptor;
            assert concreteDescriptor != null;
        }
        data.entityKey = new EntityKey(id, concreteDescriptor);
    }
    
    protected void setMissing(final EntityInitializerData data) {
        data.entityKey = null;
        data.concreteDescriptor = null;
        data.setInstance(null);
        data.entityInstanceForNotify = null;
        data.entityHolder = null;
        data.setState(Initializer.State.MISSING);
        if (this.keyAssembler != null) {
            final Object fkKeyValue = this.keyAssembler.assemble(data.getRowProcessingState());
            if (fkKeyValue != null && this.notFoundAction != NotFoundAction.IGNORE) {
                if (this.affectedByFilter) {
                    throw new EntityFilterException(this.getEntityDescriptor().getEntityName(), fkKeyValue, this.referencedModelPart.getNavigableRole().getFullPath());
                }
                throw new FetchNotFoundException(this.getEntityDescriptor().getEntityName(), fkKeyValue);
            }
        }
    }
    
    @Override
    public void resolveFromPreviousRow(final EntityInitializerData data) {
        if (data.getState() == Initializer.State.UNINITIALIZED) {
            final EntityKey entityKey = data.entityKey;
            if (entityKey == null) {
                this.setMissing(data);
            }
            else {
                data.setState(Initializer.State.INITIALIZED);
                this.notifySubInitializersToReusePreviousRowInstance(data);
            }
        }
    }
    
    @Override
    public void initializeInstanceFromParent(final Object parentInstance, final EntityInitializerData data) {
        final AttributeMapping attributeMapping = this.getInitializedPart().asAttributeMapping();
        final Object instance = (attributeMapping != null) ? attributeMapping.getValue(parentInstance) : parentInstance;
        final SharedSessionContractImplementor session = data.getRowProcessingState().getSession();
        if (instance == null) {
            this.setMissing(data);
        }
        else {
            data.setInstance(instance);
            final Object unproxy = Hibernate.unproxy(instance);
            data.entityInstanceForNotify = unproxy;
            final Object entityInstanceForNotify = unproxy;
            data.concreteDescriptor = session.getEntityPersister(null, entityInstanceForNotify);
            this.resolveEntityKey(data, data.concreteDescriptor.getIdentifier(entityInstanceForNotify, session));
            data.entityHolder = session.getPersistenceContextInternal().getEntityHolder(data.entityKey);
            data.setState(Initializer.State.INITIALIZED);
            this.initializeSubInstancesFromParent(data);
        }
    }
    
    @Override
    public boolean isResultInitializer() {
        return this.isResultInitializer;
    }
    
    private void deepCopy(final EntityPersister containerDescriptor, final Object[] source, final Object[] target) {
        final MutabilityPlan<Object>[] updatableAttributeMutabilityPlan = this.updatableAttributeMutabilityPlans[containerDescriptor.getSubclassId()];
        for (int i = 0; i < updatableAttributeMutabilityPlan.length; ++i) {
            final Object sourceValue = source[i];
            if (updatableAttributeMutabilityPlan[i] != null && sourceValue != LazyPropertyInitializer.UNFETCHED_PROPERTY && sourceValue != PropertyAccessStrategyBackRefImpl.UNKNOWN) {
                target[i] = updatableAttributeMutabilityPlan[i].deepCopy(source[i]);
            }
        }
    }
    
    @Override
    public ModelPart getInitializedPart() {
        return this.referencedModelPart;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    protected DomainResultAssembler<?> getIdentifierAssembler() {
        return this.identifierAssembler;
    }
    
    @Override
    public EntityPersister getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    @Override
    public Object getTargetInstance(final EntityInitializerData data) {
        return data.entityInstanceForNotify;
    }
    
    @Override
    public InitializerParent<?> getParent() {
        return this.parent;
    }
    
    protected Type[] getParentEntityAttributeTypes(final String attributeName) {
        Type[] types = this.parentEntityAttributeTypes.get(attributeName);
        if (types == null) {
            types = new Type[this.entityDescriptor.getRootEntityDescriptor().getSubclassEntityNames().size()];
            this.initializeAttributeType(types, this.entityDescriptor, attributeName);
            for (final EntityMappingType subMappingType : this.entityDescriptor.getSubMappingTypes()) {
                this.initializeAttributeType(types, subMappingType.getEntityPersister(), attributeName);
            }
            this.parentEntityAttributeTypes.putIfAbsent(attributeName, types);
        }
        return types;
    }
    
    protected void initializeAttributeType(final Type[] attributeTypes, final EntityPersister entityDescriptor, final String attributeName) {
        if (entityDescriptor.findByPath(attributeName) != null) {
            attributeTypes[entityDescriptor.getSubclassId()] = entityDescriptor.getPropertyType(attributeName);
        }
    }
    
    public static EntityPersister determineConcreteEntityDescriptor(final RowProcessingState rowProcessingState, final BasicResultAssembler<?> discriminatorAssembler, final EntityPersister entityDescriptor) throws WrongClassException {
        if (discriminatorAssembler == null || (rowProcessingState.isQueryCacheHit() && entityDescriptor.useShallowQueryCacheLayout() && !entityDescriptor.storeDiscriminatorInShallowQueryCacheLayout())) {
            return entityDescriptor;
        }
        assert entityDescriptor.hasSubclasses() : "Reading a discriminator from a result set should only happen if the entity has subclasses";
        final EntityDiscriminatorMapping discriminatorMapping = entityDescriptor.getDiscriminatorMapping();
        assert discriminatorMapping != null;
        final Object discriminator = discriminatorAssembler.extractRawValue(rowProcessingState);
        final DiscriminatorValueDetails discriminatorDetails = discriminatorMapping.resolveDiscriminatorValue(discriminator);
        if (discriminatorDetails == null) {
            assert discriminator == null : "Discriminator details should only be null for null values";
            return null;
        }
        else {
            final EntityMappingType indicatedEntity = discriminatorDetails.getIndicatedEntity();
            if (indicatedEntity.isTypeOrSuperType(entityDescriptor)) {
                return indicatedEntity.getEntityPersister();
            }
            throw new WrongClassException(indicatedEntity.getEntityName(), null, entityDescriptor.getEntityName(), discriminator);
        }
    }
    
    protected boolean useEmbeddedIdentifierInstanceAsEntity(final EntityInitializerData data) {
        return data.canUseEmbeddedIdentifierInstanceAsEntity && (data.concreteDescriptor = determineConcreteEntityDescriptor(data.getRowProcessingState(), this.discriminatorAssembler, this.entityDescriptor)) != null && data.concreteDescriptor.isInstance(data.getRowProcessingState().getEntityId());
    }
    
    @Override
    public void resolveInstance(final Object instance, final EntityInitializerData data) {
        if (instance == null) {
            this.setMissing(data);
            return;
        }
        data.setInstance(instance);
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(instance);
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final SharedSessionContractImplementor session = rowProcessingState.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        if (lazyInitializer == null) {
            data.entityInstanceForNotify = instance;
            data.concreteDescriptor = session.getEntityPersister(null, instance);
            this.resolveEntityKey(data, data.concreteDescriptor.getIdentifier(instance, session));
            data.entityHolder = persistenceContext.getEntityHolder(data.entityKey);
            if (data.entityHolder == null) {
                data.entityHolder = persistenceContext.claimEntityHolderIfPossible(data.entityKey, data.entityInstanceForNotify, rowProcessingState.getJdbcValuesSourceProcessingState(), this);
            }
            if (data.concreteDescriptor.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading() && ManagedTypeHelper.isPersistentAttributeInterceptable(data.entityInstanceForNotify) && getAttributeInterceptor(data.entityInstanceForNotify) instanceof EnhancementAsProxyLazinessInterceptor && !((EnhancementAsProxyLazinessInterceptor)getAttributeInterceptor(data.entityInstanceForNotify)).isInitialized()) {
                data.setState(Initializer.State.RESOLVED);
            }
            else {
                data.setState((data.entityHolder.getEntityInitializer() == null) ? Initializer.State.INITIALIZED : Initializer.State.RESOLVED);
            }
            if (data.getState() == Initializer.State.RESOLVED) {
                data.entityHolder = persistenceContext.claimEntityHolderIfPossible(data.entityKey, data.entityInstanceForNotify, rowProcessingState.getJdbcValuesSourceProcessingState(), this);
            }
        }
        else if (lazyInitializer.isUninitialized()) {
            data.setState(Initializer.State.RESOLVED);
            data.concreteDescriptor = ((this.discriminatorAssembler == null) ? this.entityDescriptor : determineConcreteEntityDescriptor(rowProcessingState, this.discriminatorAssembler, this.entityDescriptor));
            assert data.concreteDescriptor != null;
            this.resolveEntityKey(data, lazyInitializer.getIdentifier());
            data.entityHolder = persistenceContext.claimEntityHolderIfPossible(data.entityKey, null, rowProcessingState.getJdbcValuesSourceProcessingState(), this);
            lazyInitializer.setImplementation(data.entityInstanceForNotify = this.resolveEntityInstance(data));
            this.registerLoadingEntity(data, data.entityInstanceForNotify);
        }
        else {
            data.entityInstanceForNotify = lazyInitializer.getImplementation();
            data.concreteDescriptor = session.getEntityPersister(null, data.entityInstanceForNotify);
            this.resolveEntityKey(data, lazyInitializer.getIdentifier());
            data.entityHolder = persistenceContext.getEntityHolder(data.entityKey);
            data.setState(data.entityHolder.isInitialized() ? Initializer.State.INITIALIZED : Initializer.State.RESOLVED);
        }
        if (this.identifierAssembler != null) {
            final Initializer<?> initializer = this.identifierAssembler.getInitializer();
            if (initializer != null) {
                initializer.resolveInstance(data.entityKey.getIdentifier(), rowProcessingState);
            }
        }
        this.upgradeLockMode(data);
        if (data.getState() == Initializer.State.INITIALIZED) {
            this.registerReloadedEntity(data);
            this.resolveInstanceSubInitializers(data);
            if (rowProcessingState.needsResolveState()) {
                this.resolveEntityState(data);
            }
        }
        else {
            this.resolveKeySubInitializers(data);
        }
    }
    
    @Override
    public void resolveInstance(final EntityInitializerData data) {
        if (data.getState() != Initializer.State.KEY_RESOLVED) {
            return;
        }
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        data.setState(Initializer.State.RESOLVED);
        if (data.entityKey == null) {
            assert this.identifierAssembler != null;
            final Object id = this.identifierAssembler.assemble(rowProcessingState);
            if (id == null) {
                this.setMissing(data);
                return;
            }
            this.resolveEntityKey(data, id);
        }
        final PersistenceContext persistenceContext = rowProcessingState.getSession().getPersistenceContextInternal();
        data.entityHolder = persistenceContext.claimEntityHolderIfPossible(data.entityKey, null, rowProcessingState.getJdbcValuesSourceProcessingState(), this);
        if (this.useEmbeddedIdentifierInstanceAsEntity(data)) {
            data.setInstance(data.entityInstanceForNotify = rowProcessingState.getEntityId());
        }
        else {
            this.resolveEntityInstance1(data);
            if (data.uniqueKeyAttributePath != null) {
                final SharedSessionContractImplementor session = rowProcessingState.getSession();
                final EntityPersister concreteDescriptor = this.getConcreteDescriptor(data);
                final EntityUniqueKey euk = new EntityUniqueKey(concreteDescriptor.getEntityName(), data.uniqueKeyAttributePath, rowProcessingState.getEntityUniqueKey(), data.uniqueKeyPropertyTypes[concreteDescriptor.getSubclassId()], session.getFactory());
                session.getPersistenceContextInternal().addEntity(euk, data.getInstance());
            }
        }
        if (data.getInstance() != null) {
            this.upgradeLockMode(data);
            if (data.getState() == Initializer.State.INITIALIZED) {
                this.registerReloadedEntity(data);
                if (rowProcessingState.needsResolveState()) {
                    this.resolveEntityState(data);
                }
            }
            if (data.shallowCached) {
                this.initializeSubInstancesFromParent(data);
            }
        }
    }
    
    protected void resolveEntityInstance1(final EntityInitializerData data) {
        final Object proxy = data.entityHolder.getProxy();
        final boolean unwrapProxy = proxy != null && this.referencedModelPart instanceof ToOneAttributeMapping && ((ToOneAttributeMapping)this.referencedModelPart).isUnwrapProxy() && this.getConcreteDescriptor(data).getBytecodeEnhancementMetadata().isEnhancedForLazyLoading();
        if (!unwrapProxy && this.isProxyInstance(proxy)) {
            final Object entityFromExecutionContext;
            if ((entityFromExecutionContext = this.getEntityFromExecutionContext(data)) != null) {
                data.setInstance(data.entityInstanceForNotify = entityFromExecutionContext);
                this.registerReloadedEntity(data);
            }
            else {
                data.setInstance(proxy);
                if (Hibernate.isInitialized(proxy)) {
                    data.setState(Initializer.State.INITIALIZED);
                    data.entityInstanceForNotify = Hibernate.unproxy(proxy);
                }
                else {
                    final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(proxy);
                    assert lazyInitializer != null;
                    lazyInitializer.setImplementation(data.entityInstanceForNotify = this.resolveEntityInstance2(data));
                }
            }
        }
        else {
            final Object existingEntity = data.entityHolder.getEntity();
            if (existingEntity != null) {
                data.setInstance(data.entityInstanceForNotify = existingEntity);
                if (data.entityHolder.getEntityInitializer() == null) {
                    assert data.entityHolder.isInitialized() == this.isExistingEntityInitialized(existingEntity);
                    if (data.entityHolder.isInitialized()) {
                        data.setState(Initializer.State.INITIALIZED);
                    }
                    else if (this.isResultInitializer()) {
                        this.registerLoadingEntity(data, existingEntity);
                    }
                }
                else if (data.entityHolder.getEntityInitializer() != this) {
                    data.setState(Initializer.State.INITIALIZED);
                }
            }
            else {
                final Object entityFromExecutionContext;
                if ((entityFromExecutionContext = this.getEntityFromExecutionContext(data)) != null) {
                    data.setInstance(data.entityInstanceForNotify = entityFromExecutionContext);
                    if (this.isResultInitializer()) {
                        this.registerLoadingEntity(data, entityFromExecutionContext);
                    }
                }
                else {
                    assert data.entityHolder.getEntityInitializer() == this;
                    data.setInstance(data.entityInstanceForNotify = this.resolveEntityInstance2(data));
                    final Initializer<?> idInitializer;
                    if (data.entityHolder.getEntityInitializer() == this && data.getState() != Initializer.State.INITIALIZED && this.identifierAssembler != null && (idInitializer = this.identifierAssembler.getInitializer()) != null) {
                        idInitializer.initializeInstance(data.getRowProcessingState());
                    }
                }
            }
        }
        assert data.getState() == Initializer.State.INITIALIZED : "Forgot to initialize the entity";
    }
    
    protected Object getEntityFromExecutionContext(final EntityInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final ExecutionContext executionContext = rowProcessingState.getJdbcValuesSourceProcessingState().getExecutionContext();
        if (this.rootEntityDescriptor == executionContext.getRootEntityDescriptor() && this.areKeysEqual(data.entityKey.getIdentifier(), executionContext.getEntityId())) {
            return executionContext.getEntityInstance();
        }
        return null;
    }
    
    protected void upgradeLockMode(final EntityInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        if (data.lockMode != LockMode.NONE && rowProcessingState.upgradeLocks()) {
            final EntityEntry entry = data.entityHolder.getEntityEntry();
            assert entry == rowProcessingState.getSession().getPersistenceContextInternal().getEntry(data.entityInstanceForNotify);
            if (entry != null && entry.getLockMode().lessThan(data.lockMode)) {
                if (this.versionAssembler != null && entry.getLockMode() != LockMode.NONE) {
                    this.checkVersion(data, entry, rowProcessingState);
                }
                entry.setLockMode(data.lockMode);
            }
        }
    }
    
    private boolean isProxyInstance(final Object proxy) {
        return proxy != null && (proxy instanceof MapProxy || this.entityDescriptor.getJavaType().getJavaTypeClass().isInstance(proxy));
    }
    
    private boolean isExistingEntityInitialized(final Object existingEntity) {
        return Hibernate.isInitialized(existingEntity);
    }
    
    private void checkVersion(final EntityInitializerData data, final EntityEntry entry, final RowProcessingState rowProcessingState) throws HibernateException {
        final Object version = entry.getVersion();
        if (version != null) {
            final Object currentVersion = this.versionAssembler.assemble(rowProcessingState);
            if (!data.concreteDescriptor.getVersionType().isEqual(version, currentVersion)) {
                final StatisticsImplementor statistics = rowProcessingState.getSession().getFactory().getStatistics();
                if (statistics.isStatisticsEnabled()) {
                    statistics.optimisticFailure(data.concreteDescriptor.getEntityName());
                }
                throw new StaleObjectStateException(data.concreteDescriptor.getEntityName(), entry.getId());
            }
        }
    }
    
    protected Object resolveEntityInstance2(final EntityInitializerData data) {
        if (data.entityHolder.getEntityInitializer() != this) {
            return data.entityHolder.getEntity();
        }
        assert data.entityHolder.getEntity() == null;
        return this.resolveEntityInstance(data);
    }
    
    protected Object resolveEntityInstance(final EntityInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final Object resolved = this.resolveToOptionalInstance(data);
        if (resolved != null) {
            this.registerLoadingEntity(data, resolved);
            return resolved;
        }
        if (!rowProcessingState.isQueryCacheHit() || !this.entityDescriptor.useShallowQueryCacheLayout()) {
            if (this.entityDescriptor.canUseReferenceCacheEntries()) {
                final Object cached = this.resolveInstanceFromCache(data);
                if (cached != null) {
                    data.setState(Initializer.State.INITIALIZED);
                    return cached;
                }
            }
            final Object instance = this.instantiateEntity(data);
            this.registerLoadingEntity(data, instance);
            return instance;
        }
        data.setState(Initializer.State.INITIALIZED);
        final SharedSessionContractImplementor session = rowProcessingState.getSession();
        assert data.entityHolder.getEntityInitializer() == this;
        rowProcessingState.getJdbcValuesSourceProcessingState().getLoadingEntityHolders().remove(data.entityHolder);
        session.getPersistenceContextInternal().removeEntityHolder(data.entityKey);
        return session.internalLoad(data.concreteDescriptor.getEntityName(), data.entityKey.getIdentifier(), true, false);
    }
    
    protected Object instantiateEntity(final EntityInitializerData data) {
        return data.getRowProcessingState().getSession().instantiate(data.concreteDescriptor, data.entityKey.getIdentifier());
    }
    
    private Object resolveToOptionalInstance(final EntityInitializerData data) {
        if (this.isResultInitializer()) {
            final JdbcValuesSourceProcessingOptions processingOptions = data.getRowProcessingState().getJdbcValuesSourceProcessingState().getProcessingOptions();
            return this.matchesOptionalInstance(data, processingOptions) ? processingOptions.getEffectiveOptionalObject() : null;
        }
        return null;
    }
    
    private boolean matchesOptionalInstance(final EntityInitializerData data, final JdbcValuesSourceProcessingOptions processingOptions) {
        final Object optionalEntityInstance = processingOptions.getEffectiveOptionalObject();
        final Object requestedEntityId = processingOptions.getEffectiveOptionalId();
        return requestedEntityId != null && optionalEntityInstance != null && this.areKeysEqual(requestedEntityId, data.entityKey.getIdentifier());
    }
    
    private Object resolveInstanceFromCache(final EntityInitializerData data) {
        return CacheEntityLoaderHelper.INSTANCE.loadFromSecondLevelCache(data.getRowProcessingState().getSession().asEventSource(), null, data.lockMode, this.entityDescriptor, data.entityKey);
    }
    
    protected void registerLoadingEntity(final EntityInitializerData data, final Object instance) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        rowProcessingState.getSession().getPersistenceContextInternal().claimEntityHolderIfPossible(data.entityKey, instance, rowProcessingState.getJdbcValuesSourceProcessingState(), this);
    }
    
    protected void registerReloadedEntity(final EntityInitializerData data) {
        if (data.hasCallbackActions) {
            data.entityHolder.markAsReloaded(data.getRowProcessingState().getJdbcValuesSourceProcessingState());
        }
    }
    
    @Override
    public void initializeInstance(final EntityInitializerData data) {
        if (data.getState() != Initializer.State.RESOLVED) {
            return;
        }
        if (!this.skipInitialization(data)) {
            assert this.consistentInstance(data);
            this.initializeEntityInstance(data);
        }
        data.setState(Initializer.State.INITIALIZED);
    }
    
    protected boolean consistentInstance(final EntityInitializerData data) {
        final PersistenceContext persistenceContextInternal = data.getRowProcessingState().getSession().getPersistenceContextInternal();
        final Object entity = persistenceContextInternal.getEntity(data.entityKey);
        return entity == null || entity == data.entityInstanceForNotify;
    }
    
    protected void initializeEntityInstance(final EntityInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final SharedSessionContractImplementor session = rowProcessingState.getSession();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityKey entityKey = data.entityKey;
        assert entityKey != null;
        final Object entityIdentifier = entityKey.getIdentifier();
        final Object[] resolvedEntityState = this.extractConcreteTypeStateValues(data);
        this.preLoad(data, resolvedEntityState);
        final Object entityInstanceForNotify = data.entityInstanceForNotify;
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(entityInstanceForNotify)) {
            final PersistentAttributeInterceptor persistentAttributeInterceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(entityInstanceForNotify).$$_hibernate_getInterceptor();
            if (persistentAttributeInterceptor == null || persistentAttributeInterceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                data.concreteDescriptor.getBytecodeEnhancementMetadata().injectInterceptor(entityInstanceForNotify, entityIdentifier, session);
            }
        }
        data.concreteDescriptor.setPropertyValues(entityInstanceForNotify, resolvedEntityState);
        persistenceContext.addEntity(entityKey, entityInstanceForNotify);
        this.registerPossibleUniqueKeyEntries(data, resolvedEntityState, session);
        final Object version = (this.versionAssembler != null) ? this.versionAssembler.assemble(rowProcessingState) : null;
        final Object rowId = (this.rowIdAssembler != null) ? this.rowIdAssembler.assemble(rowProcessingState) : null;
        final LockMode lockModeToAcquire = (data.lockMode == LockMode.NONE) ? LockMode.READ : data.lockMode;
        final EntityEntry entityEntry = persistenceContext.addEntry(entityInstanceForNotify, Status.LOADING, resolvedEntityState, rowId, entityIdentifier, version, lockModeToAcquire, true, data.concreteDescriptor, false);
        entityEntry.setMaybeLazySet(this.maybeLazySets[data.concreteDescriptor.getSubclassId()]);
        data.entityHolder.setEntityEntry(entityEntry);
        this.registerNaturalIdResolution(data, persistenceContext, resolvedEntityState);
        this.takeSnapshot(data, session, persistenceContext, entityEntry, resolvedEntityState);
        data.concreteDescriptor.afterInitialize(entityInstanceForNotify, session);
        assert data.concreteDescriptor.getIdentifier(entityInstanceForNotify, session) != null;
        final StatisticsImplementor statistics = session.getFactory().getStatistics();
        if (statistics.isStatisticsEnabled() && !rowProcessingState.isQueryCacheHit()) {
            statistics.loadEntity(data.concreteDescriptor.getEntityName());
        }
        this.updateCaches(data, session, session.getPersistenceContextInternal(), resolvedEntityState, version);
    }
    
    protected void updateCaches(final EntityInitializerData data, final SharedSessionContractImplementor session, final PersistenceContext persistenceContext, final Object[] resolvedEntityState, final Object version) {
        if (data.concreteDescriptor.canWriteToCache() && !data.getRowProcessingState().isQueryCacheHit() && session.getCacheMode().isPutEnabled()) {
            final EntityDataAccess cacheAccess = data.concreteDescriptor.getCacheAccessStrategy();
            if (cacheAccess != null) {
                this.putInCache(data, session, persistenceContext, resolvedEntityState, version, cacheAccess);
            }
        }
    }
    
    protected void registerNaturalIdResolution(final EntityInitializerData data, final PersistenceContext persistenceContext, final Object[] resolvedEntityState) {
        if (this.entityDescriptor.getNaturalIdMapping() != null) {
            final Object naturalId = this.entityDescriptor.getNaturalIdMapping().extractNaturalIdFromEntityState(resolvedEntityState);
            persistenceContext.getNaturalIdResolutions().cacheResolutionFromLoad(data.entityKey.getIdentifier(), naturalId, this.entityDescriptor);
        }
    }
    
    protected void takeSnapshot(final EntityInitializerData data, final SharedSessionContractImplementor session, final PersistenceContext persistenceContext, final EntityEntry entityEntry, final Object[] resolvedEntityState) {
        if (this.isReallyReadOnly(data, session)) {
            persistenceContext.setEntryStatus(entityEntry, Status.READ_ONLY);
        }
        else {
            this.deepCopy(data.concreteDescriptor, resolvedEntityState, resolvedEntityState);
            persistenceContext.setEntryStatus(entityEntry, Status.MANAGED);
        }
    }
    
    private boolean isReallyReadOnly(final EntityInitializerData data, final SharedSessionContractImplementor session) {
        if (!data.concreteDescriptor.isMutable()) {
            return true;
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(data.getInstance());
        if (lazyInitializer != null) {
            return lazyInitializer.isReadOnly();
        }
        return this.isReadOnly(data.getRowProcessingState(), session);
    }
    
    private void putInCache(final EntityInitializerData data, final SharedSessionContractImplementor session, final PersistenceContext persistenceContext, final Object[] resolvedEntityState, final Object version, final EntityDataAccess cacheAccess) {
        final SessionFactoryImplementor factory = session.getFactory();
        final CacheEntry cacheEntry = data.concreteDescriptor.buildCacheEntry(data.entityInstanceForNotify, resolvedEntityState, version, session);
        final Object cacheKey = cacheAccess.generateCacheKey(data.entityKey.getIdentifier(), this.rootEntityDescriptor, factory, session.getTenantIdentifier());
        final EventManager eventManager = session.getEventManager();
        if (persistenceContext.wasInsertedDuringTransaction(data.concreteDescriptor, data.entityKey.getIdentifier())) {
            boolean cacheContentChanged = false;
            final HibernateMonitoringEvent cachePutEvent = eventManager.beginCachePutEvent();
            try {
                if (cacheAccess.getAccessType() == AccessType.TRANSACTIONAL) {
                    cacheContentChanged = cacheAccess.update(session, cacheKey, data.concreteDescriptor.getCacheEntryStructure().structure(cacheEntry), version, version);
                }
            }
            finally {
                eventManager.completeCachePutEvent(cachePutEvent, session, cacheAccess, data.concreteDescriptor, cacheContentChanged, EventManager.CacheActionDescription.ENTITY_UPDATE);
            }
        }
        else {
            final SessionEventListenerManager eventListenerManager = session.getEventListenerManager();
            boolean put = false;
            final HibernateMonitoringEvent cachePutEvent2 = eventManager.beginCachePutEvent();
            try {
                eventListenerManager.cachePutStart();
                put = cacheAccess.putFromLoad(session, cacheKey, data.concreteDescriptor.getCacheEntryStructure().structure(cacheEntry), version, false);
            }
            finally {
                eventManager.completeCachePutEvent(cachePutEvent2, session, cacheAccess, data.concreteDescriptor, put, EventManager.CacheActionDescription.ENTITY_LOAD);
                final StatisticsImplementor statistics = factory.getStatistics();
                if (put && statistics.isStatisticsEnabled()) {
                    statistics.entityCachePut(this.rootEntityDescriptor.getNavigableRole(), cacheAccess.getRegion().getName());
                }
                eventListenerManager.cachePutEnd();
            }
        }
    }
    
    protected void registerPossibleUniqueKeyEntries(final EntityInitializerData data, final Object[] resolvedEntityState, final SharedSessionContractImplementor session) {
        for (final UniqueKeyEntry entry : data.concreteDescriptor.uniqueKeyEntries()) {
            final String ukName = entry.getUniqueKeyName();
            final int index = entry.getStateArrayPosition();
            final Type type = entry.getPropertyType();
            if (resolvedEntityState[index] != null) {
                Object key;
                if (type instanceof ManyToOneType) {
                    key = ForeignKeys.getEntityIdentifierIfNotUnsaved(((ManyToOneType)type).getAssociatedEntityName(), resolvedEntityState[index], session);
                }
                else {
                    key = resolvedEntityState[index];
                }
                final EntityUniqueKey entityUniqueKey = new EntityUniqueKey(data.concreteDescriptor.getRootEntityDescriptor().getEntityName(), ukName, key, type, session.getFactory());
                session.getPersistenceContextInternal().addEntity(entityUniqueKey, data.entityInstanceForNotify);
            }
        }
    }
    
    protected Object[] extractConcreteTypeStateValues(final EntityInitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final Object[] values = new Object[data.concreteDescriptor.getNumberOfAttributeMappings()];
        final DomainResultAssembler<?>[] concreteAssemblers = this.assemblers[data.concreteDescriptor.getSubclassId()];
        for (int i = 0; i < values.length; ++i) {
            final DomainResultAssembler<?> assembler = concreteAssemblers[i];
            values[i] = ((assembler == null) ? LazyPropertyInitializer.UNFETCHED_PROPERTY : assembler.assemble(rowProcessingState));
        }
        return values;
    }
    
    @Override
    public void resolveState(final EntityInitializerData data) {
        if (this.identifierAssembler != null) {
            this.identifierAssembler.resolveState(data.getRowProcessingState());
        }
        if (this.discriminatorAssembler != null) {
            this.discriminatorAssembler.resolveState(data.getRowProcessingState());
        }
        if (this.keyAssembler != null) {
            this.keyAssembler.resolveState(data.getRowProcessingState());
        }
        if (this.versionAssembler != null) {
            this.versionAssembler.resolveState(data.getRowProcessingState());
        }
        if (this.rowIdAssembler != null) {
            this.rowIdAssembler.resolveState(data.getRowProcessingState());
        }
        if (data.concreteDescriptor == null) {
            data.concreteDescriptor = data.defaultConcreteDescriptor;
            if (data.concreteDescriptor == null) {
                data.concreteDescriptor = determineConcreteEntityDescriptor(data.getRowProcessingState(), NullnessUtil.castNonNull(this.discriminatorAssembler), this.entityDescriptor);
            }
        }
        this.resolveEntityState(data);
    }
    
    protected void resolveEntityState(final EntityInitializerData data) {
        assert data.concreteDescriptor != null;
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        for (final DomainResultAssembler<?> assembler : this.assemblers[data.concreteDescriptor.getSubclassId()]) {
            if (assembler != null) {
                assembler.resolveState(rowProcessingState);
            }
        }
    }
    
    protected boolean skipInitialization(final EntityInitializerData data) {
        if (data.entityHolder.getEntityInitializer() != this) {
            return true;
        }
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final EntityEntry entry = data.entityHolder.getEntityEntry();
        assert entry == rowProcessingState.getSession().getPersistenceContextInternal().getEntry(data.entityInstanceForNotify);
        if (entry == null) {
            return false;
        }
        if (entry.getStatus().isDeletedOrGone()) {
            return true;
        }
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(data.entityInstanceForNotify)) {
            final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(data.entityInstanceForNotify).$$_hibernate_getInterceptor();
            if (interceptor instanceof EnhancementAsProxyLazinessInterceptor) {
                return entry.getStatus() == Status.LOADING;
            }
        }
        return entry.getStatus() != Status.LOADING && rowProcessingState.getJdbcValuesSourceProcessingState().getProcessingOptions().getEffectiveOptionalObject() != data.entityInstanceForNotify;
    }
    
    private boolean isReadOnly(final RowProcessingState rowProcessingState, final SharedSessionContractImplementor persistenceContext) {
        final Boolean readOnly = rowProcessingState.getQueryOptions().isReadOnly();
        return (readOnly == null) ? persistenceContext.isDefaultReadOnly() : readOnly;
    }
    
    protected void preLoad(final EntityInitializerData data, final Object[] resolvedEntityState) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        final SharedSessionContractImplementor session = rowProcessingState.getSession();
        if (session.isEventSource()) {
            final PreLoadEvent preLoadEvent = rowProcessingState.getJdbcValuesSourceProcessingState().getPreLoadEvent();
            assert preLoadEvent != null;
            preLoadEvent.reset();
            preLoadEvent.setEntity(data.getInstance()).setState(resolvedEntityState).setId(data.entityKey.getIdentifier()).setPersister(data.concreteDescriptor);
            session.getFactory().getFastSessionServices().eventListenerGroup_PRE_LOAD.fireEventOnEachListener(preLoadEvent, PreLoadEventListener::onPreLoad);
        }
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
    public boolean hasLazySubInitializers() {
        return this.hasLazySubInitializers;
    }
    
    public boolean isPreviousRowReuse() {
        return this.previousRowReuse;
    }
    
    @Override
    public EntityPersister getConcreteDescriptor(final EntityInitializerData data) {
        assert data.getState() != Initializer.State.UNINITIALIZED;
        return (data.concreteDescriptor == null) ? this.entityDescriptor : data.concreteDescriptor;
    }
    
    protected void initializeSubInstancesFromParent(final EntityInitializerData data) {
        if (data.entityInstanceForNotify != null) {
            for (final Initializer<?> initializer : this.subInitializers[data.concreteDescriptor.getSubclassId()]) {
                if (initializer != null) {
                    initializer.initializeInstanceFromParent(data.entityInstanceForNotify, data.getRowProcessingState());
                }
            }
        }
    }
    
    @Override
    protected void forEachSubInitializer(final BiConsumer<Initializer<?>, RowProcessingState> consumer, final InitializerData data) {
        final RowProcessingState rowProcessingState = data.getRowProcessingState();
        if (this.keyAssembler != null) {
            final Initializer<?> initializer = this.keyAssembler.getInitializer();
            if (initializer != null) {
                consumer.accept(initializer, rowProcessingState);
            }
        }
        if (this.identifierAssembler != null) {
            final Initializer<?> initializer = this.identifierAssembler.getInitializer();
            if (initializer != null) {
                consumer.accept(initializer, rowProcessingState);
            }
        }
        final EntityInitializerData entityInitializerData = (EntityInitializerData)data;
        if (entityInitializerData.concreteDescriptor == null) {
            for (final Initializer<?> initializer2 : this.allInitializers) {
                if (initializer2 != null) {
                    consumer.accept(initializer2, rowProcessingState);
                }
            }
        }
        else {
            for (final Initializer<?> initializer2 : this.subInitializers[entityInitializerData.concreteDescriptor.getSubclassId()]) {
                if (initializer2 != null) {
                    consumer.accept(initializer2, rowProcessingState);
                }
            }
        }
    }
    
    public static PersistentAttributeInterceptor getAttributeInterceptor(final Object entity) {
        return ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_getInterceptor();
    }
    
    @Override
    public String toString() {
        return "EntityJoinedFetchInitializer(" + LoggingHelper.toLoggableString(this.getNavigablePath());
    }
    
    protected DomainResultAssembler<?> getVersionAssembler() {
        return this.versionAssembler;
    }
    
    protected DomainResultAssembler<Object> getRowIdAssembler() {
        return this.rowIdAssembler;
    }
    
    protected DomainResultAssembler<?>[][] getAssemblers() {
        return this.assemblers;
    }
    
    protected BasicResultAssembler<?> getDiscriminatorAssembler() {
        return this.discriminatorAssembler;
    }
    
    protected boolean isKeyManyToOne() {
        return this.hasKeyManyToOne;
    }
    
    protected Initializer<?>[][] getSubInitializers() {
        return this.subInitializers;
    }
    
    public DomainResultAssembler<?> getKeyAssembler() {
        return this.keyAssembler;
    }
    
    public static class EntityInitializerData extends InitializerData
    {
        protected final boolean shallowCached;
        protected final LockMode lockMode;
        protected final String uniqueKeyAttributePath;
        protected final Type[] uniqueKeyPropertyTypes;
        protected final boolean canUseEmbeddedIdentifierInstanceAsEntity;
        protected final boolean hasCallbackActions;
        protected final EntityPersister defaultConcreteDescriptor;
        protected EntityPersister concreteDescriptor;
        protected EntityKey entityKey;
        protected Object entityInstanceForNotify;
        protected EntityHolder entityHolder;
        
        public EntityInitializerData(final EntityInitializerImpl initializer, final RowProcessingState rowProcessingState) {
            super(rowProcessingState);
            final EntityPersister entityDescriptor = initializer.entityDescriptor;
            this.shallowCached = (rowProcessingState.isQueryCacheHit() && entityDescriptor.useShallowQueryCacheLayout());
            this.lockMode = rowProcessingState.determineEffectiveLockMode(initializer.sourceAlias);
            if (initializer.isResultInitializer()) {
                this.uniqueKeyAttributePath = rowProcessingState.getEntityUniqueKeyAttributePath();
                if (this.uniqueKeyAttributePath != null) {
                    this.uniqueKeyPropertyTypes = initializer.getParentEntityAttributeTypes(this.uniqueKeyAttributePath);
                }
                else {
                    this.uniqueKeyPropertyTypes = null;
                }
                this.canUseEmbeddedIdentifierInstanceAsEntity = (rowProcessingState.getEntityId() != null && initializer.couldUseEmbeddedIdentifierInstanceAsEntity);
            }
            else {
                this.uniqueKeyAttributePath = null;
                this.uniqueKeyPropertyTypes = null;
                this.canUseEmbeddedIdentifierInstanceAsEntity = false;
            }
            this.hasCallbackActions = rowProcessingState.hasCallbackActions();
            if (initializer.discriminatorAssembler == null || (rowProcessingState.isQueryCacheHit() && entityDescriptor.useShallowQueryCacheLayout() && !entityDescriptor.storeDiscriminatorInShallowQueryCacheLayout())) {
                this.defaultConcreteDescriptor = entityDescriptor;
            }
            else {
                this.defaultConcreteDescriptor = null;
            }
        }
        
        public EntityInitializerData(final EntityInitializerData original) {
            super(original);
            this.shallowCached = original.shallowCached;
            this.lockMode = original.lockMode;
            this.uniqueKeyAttributePath = original.uniqueKeyAttributePath;
            this.uniqueKeyPropertyTypes = original.uniqueKeyPropertyTypes;
            this.canUseEmbeddedIdentifierInstanceAsEntity = original.canUseEmbeddedIdentifierInstanceAsEntity;
            this.hasCallbackActions = original.hasCallbackActions;
            this.defaultConcreteDescriptor = original.defaultConcreteDescriptor;
            this.concreteDescriptor = original.concreteDescriptor;
            this.entityKey = original.entityKey;
            this.entityInstanceForNotify = original.entityInstanceForNotify;
            this.entityHolder = original.entityHolder;
        }
    }
}
