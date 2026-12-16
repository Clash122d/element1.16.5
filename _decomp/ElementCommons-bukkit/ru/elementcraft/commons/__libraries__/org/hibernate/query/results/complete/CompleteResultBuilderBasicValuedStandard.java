// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMappingSqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;

public class CompleteResultBuilderBasicValuedStandard implements CompleteResultBuilderBasicValued
{
    private final String explicitColumnName;
    private final BasicValuedMapping explicitType;
    private final JavaType<?> explicitJavaType;
    
    public CompleteResultBuilderBasicValuedStandard(final String explicitColumnName, final BasicValuedMapping explicitType, final JavaType<?> explicitJavaType) {
        assert !(!explicitType.getJdbcMapping().getJavaTypeDescriptor().getJavaTypeClass().isAssignableFrom(explicitJavaType.getJavaTypeClass()));
        this.explicitColumnName = explicitColumnName;
        this.explicitType = explicitType;
        this.explicitJavaType = explicitJavaType;
    }
    
    @Override
    public ResultBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public Class<?> getJavaType() {
        return (this.explicitJavaType == null) ? null : this.explicitJavaType.getJavaTypeClass();
    }
    
    @Override
    public BasicResult<?> buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final SessionFactoryImplementor sessionFactory = creationStateImpl.getSessionFactory();
        int jdbcPosition;
        String columnName;
        if (this.explicitColumnName != null) {
            jdbcPosition = jdbcResultsMetadata.resolveColumnPosition(this.explicitColumnName);
            columnName = this.explicitColumnName;
        }
        else {
            jdbcPosition = creationStateImpl.getNumberOfProcessedSelections() + 1;
            columnName = jdbcResultsMetadata.resolveColumnName(jdbcPosition);
        }
        final SqlSelection sqlSelection = creationStateImpl.resolveSqlSelection(creationStateImpl.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(columnName), processingState -> {
            BasicValuedMapping basicType;
            if (this.explicitType != null) {
                basicType = this.explicitType;
            }
            else {
                basicType = jdbcResultsMetadata.resolveType(jdbcPosition, this.explicitJavaType, sessionFactory);
            }
            final int valuesArrayPosition = ResultsHelper.jdbcPositionToValuesArrayPosition(jdbcPosition);
            return new ResultSetMappingSqlSelection(valuesArrayPosition, basicType);
        }), this.explicitJavaType, null, sessionFactory.getTypeConfiguration());
        final JdbcMapping jdbcMapping = sqlSelection.getExpressionType().getSingleJdbcMapping();
        return new BasicResult<Object>(sqlSelection.getValuesArrayPosition(), columnName, jdbcMapping, null, false, false);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompleteResultBuilderBasicValuedStandard that = (CompleteResultBuilderBasicValuedStandard)o;
        return Objects.equals(this.explicitColumnName, that.explicitColumnName) && Objects.equals(this.explicitType, that.explicitType) && Objects.equals(this.explicitJavaType, that.explicitJavaType);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.explicitColumnName, this.explicitType, this.explicitJavaType);
    }
}
