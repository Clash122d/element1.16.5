// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.EmbeddableValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;

public class DynamicFetchBuilderStandard implements DynamicFetchBuilder, NativeQuery.ReturnProperty
{
    private final String fetchableName;
    private final List<String> columnNames;
    
    public DynamicFetchBuilderStandard(final String fetchableName) {
        this.fetchableName = fetchableName;
        this.columnNames = new ArrayList<String>();
    }
    
    private DynamicFetchBuilderStandard(final String fetchableName, final List<String> columnNames) {
        this.fetchableName = fetchableName;
        this.columnNames = columnNames;
    }
    
    @Override
    public DynamicFetchBuilderStandard cacheKeyInstance() {
        return new DynamicFetchBuilderStandard(this.fetchableName, List.copyOf((Collection<? extends String>)this.columnNames));
    }
    
    public DynamicFetchBuilderStandard cacheKeyInstance(final DynamicFetchBuilderContainer container) {
        return new DynamicFetchBuilderStandard(this.fetchableName, List.copyOf((Collection<? extends String>)this.columnNames));
    }
    
    @Override
    public Fetch buildFetch(final FetchParent parent, final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final TableGroup ownerTableGroup = creationStateImpl.getFromClauseAccess().getTableGroup(parent.getNavigablePath());
        final Fetchable attributeMapping = (Fetchable)parent.getReferencedMappingContainer().findSubPart(this.fetchableName, null);
        final SqlExpressionResolver sqlExpressionResolver = domainResultCreationState.getSqlAstCreationState().getSqlExpressionResolver();
        final BasicValuedModelPart basicPart = attributeMapping.asBasicValuedModelPart();
        if (basicPart != null) {
            attributeMapping.forEachSelectable(this.getSelectableConsumer(fetchPath, jdbcResultsMetadata, domainResultCreationState, creationStateImpl, ownerTableGroup, sqlExpressionResolver, basicPart));
            return parent.generateFetchableFetch(attributeMapping, fetchPath, FetchTiming.IMMEDIATE, true, null, creationStateImpl);
        }
        if (attributeMapping instanceof EmbeddableValuedFetchable) {
            attributeMapping.forEachSelectable(this.getSelectableConsumer(fetchPath, jdbcResultsMetadata, domainResultCreationState, creationStateImpl, ownerTableGroup, sqlExpressionResolver, (ValuedModelPart)attributeMapping));
            return parent.generateFetchableFetch(attributeMapping, fetchPath, FetchTiming.IMMEDIATE, false, null, creationStateImpl);
        }
        if (attributeMapping instanceof ToOneAttributeMapping) {
            final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)attributeMapping;
            toOneAttributeMapping.getForeignKeyDescriptor().getPart(toOneAttributeMapping.getSideNature()).forEachSelectable(this.getSelectableConsumer(fetchPath, jdbcResultsMetadata, domainResultCreationState, creationStateImpl, ownerTableGroup, sqlExpressionResolver, toOneAttributeMapping.getForeignKeyDescriptor()));
            return parent.generateFetchableFetch(attributeMapping, fetchPath, attributeMapping.getMappedFetchOptions().getTiming(), false, null, creationStateImpl);
        }
        assert attributeMapping instanceof PluralAttributeMapping;
        final PluralAttributeMapping pluralAttributeMapping = (PluralAttributeMapping)attributeMapping;
        pluralAttributeMapping.getKeyDescriptor().visitTargetSelectables(this.getSelectableConsumer(fetchPath, jdbcResultsMetadata, domainResultCreationState, creationStateImpl, ownerTableGroup, sqlExpressionResolver, pluralAttributeMapping.getKeyDescriptor()));
        return parent.generateFetchableFetch(attributeMapping, fetchPath, attributeMapping.getMappedFetchOptions().getTiming(), false, null, creationStateImpl);
    }
    
    private SelectableConsumer getSelectableConsumer(final NavigablePath fetchPath, final JdbcValuesMetadata jdbcResultsMetadata, final DomainResultCreationState domainResultCreationState, final DomainResultCreationStateImpl creationStateImpl, final TableGroup ownerTableGroup, final SqlExpressionResolver sqlExpressionResolver, final ValuedModelPart valuedModelPart) {
        return (selectionIndex, selectableMapping) -> {
            final TableReference tableReference = ownerTableGroup.resolveTableReference(fetchPath, valuedModelPart, selectableMapping.getContainingTableExpression());
            final String columnAlias = this.columnNames.get(selectionIndex);
            sqlExpressionResolver.resolveSqlSelection(ResultsHelper.resolveSqlExpression(creationStateImpl, jdbcResultsMetadata, tableReference, selectableMapping, columnAlias), selectableMapping.getJdbcMapping().getJdbcJavaType(), null, domainResultCreationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
        };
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
    public int hashCode() {
        int result = this.fetchableName.hashCode();
        result = 31 * result + this.columnNames.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DynamicFetchBuilderStandard that = (DynamicFetchBuilderStandard)o;
        return this.fetchableName.equals(that.fetchableName) && this.columnNames.equals(that.columnNames);
    }
}
