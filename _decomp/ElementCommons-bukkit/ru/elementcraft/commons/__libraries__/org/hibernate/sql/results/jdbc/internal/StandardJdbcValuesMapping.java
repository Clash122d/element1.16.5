// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal.AbstractImmediateCollectionInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.ResultsLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.DynamicInstantiationResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.InitializersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.NavigablePathMapToInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingResolution;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.SqlSelectionImpl;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMapping;

public class StandardJdbcValuesMapping implements JdbcValuesMapping
{
    private final List<SqlSelection> sqlSelections;
    private final List<DomainResult<?>> domainResults;
    private final boolean needsResolve;
    private final int[] valueIndexesToCacheIndexes;
    private final int rowToCacheSize;
    private JdbcValuesMappingResolutionImpl resolution;
    
    public StandardJdbcValuesMapping(final List<SqlSelection> sqlSelections, final List<DomainResult<?>> domainResults) {
        this.sqlSelections = sqlSelections;
        this.domainResults = domainResults;
        final int rowSize = sqlSelections.size();
        final BitSet valueIndexesToCache = new BitSet(rowSize);
        for (final DomainResult<?> domainResult : domainResults) {
            domainResult.collectValueIndexesToCache(valueIndexesToCache);
        }
        final int[] valueIndexesToCacheIndexes = new int[rowSize];
        int cacheIndex = 0;
        boolean needsResolve = false;
        for (int i = 0; i < valueIndexesToCacheIndexes.length; ++i) {
            final SqlSelection sqlSelection = sqlSelections.get(i);
            needsResolve = (needsResolve || (sqlSelection instanceof SqlSelectionImpl && ((SqlSelectionImpl)sqlSelection).needsResolve()));
            if (valueIndexesToCache.get(i)) {
                valueIndexesToCacheIndexes[i] = cacheIndex++;
            }
            else {
                valueIndexesToCacheIndexes[i] = -1;
            }
        }
        this.needsResolve = needsResolve;
        this.valueIndexesToCacheIndexes = ((cacheIndex == 0) ? ArrayHelper.EMPTY_INT_ARRAY : valueIndexesToCacheIndexes);
        this.rowToCacheSize = cacheIndex;
    }
    
    @Override
    public List<SqlSelection> getSqlSelections() {
        return this.sqlSelections;
    }
    
    @Override
    public List<DomainResult<?>> getDomainResults() {
        return this.domainResults;
    }
    
    @Override
    public int getRowSize() {
        return this.sqlSelections.size();
    }
    
    @Override
    public int[] getValueIndexesToCacheIndexes() {
        return this.valueIndexesToCacheIndexes;
    }
    
    @Override
    public int getRowToCacheSize() {
        return this.rowToCacheSize;
    }
    
    public boolean needsResolve() {
        return this.needsResolve;
    }
    
    @Override
    public JdbcValuesMappingResolution resolveAssemblers(final SessionFactoryImplementor sessionFactory) {
        final JdbcValuesMappingResolutionImpl resolution = this.resolution;
        if (resolution != null) {
            return resolution;
        }
        final AssemblerCreationStateImpl creationState = new AssemblerCreationStateImpl(this, sessionFactory);
        final DomainResultAssembler<?>[] domainResultAssemblers = this.resolveAssemblers(creationState).toArray(new DomainResultAssembler[0]);
        creationState.initializerMap.logInitializers();
        return this.resolution = new JdbcValuesMappingResolutionImpl(domainResultAssemblers, creationState.hasCollectionInitializers, creationState.initializerListBuilder.build());
    }
    
    private List<DomainResultAssembler<?>> resolveAssemblers(final AssemblerCreationState creationState) {
        final List<DomainResultAssembler<?>> assemblers = (List<DomainResultAssembler<?>>)CollectionHelper.arrayList(this.domainResults.size());
        for (int i = 0; i < this.domainResults.size(); ++i) {
            final DomainResultAssembler<?> resultAssembler = this.domainResults.get(i).createResultAssembler(null, creationState);
            assemblers.add(resultAssembler);
        }
        return assemblers;
    }
    
