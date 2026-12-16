// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import java.util.Objects;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBaseConstant;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;

public class DynamicFetchBuilderLegacy implements DynamicFetchBuilder, NativeQuery.FetchReturn, DynamicFetchBuilderContainer
{
    private static final String ELEMENT_PREFIX;
    private static final String INDEX_PREFIX;
    private final String tableAlias;
    private final String ownerTableAlias;
    private final String fetchableName;
    private final List<String> columnNames;
    private final Map<String, FetchBuilder> fetchBuilderMap;
    private final DynamicResultBuilderEntityStandard resultBuilderEntity;
    private LockMode lockMode;
    
    public DynamicFetchBuilderLegacy(final String tableAlias, final String ownerTableAlias, final String fetchableName, final List<String> columnNames, final Map<String, FetchBuilder> fetchBuilderMap) {
        this(tableAlias, ownerTableAlias, fetchableName, columnNames, fetchBuilderMap, null);
    }
    
    public DynamicFetchBuilderLegacy(final String tableAlias, final String ownerTableAlias, final String fetchableName, final List<String> columnNames, final Map<String, FetchBuilder> fetchBuilderMap, final DynamicResultBuilderEntityStandard resultBuilderEntity) {
        this.tableAlias = tableAlias;
        this.ownerTableAlias = ownerTableAlias;
        this.fetchableName = fetchableName;
        this.columnNames = columnNames;
        this.fetchBuilderMap = fetchBuilderMap;
        this.resultBuilderEntity = resultBuilderEntity;
    }
    
    @Override
    public String getTableAlias() {
        return this.tableAlias;
    }
    
    @Override
    public String getOwnerAlias() {
        return this.ownerTableAlias;
    }
    
    @Override
    public String getFetchableName() {
        return this.fetchableName;
    }
    
    @Override
    public DynamicFetchBuilderLegacy cacheKeyInstance() {
        Map<String, FetchBuilder> fetchBuilderMap;
        if (this.fetchBuilderMap == null) {
            fetchBuilderMap = null;
        }
        else {
            fetchBuilderMap = new HashMap<String, FetchBuilder>(this.fetchBuilderMap.size());
            for (final Map.Entry<String, FetchBuilder> entry : this.fetchBuilderMap.entrySet()) {
                fetchBuilderMap.put(entry.getKey(), entry.getValue().cacheKeyInstance());
            }
        }
        return new DynamicFetchBuilderLegacy(this.tableAlias, this.ownerTableAlias, this.fetchableName, (this.columnNames == null) ? null : List.copyOf((Collection<? extends String>)this.columnNames), fetchBuilderMap, (this.resultBuilderEntity == null) ? null : this.resultBuilderEntity.cacheKeyInstance());
    }
    
