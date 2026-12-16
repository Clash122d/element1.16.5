// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.LegacyFetchResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.NonUniqueDiscoveredSqlAliasException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityResult;
import java.util.Comparator;
import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.Collections;
import java.util.Iterator;
import java.util.HashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
@Internal
public class ResultSetMappingImpl implements ResultSetMapping
{
    private final String mappingIdentifier;
    private final boolean isDynamic;
    private List<ResultBuilder> resultBuilders;
    private Map<String, Map<String, DynamicFetchBuilderLegacy>> legacyFetchBuilders;
    
    public ResultSetMappingImpl(final String mappingIdentifier) {
        this(mappingIdentifier, false);
    }
    
    public ResultSetMappingImpl(final String mappingIdentifier, final boolean isDynamic) {
        this.mappingIdentifier = mappingIdentifier;
        this.isDynamic = isDynamic;
    }
    
    private ResultSetMappingImpl(final ResultSetMappingImpl original) {
        this.mappingIdentifier = original.mappingIdentifier;
        this.isDynamic = original.isDynamic;
        if (!original.isDynamic || original.resultBuilders == null) {
            this.resultBuilders = null;
        }
        else {
            final List<ResultBuilder> resultBuilders = new ArrayList<ResultBuilder>(original.resultBuilders.size());
            for (final ResultBuilder resultBuilder : original.resultBuilders) {
                resultBuilders.add(resultBuilder.cacheKeyInstance());
            }
            this.resultBuilders = resultBuilders;
        }
        if (!original.isDynamic || original.legacyFetchBuilders == null) {
            this.legacyFetchBuilders = null;
        }
        else {
            final Map<String, Map<String, DynamicFetchBuilderLegacy>> legacyFetchBuilders = new HashMap<String, Map<String, DynamicFetchBuilderLegacy>>(original.legacyFetchBuilders.size());
            for (final Map.Entry<String, Map<String, DynamicFetchBuilderLegacy>> entry : original.legacyFetchBuilders.entrySet()) {
                final Map<String, DynamicFetchBuilderLegacy> newValue = new HashMap<String, DynamicFetchBuilderLegacy>(entry.getValue().size());
                for (final Map.Entry<String, DynamicFetchBuilderLegacy> builderEntry : entry.getValue().entrySet()) {
                    newValue.put(builderEntry.getKey(), builderEntry.getValue().cacheKeyInstance());
                }
                legacyFetchBuilders.put(entry.getKey(), newValue);
            }
            this.legacyFetchBuilders = legacyFetchBuilders;
        }
    }
    
    @Override
    public String getMappingIdentifier() {
        return this.mappingIdentifier;
    }
    
    @Override
    public boolean isDynamic() {
        return this.isDynamic;
    }
    
    @Override
    public int getNumberOfResultBuilders() {
        return (this.resultBuilders == null) ? 0 : this.resultBuilders.size();
    }
    
