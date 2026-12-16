// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.DomainResultCreationStateImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.JpaAttributeConverterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;

public class CompleteResultBuilderBasicValuedConverted<O, R> implements CompleteResultBuilderBasicValued
{
    private final String explicitColumnName;
    private final BasicValuedMapping underlyingMapping;
    private final JpaAttributeConverterImpl<O, R> valueConverter;
    
    public CompleteResultBuilderBasicValuedConverted(final String explicitColumnName, final ManagedBean<? extends AttributeConverter<O, R>> converterBean, final JavaType<? extends AttributeConverter<O, R>> converterJtd, final BasicJavaType<O> domainJavaType, final BasicValuedMapping underlyingMapping) {
        this.explicitColumnName = explicitColumnName;
        this.underlyingMapping = underlyingMapping;
        this.valueConverter = new JpaAttributeConverterImpl<O, R>(converterBean, converterJtd, domainJavaType, underlyingMapping.getJdbcMapping().getJavaTypeDescriptor());
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.valueConverter.getDomainJavaType().getJavaTypeClass();
    }
    
    @Override
    public ResultBuilder cacheKeyInstance() {
        return this;
    }
    
    @Override
    public BasicResult<?> buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final DomainResultCreationStateImpl creationStateImpl = ResultsHelper.impl(domainResultCreationState);
        final SessionFactoryImplementor sessionFactory = creationStateImpl.getSessionFactory();
        String columnName;
        if (this.explicitColumnName != null) {
            columnName = this.explicitColumnName;
        }
        else {
            columnName = jdbcResultsMetadata.resolveColumnName(creationStateImpl.getNumberOfProcessedSelections() + 1);
        }
        final SqlSelection sqlSelection = creationStateImpl.resolveSqlSelection(creationStateImpl.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(columnName), processingState -> {
            int jdbcPosition;
            if (this.explicitColumnName != null) {
                jdbcPosition = jdbcResultsMetadata.resolveColumnPosition(this.explicitColumnName);
            }
            else {
                jdbcPosition = resultPosition + 1;
            }
            final int valuesArrayPosition = ResultsHelper.jdbcPositionToValuesArrayPosition(jdbcPosition);
            return new ResultSetMappingSqlSelection(valuesArrayPosition, this.underlyingMapping);
        }), this.valueConverter.getRelationalJavaType(), null, sessionFactory.getTypeConfiguration());
        return new BasicResult<Object>(sqlSelection.getValuesArrayPosition(), columnName, this.valueConverter.getDomainJavaType(), this.valueConverter, null, false, false);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompleteResultBuilderBasicValuedConverted<?, ?> that = (CompleteResultBuilderBasicValuedConverted<?, ?>)o;
        return Objects.equals(this.explicitColumnName, that.explicitColumnName) && this.underlyingMapping.equals(that.underlyingMapping) && this.valueConverter.equals(that.valueConverter);
    }
    
    @Override
    public int hashCode() {
        int result = (this.explicitColumnName != null) ? this.explicitColumnName.hashCode() : 0;
        result = 31 * result + this.underlyingMapping.hashCode();
        result = 31 * result + this.valueConverter.hashCode();
        return result;
    }
}
