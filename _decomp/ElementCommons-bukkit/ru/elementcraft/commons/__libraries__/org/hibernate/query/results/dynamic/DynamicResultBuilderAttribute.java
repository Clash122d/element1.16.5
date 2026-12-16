// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMappingSqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.BasicAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;

public class DynamicResultBuilderAttribute implements DynamicResultBuilder, NativeQuery.ReturnProperty
{
    private final BasicAttributeMapping attributeMapping;
    private final String columnAlias;
    private final String entityName;
    private final String attributePath;
    
    public DynamicResultBuilderAttribute(final SingularAttributeMapping attributeMapping, final String columnAlias, final String entityName, final String attributePath) {
        final boolean allowable = attributeMapping instanceof BasicAttributeMapping;
        if (!allowable) {
            throw new IllegalArgumentException(String.format(Locale.ROOT, "Specified attribute [%s.%s] must be basic: %s", entityName, attributePath, attributeMapping));
        }
        this.attributeMapping = (BasicAttributeMapping)attributeMapping;
        this.columnAlias = columnAlias;
        this.entityName = entityName;
        this.attributePath = attributePath;
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.attributeMapping.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public NativeQuery.ReturnProperty addColumnAlias(final String columnAlias) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public DynamicResultBuilderAttribute cacheKeyInstance() {
        return this;
    }
    
    @Override
    public DomainResult<?> buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl domainResultCreationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final SqlSelection sqlSelection = domainResultCreationStateImpl.resolveSqlSelection(domainResultCreationStateImpl.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(this.columnAlias), processingState -> {
            final int jdbcPosition = jdbcResultsMetadata.resolveColumnPosition(this.columnAlias);
            final int valuesArrayPosition = ResultsHelper.jdbcPositionToValuesArrayPosition(jdbcPosition);
            return new ResultSetMappingSqlSelection(valuesArrayPosition, this.attributeMapping);
        }), this.attributeMapping.getJdbcMapping().getJdbcJavaType(), null, domainResultCreationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
        return new BasicResult<Object>(sqlSelection.getValuesArrayPosition(), this.columnAlias, this.attributeMapping.getJdbcMapping(), null, false, !sqlSelection.isVirtual());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DynamicResultBuilderAttribute that = (DynamicResultBuilderAttribute)o;
        return this.attributeMapping.equals(that.attributeMapping) && this.columnAlias.equals(that.columnAlias) && this.entityName.equals(that.entityName) && this.attributePath.equals(that.attributePath);
    }
    
    @Override
    public int hashCode() {
        int result = this.attributeMapping.hashCode();
        result = 31 * result + this.columnAlias.hashCode();
        result = 31 * result + this.entityName.hashCode();
        result = 31 * result + this.attributePath.hashCode();
        return result;
    }
}
