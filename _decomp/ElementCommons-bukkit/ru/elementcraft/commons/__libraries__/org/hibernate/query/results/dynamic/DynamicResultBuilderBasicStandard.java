// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMappingSqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;

public class DynamicResultBuilderBasicStandard implements DynamicResultBuilderBasic
{
    private final String columnName;
    private final int columnPosition;
    private final String resultAlias;
    private final BasicType<?> explicitType;
    private final JavaType<?> explicitJavaType;
    
    public DynamicResultBuilderBasicStandard(final String columnName, final String resultAlias) {
        assert columnName != null;
        this.columnName = columnName;
        this.columnPosition = 0;
        this.resultAlias = ((resultAlias != null) ? resultAlias : columnName);
        this.explicitType = null;
        this.explicitJavaType = null;
    }
    
    public DynamicResultBuilderBasicStandard(final int columnPosition) {
        assert columnPosition > 0;
        this.columnName = "c" + columnPosition;
        this.columnPosition = columnPosition;
        this.resultAlias = this.columnName;
        this.explicitType = null;
        this.explicitJavaType = null;
    }
    
    public DynamicResultBuilderBasicStandard(final String columnName, final String resultAlias, final JavaType<?> explicitJavaType) {
        assert columnName != null;
        this.columnName = columnName;
        this.columnPosition = 0;
        this.resultAlias = ((resultAlias != null) ? resultAlias : columnName);
        assert explicitJavaType != null;
        this.explicitJavaType = explicitJavaType;
        this.explicitType = null;
    }
    
    public DynamicResultBuilderBasicStandard(final String columnName, final String resultAlias, final BasicType<?> explicitType) {
        assert columnName != null;
        this.columnName = columnName;
        this.columnPosition = 0;
        this.resultAlias = ((resultAlias != null) ? resultAlias : columnName);
        assert explicitType != null;
        this.explicitType = explicitType;
        this.explicitJavaType = null;
    }
    
    public DynamicResultBuilderBasicStandard(final int columnPosition, final BasicType<?> explicitType) {
        assert columnPosition > 0;
        this.columnName = "c" + columnPosition;
        this.columnPosition = columnPosition;
        this.resultAlias = this.columnName;
        assert explicitType != null;
        this.explicitType = explicitType;
        this.explicitJavaType = null;
    }
    
    @Override
    public Class<?> getJavaType() {
        if (this.explicitJavaType != null) {
            return this.explicitJavaType.getJavaTypeClass();
        }
        if (this.explicitType != null) {
            return this.explicitType.getJavaType();
        }
        return null;
    }
    
    public String getColumnName() {
        return this.columnName;
    }
    
    @Override
    public DynamicResultBuilderBasicStandard cacheKeyInstance() {
        return this;
    }
    
    @Override
    public BasicResult<?> buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final SessionFactoryImplementor sessionFactory = domainResultCreationState.getSqlAstCreationState().getCreationContext().getSessionFactory();
        final SqlExpressionResolver sqlExpressionResolver = domainResultCreationState.getSqlAstCreationState().getSqlExpressionResolver();
        final Expression expression = sqlExpressionResolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(this.columnName), state -> {
            int jdbcPosition;
            if (this.columnPosition > 0) {
                jdbcPosition = this.columnPosition;
            }
            else {
                jdbcPosition = jdbcResultsMetadata.resolveColumnPosition(this.columnName);
            }
            final int valuesArrayPosition = ResultsHelper.jdbcPositionToValuesArrayPosition(jdbcPosition);
            BasicType<?> basicType;
            if (this.explicitType != null) {
                basicType = this.explicitType;
            }
            else {
                basicType = jdbcResultsMetadata.resolveType(jdbcPosition, this.explicitJavaType, sessionFactory);
            }
            return new ResultSetMappingSqlSelection(valuesArrayPosition, (BasicValuedMapping)basicType);
        });
        JavaType<?> javaType;
        JavaType<?> jdbcJavaType;
        BasicValueConverter<?, ?> converter;
        if (this.explicitJavaType != null) {
            javaType = this.explicitJavaType;
            jdbcJavaType = this.explicitJavaType;
            converter = null;
        }
        else {
            final JdbcMapping jdbcMapping = expression.getExpressionType().getSingleJdbcMapping();
            javaType = jdbcMapping.getMappedJavaType();
            jdbcJavaType = jdbcMapping.getJdbcJavaType();
            converter = jdbcMapping.getValueConverter();
        }
        final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection(expression, jdbcJavaType, null, sessionFactory.getTypeConfiguration());
        assert javaType != null;
        return new BasicResult<Object>(sqlSelection.getValuesArrayPosition(), this.resultAlias, javaType, converter, null, false, false);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DynamicResultBuilderBasicStandard that = (DynamicResultBuilderBasicStandard)o;
        return this.columnPosition == that.columnPosition && this.columnName.equals(that.columnName) && this.resultAlias.equals(that.resultAlias) && Objects.equals(this.explicitType, that.explicitType) && Objects.equals(this.explicitJavaType, that.explicitJavaType);
    }
    
    @Override
    public int hashCode() {
        int result = this.columnName.hashCode();
        result = 31 * result + this.columnPosition;
        result = 31 * result + this.resultAlias.hashCode();
        result = 31 * result + ((this.explicitType != null) ? this.explicitType.hashCode() : 0);
        result = 31 * result + ((this.explicitJavaType != null) ? this.explicitJavaType.hashCode() : 0);
        return result;
    }
}