    @Override
    public Fetch buildFetch(final FetchParent parent, final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationState = ResultsHelper.impl(domainResultCreationState);
        final TableGroup ownerTableGroup = creationState.getFromClauseAccess().findByAlias(this.ownerTableAlias);
        final AttributeMapping attributeMapping = parent.getReferencedMappingContainer().findContainingEntityMapping().findDeclaredAttributeMapping(this.fetchableName);
        TableGroup tableGroup;
        if (attributeMapping instanceof TableGroupJoinProducer) {
            final SqlAliasBase sqlAliasBase = new SqlAliasBaseConstant(this.tableAlias);
            final TableGroupJoin tableGroupJoin = ((TableGroupJoinProducer)attributeMapping).createTableGroupJoin(fetchPath, ownerTableGroup, this.tableAlias, sqlAliasBase, SqlAstJoinType.INNER, true, false, creationState);
            ownerTableGroup.addTableGroupJoin(tableGroupJoin);
            creationState.getFromClauseAccess().registerTableGroup(fetchPath, tableGroup = tableGroupJoin.getJoinedGroup());
        }
        else {
            tableGroup = ownerTableGroup;
        }
        if (this.columnNames != null) {
            ForeignKeyDescriptor keyDescriptor;
            if (attributeMapping instanceof PluralAttributeMapping) {
                final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)attributeMapping;
                keyDescriptor = pluralAttributeMapping.getKeyDescriptor();
            }
            else {
                assert attributeMapping instanceof ToOneAttributeMapping;
                final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)attributeMapping;
                keyDescriptor = toOneAttributeMapping.getForeignKeyDescriptor();
            }
            if (!this.columnNames.isEmpty()) {
                keyDescriptor.forEachSelectable((selectionIndex, selectableMapping) -> this.resolveSqlSelection(this.columnNames.get(selectionIndex), tableGroup.resolveTableReference(fetchPath, keyDescriptor.getKeyPart(), selectableMapping.getContainingTableExpression()), selectableMapping, jdbcResultsMetadata, domainResultCreationState));
            }
            if (this.resultBuilderEntity != null) {
                return this.resultBuilderEntity.buildFetch(parent, attributeMapping, jdbcResultsMetadata, creationState);
            }
        }
        try {
            final Map.Entry<String, NavigablePath> currentRelativePath = creationState.getCurrentRelativePath();
            String prefix;
            if (currentRelativePath == null) {
                prefix = "";
            }
            else {
                prefix = currentRelativePath.getKey().replace(DynamicFetchBuilderLegacy.ELEMENT_PREFIX, "").replace(DynamicFetchBuilderLegacy.INDEX_PREFIX, "");
            }
            creationState.pushExplicitFetchMementoResolver(relativePath -> {
                if (relativePath.startsWith(prefix)) {
                    return this.findFetchBuilder(relativePath.substring(prefix.length()));
                }
                else {
                    return null;
                }
            });
            return parent.generateFetchableFetch(attributeMapping, parent.resolveNavigablePath(attributeMapping), FetchTiming.IMMEDIATE, true, null, domainResultCreationState);
        }
        finally {
            creationState.popExplicitFetchMementoResolver();
        }
    }
    
    private void resolveSqlSelection(final String columnAlias, final TableReference tableReference, final SelectableMapping selectableMapping, final JdbcValuesMetadata jdbcResultsMetadata, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        creationStateImpl.resolveSqlSelection(ResultsHelper.resolveSqlExpression(creationStateImpl, jdbcResultsMetadata, tableReference, selectableMapping, columnAlias), selectableMapping.getJdbcMapping().getJdbcJavaType(), null, domainResultCreationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
    }
    
    @Override
    public NativeQuery.ReturnProperty addColumnAlias(final String columnAlias) {
        this.columnNames.add(columnAlias);
        return this;
    }
    
    @Override
    public List<String> getColumnAliases() {
        return this.columnNames;
    }
    
    @Override
    public NativeQuery.FetchReturn setLockMode(final LockMode lockMode) {
        this.lockMode = lockMode;
        return this;
    }
    
    @Override
    public DynamicFetchBuilderLegacy addProperty(final String propertyName, final String columnAlias) {
        this.addProperty(propertyName).addColumnAlias(columnAlias);
        return this;
    }
    
    @Override
    public DynamicFetchBuilder addProperty(final String propertyName) {
        final DynamicFetchBuilderStandard fetchBuilder = new DynamicFetchBuilderStandard(propertyName);
        this.fetchBuilderMap.put(propertyName, fetchBuilder);
        return fetchBuilder;
    }
    
    @Override
    public FetchBuilder findFetchBuilder(final String fetchableName) {
        return this.fetchBuilderMap.get(fetchableName);
    }
    
    @Override
    public DynamicFetchBuilderContainer addProperty(final String propertyName, final String... columnAliases) {
        final DynamicFetchBuilder fetchBuilder = this.addProperty(propertyName);
        for (final String columnAlias : columnAliases) {
            fetchBuilder.addColumnAlias(columnAlias);
        }
        return this;
    }
    
    @Override
    public void addFetchBuilder(final String propertyName, final FetchBuilder fetchBuilder) {
        this.fetchBuilderMap.put(propertyName, fetchBuilder);
    }
    
    @Override
    public void visitFetchBuilders(final BiConsumer<String, FetchBuilder> consumer) {
        this.fetchBuilderMap.forEach(consumer);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DynamicFetchBuilderLegacy that = (DynamicFetchBuilderLegacy)o;
        return this.tableAlias.equals(that.tableAlias) && this.ownerTableAlias.equals(that.ownerTableAlias) && this.fetchableName.equals(that.fetchableName) && Objects.equals(this.columnNames, that.columnNames) && Objects.equals(this.fetchBuilderMap, that.fetchBuilderMap) && Objects.equals(this.resultBuilderEntity, that.resultBuilderEntity);
    }
    
    @Override
    public int hashCode() {
        int result = this.tableAlias.hashCode();
        result = 31 * result + this.ownerTableAlias.hashCode();
        result = 31 * result + this.fetchableName.hashCode();
        result = 31 * result + ((this.columnNames != null) ? this.columnNames.hashCode() : 0);
        result = 31 * result + ((this.fetchBuilderMap != null) ? this.fetchBuilderMap.hashCode() : 0);
        result = 31 * result + ((this.resultBuilderEntity != null) ? this.resultBuilderEntity.hashCode() : 0);
        return result;
    }
    
    static {
        ELEMENT_PREFIX = CollectionPart.Nature.ELEMENT.getName();
        INDEX_PREFIX = CollectionPart.Nature.INDEX.getName();
    }
}