    @Override
    public List<ResultBuilder> getResultBuilders() {
        if (this.resultBuilders == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList((List<? extends ResultBuilder>)this.resultBuilders);
    }
    
    @Override
    public void visitResultBuilders(final BiConsumer<Integer, ResultBuilder> resultBuilderConsumer) {
        if (this.resultBuilders == null) {
            return;
        }
        for (int i = 0; i < this.resultBuilders.size(); ++i) {
            resultBuilderConsumer.accept(i, this.resultBuilders.get(i));
        }
    }
    
    @Override
    public void visitLegacyFetchBuilders(final Consumer<DynamicFetchBuilderLegacy> resultBuilderConsumer) {
        if (this.legacyFetchBuilders == null) {
            return;
        }
        for (final Map.Entry<String, Map<String, DynamicFetchBuilderLegacy>> entry : this.legacyFetchBuilders.entrySet()) {
            for (final DynamicFetchBuilderLegacy fetchBuilder : entry.getValue().values()) {
                resultBuilderConsumer.accept(fetchBuilder);
            }
        }
    }
    
    @Override
    public void addResultBuilder(final ResultBuilder resultBuilder) {
        if (this.resultBuilders == null) {
            this.resultBuilders = new ArrayList<ResultBuilder>();
        }
        this.resultBuilders.add(resultBuilder);
    }
    
    @Override
    public void addLegacyFetchBuilder(final DynamicFetchBuilderLegacy fetchBuilder) {
        Map<String, DynamicFetchBuilderLegacy> existingFetchBuildersByOwner;
        if (this.legacyFetchBuilders == null) {
            this.legacyFetchBuilders = new HashMap<String, Map<String, DynamicFetchBuilderLegacy>>();
            existingFetchBuildersByOwner = null;
        }
        else {
            existingFetchBuildersByOwner = this.legacyFetchBuilders.get(fetchBuilder.getOwnerAlias());
        }
        Map<String, DynamicFetchBuilderLegacy> fetchBuildersByOwner;
        if (existingFetchBuildersByOwner == null) {
            fetchBuildersByOwner = new HashMap<String, DynamicFetchBuilderLegacy>();
            this.legacyFetchBuilders.put(fetchBuilder.getOwnerAlias(), fetchBuildersByOwner);
        }
        else {
            fetchBuildersByOwner = existingFetchBuildersByOwner;
        }
        final DynamicFetchBuilderLegacy previousBuilder = fetchBuildersByOwner.put(fetchBuilder.getFetchableName(), fetchBuilder);
        if (previousBuilder != null) {}
    }
    
    @Override
    public void addAffectedTableNames(final Set<String> affectedTableNames, final SessionFactoryImplementor sessionFactory) {
        if (StringHelper.isEmpty(this.mappingIdentifier)) {
            return;
        }
        final EntityPersister entityDescriptor = sessionFactory.getRuntimeMetamodels().getMappingMetamodel().findEntityDescriptor(this.mappingIdentifier);
        if (entityDescriptor == null) {
            return;
        }
        Collections.addAll(affectedTableNames, (String[])entityDescriptor.getQuerySpaces());
    }
    
    @Override
    public JdbcValuesMapping resolve(final JdbcValuesMetadata jdbcResultsMetadata, final LoadQueryInfluencers loadQueryInfluencers, final SessionFactoryImplementor sessionFactory) {
        final int rowSize = jdbcResultsMetadata.getColumnCount();
        int numberOfResults;
        if (this.resultBuilders == null) {
            numberOfResults = rowSize;
        }
        else {
            numberOfResults = this.resultBuilders.size();
        }
        final List<SqlSelection> sqlSelections = new ArrayList<SqlSelection>(rowSize);
        final List<DomainResult<?>> domainResults = new ArrayList<DomainResult<?>>(numberOfResults);
        final String mappingIdentifier = this.mappingIdentifier;
        final Map<String, Map<String, DynamicFetchBuilderLegacy>> legacyFetchBuilders = this.legacyFetchBuilders;
        final List<SqlSelection> obj = sqlSelections;
        Objects.requireNonNull(obj);
        final DomainResultCreationStateImpl creationState = new DomainResultCreationStateImpl(mappingIdentifier, jdbcResultsMetadata, legacyFetchBuilders, (Consumer<SqlSelection>)obj::add, loadQueryInfluencers, sessionFactory);
        for (int i = 0; i < numberOfResults; ++i) {
            final ResultBuilder resultBuilder = (this.resultBuilders != null) ? this.resultBuilders.get(i) : null;
            DomainResult<?> domainResult;
            if (resultBuilder == null) {
                final int valuesArrayPosition = i;
                final List<SqlSelection> obj2 = sqlSelections;
                Objects.requireNonNull(obj2);
                domainResult = this.makeImplicitDomainResult(valuesArrayPosition, (Consumer<SqlSelection>)obj2::add, jdbcResultsMetadata, sessionFactory);
            }
            else {
                final ResultBuilder resultBuilder2 = resultBuilder;
                final int size = domainResults.size();
                final LegacyFetchResolver legacyFetchResolver = creationState.getLegacyFetchResolver();
                Objects.requireNonNull(legacyFetchResolver);
                domainResult = resultBuilder2.buildResult(jdbcResultsMetadata, size, legacyFetchResolver::resolve, creationState);
            }
            if (domainResult.containsAnyNonScalarResults()) {
                creationState.disallowPositionalSelections();
            }
            domainResults.add(domainResult);
        }
        if (this.resultBuilders != null) {
            final Set<String> knownDuplicateAliases = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
            if (this.resultBuilders.size() == 1 && domainResults.size() == 1 && domainResults.get(0) instanceof EntityResult) {
                final EntityResult entityResult = domainResults.get(0);
                final boolean polymorphic = entityResult.getReferencedMappingContainer().getEntityPersister().getEntityMetamodel().isPolymorphic();
                if (polymorphic && (this.legacyFetchBuilders == null || this.legacyFetchBuilders.isEmpty()) && !entityResult.hasJoinFetches()) {
                    final Set<String> aliases = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
                    final AbstractEntityPersister entityPersister = (AbstractEntityPersister)entityResult.getReferencedMappingContainer().getEntityPersister();
                    for (final String[] columns : entityPersister.getContraintOrderedTableKeyColumnClosure()) {
                        addColumns(aliases, knownDuplicateAliases, columns);
                    }
                    addColumn(aliases, knownDuplicateAliases, entityPersister.getDiscriminatorColumnName());
                    addColumn(aliases, knownDuplicateAliases, entityPersister.getVersionColumnName());
                    for (int j = 0; j < entityPersister.countSubclassProperties(); ++j) {
                        addColumns(aliases, knownDuplicateAliases, entityPersister.getSubclassPropertyColumnNames(j));
                    }
                }
            }
            final String[] aliases2 = new String[rowSize];
            final Map<String, Boolean> aliasHasDuplicates = new HashMap<String, Boolean>(rowSize);
            for (int k = 0; k < rowSize; ++k) {
                aliasHasDuplicates.compute(aliases2[k] = jdbcResultsMetadata.resolveColumnName(k + 1), (k, v) -> (v == null) ? Boolean.FALSE : Boolean.TRUE);
            }
            for (final SqlSelection sqlSelection : sqlSelections) {
                final String alias = aliases2[sqlSelection.getValuesArrayPosition()];
                if (!knownDuplicateAliases.contains(alias) && aliasHasDuplicates.get(alias) == Boolean.TRUE) {
                    throw new NonUniqueDiscoveredSqlAliasException("Encountered a duplicated sql alias [" + alias + "] during auto-discovery of a native-sql query");
                }
            }
        }
        return new JdbcValuesMappingImpl(sqlSelections, domainResults, rowSize, creationState.getRegisteredLockModes());
    }
    
    private static void addColumns(final Set<String> aliases, final Set<String> knownDuplicateAliases, final String[] columns) {
        for (int i = 0; i < columns.length; ++i) {
            addColumn(aliases, knownDuplicateAliases, columns[i]);
        }
    }
    
    private static void addColumn(final Set<String> aliases, final Set<String> knownDuplicateAliases, final String column) {
        if (column != null && !aliases.add(column)) {
            knownDuplicateAliases.add(column);
        }
    }
    
    private DomainResult<?> makeImplicitDomainResult(final int valuesArrayPosition, final Consumer<SqlSelection> sqlSelectionConsumer, final JdbcValuesMetadata jdbcResultsMetadata, final SessionFactoryImplementor sessionFactory) {
        final int jdbcPosition = valuesArrayPosition + 1;
        final BasicType<?> jdbcMapping = jdbcResultsMetadata.resolveType(jdbcPosition, (JavaType<?>)null, sessionFactory);
        final String name = jdbcResultsMetadata.resolveColumnName(jdbcPosition);
        final ResultSetMappingSqlSelection sqlSelection = new ResultSetMappingSqlSelection(valuesArrayPosition, (BasicValuedMapping)jdbcMapping);
        sqlSelectionConsumer.accept(sqlSelection);
        return new BasicResult<Object>(valuesArrayPosition, name, jdbcMapping, null, false, false);
    }
    
    @Override
    public NamedResultSetMappingMemento toMemento(final String name) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public JdbcValuesMappingProducer cacheKeyInstance() {
        return new ResultSetMappingImpl(this);
    }
    
    @Override
    public int hashCode() {
        if (this.isDynamic) {
            int result = (this.mappingIdentifier != null) ? this.mappingIdentifier.hashCode() : 0;
            result = 31 * result + ((this.resultBuilders != null) ? this.resultBuilders.hashCode() : 0);
            result = 31 * result + ((this.legacyFetchBuilders != null) ? this.legacyFetchBuilders.hashCode() : 0);
            return result;
        }
        return this.mappingIdentifier.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ResultSetMappingImpl that = (ResultSetMappingImpl)o;
        if (this.isDynamic) {
            return that.isDynamic && Objects.equals(this.mappingIdentifier, that.mappingIdentifier) && Objects.equals(this.resultBuilders, that.resultBuilders) && Objects.equals(this.legacyFetchBuilders, that.legacyFetchBuilders);
        }
        return !that.isDynamic && this.mappingIdentifier != null && this.mappingIdentifier.equals(that.mappingIdentifier);
    }
}