    @Override
    public LockMode determineDefaultLockMode(final String alias, final LockMode defaultLockMode) {
        return defaultLockMode;
    }
    
    private static class AssemblerCreationStateImpl implements AssemblerCreationState
    {
        private final JdbcValuesMapping jdbcValuesMapping;
        private final SessionFactoryImplementor sessionFactory;
        private final NavigablePathMapToInitializer initializerMap;
        private final InitializersList.Builder initializerListBuilder;
        private int initializerId;
        boolean hasCollectionInitializers;
        Boolean dynamicInstantiation;
        Boolean containsMultipleCollectionFetches;
        
        public AssemblerCreationStateImpl(final JdbcValuesMapping jdbcValuesMapping, final SessionFactoryImplementor sessionFactory) {
            this.initializerMap = new NavigablePathMapToInitializer();
            this.initializerListBuilder = new InitializersList.Builder();
            this.jdbcValuesMapping = jdbcValuesMapping;
            this.sessionFactory = sessionFactory;
        }
        
        @Override
        public boolean isDynamicInstantiation() {
            if (this.dynamicInstantiation == null) {
                this.dynamicInstantiation = this.jdbcValuesMapping.getDomainResults().stream().anyMatch(domainResult -> domainResult instanceof DynamicInstantiationResult);
            }
            return this.dynamicInstantiation;
        }
        
        @Override
        public boolean containsMultipleCollectionFetches() {
            if (this.containsMultipleCollectionFetches == null) {
                int collectionFetchesCount = 0;
                for (final DomainResult<?> domainResult : this.jdbcValuesMapping.getDomainResults()) {
                    if (domainResult instanceof FetchParent) {
                        collectionFetchesCount += ((FetchParent)domainResult).getCollectionFetchesCount();
                    }
                }
                this.containsMultipleCollectionFetches = (collectionFetchesCount > 1);
            }
            return this.containsMultipleCollectionFetches;
        }
        
        @Override
        public int acquireInitializerId() {
            return this.initializerId++;
        }
        
        @Override
        public Initializer<?> resolveInitializer(final NavigablePath navigablePath, final ModelPart fetchedModelPart, final Supplier<Initializer<?>> producer) {
            return this.resolveInitializer(navigablePath, fetchedModelPart, null, null, (resultGraphNode, parent, creationState) -> producer.get());
        }
        
        @Override
        public <P extends FetchParent> Initializer<?> resolveInitializer(final P resultGraphNode, final InitializerParent<?> parent, final InitializerProducer<P> producer) {
            return this.resolveInitializer(resultGraphNode.getNavigablePath(), resultGraphNode.getReferencedModePart(), resultGraphNode, parent, producer);
        }
        
        public <T extends FetchParent> Initializer<?> resolveInitializer(final NavigablePath navigablePath, final ModelPart fetchedModelPart, final T resultGraphNode, final InitializerParent<?> parent, final InitializerProducer<T> producer) {
            final Initializer<?> existing = this.initializerMap.get(navigablePath);
            if (existing != null && fetchedModelPart.getNavigableRole().equals(existing.getInitializedPart().getNavigableRole())) {
                ResultsLogger.RESULTS_MESSAGE_LOGGER.tracef("Returning previously-registered initializer : %s", existing);
                return existing;
            }
            final Initializer<?> initializer = producer.createInitializer(resultGraphNode, parent, this);
            ResultsLogger.RESULTS_MESSAGE_LOGGER.tracef("Registering initializer : %s", initializer);
            if (initializer instanceof AbstractImmediateCollectionInitializer) {
                this.hasCollectionInitializers = true;
            }
            this.initializerMap.put(navigablePath, initializer);
            this.initializerListBuilder.addInitializer(initializer);
            return initializer;
        }
        
        @Override
        public SqlAstCreationContext getSqlAstCreationContext() {
            return this.sessionFactory;
        }
    }
}
