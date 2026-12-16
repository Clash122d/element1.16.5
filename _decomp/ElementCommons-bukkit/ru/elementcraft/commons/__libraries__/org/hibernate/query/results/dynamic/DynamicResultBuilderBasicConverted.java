// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.JpaAttributeConverterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ProvidedInstanceManagedBeanImpl;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;

public class DynamicResultBuilderBasicConverted<O, R> implements DynamicResultBuilderBasic
{
    private final String columnAlias;
    private final BasicValueConverter<O, R> basicValueConverter;
    
    public DynamicResultBuilderBasicConverted(final String columnAlias, final Class<O> domainJavaType, final Class<R> jdbcJavaType, final AttributeConverter<O, R> converter, final SessionFactoryImplementor sessionFactory) {
        final TypeConfiguration typeConfiguration = sessionFactory.getTypeConfiguration();
        final JavaTypeRegistry jtdRegistry = typeConfiguration.getJavaTypeRegistry();
        final JavaType<? extends AttributeConverter<O, R>> converterJtd = jtdRegistry.getDescriptor(converter.getClass());
        final ManagedBean<? extends AttributeConverter<O, R>> bean = new ProvidedInstanceManagedBeanImpl<AttributeConverter<O, R>>((AttributeConverter<O, R>)converter);
        this.columnAlias = columnAlias;
        this.basicValueConverter = new JpaAttributeConverterImpl<O, R>(bean, converterJtd, jtdRegistry.getDescriptor(domainJavaType), jtdRegistry.getDescriptor(jdbcJavaType));
    }
    
    public DynamicResultBuilderBasicConverted(final String columnAlias, final Class<O> domainJavaType, final Class<R> jdbcJavaType, final Class<? extends AttributeConverter<O, R>> converterJavaType, final SessionFactoryImplementor sessionFactory) {
        final ManagedBeanRegistry beans = sessionFactory.getServiceRegistry().requireService(ManagedBeanRegistry.class);
        final TypeConfiguration typeConfiguration = sessionFactory.getTypeConfiguration();
        final JavaTypeRegistry jtdRegistry = typeConfiguration.getJavaTypeRegistry();
        final JavaType<? extends AttributeConverter<O, R>> converterJtd = jtdRegistry.getDescriptor(converterJavaType);
        final ManagedBean<? extends AttributeConverter<O, R>> bean = beans.getBean(converterJavaType);
        this.columnAlias = columnAlias;
        this.basicValueConverter = new JpaAttributeConverterImpl<O, R>(bean, converterJtd, jtdRegistry.getDescriptor(domainJavaType), jtdRegistry.getDescriptor(jdbcJavaType));
    }
    
    @Override
    public Class<?> getJavaType() {
        return this.basicValueConverter.getDomainJavaType().getJavaTypeClass();
    }
    
    @Override
    public DynamicResultBuilderBasicConverted cacheKeyInstance() {
        return this;
    }
    
    @Override
    public BasicResult<?> buildResult(final JdbcValuesMetadata jdbcResultsMetadata, final int resultPosition, final BiFunction<String, String, DynamicFetchBuilderLegacy> legacyFetchResolver, final DomainResultCreationState domainResultCreationState) {
        final TypeConfiguration typeConfiguration = domainResultCreationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration();
        final SqlExpressionResolver sqlExpressionResolver = domainResultCreationState.getSqlAstCreationState().getSqlExpressionResolver();
        String columnName;
        if (this.columnAlias != null) {
            columnName = this.columnAlias;
        }
        else {
            columnName = jdbcResultsMetadata.resolveColumnName(resultPosition + 1);
        }
        final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection(sqlExpressionResolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(columnName), state -> {
            int jdbcPosition;
            if (this.columnAlias != null) {
                jdbcPosition = jdbcResultsMetadata.resolveColumnPosition(this.columnAlias);
            }
            else {
                jdbcPosition = resultPosition + 1;
            }
            final BasicType<?> basicType = jdbcResultsMetadata.resolveType(jdbcPosition, (JavaType<?>)this.basicValueConverter.getRelationalJavaType(), domainResultCreationState.getSqlAstCreationState().getCreationContext().getSessionFactory());
            final int valuesArrayPosition = ResultsHelper.jdbcPositionToValuesArrayPosition(jdbcPosition);
            return new ResultSetMappingSqlSelection(valuesArrayPosition, (BasicValuedMapping)basicType);
        }), this.basicValueConverter.getRelationalJavaType(), null, typeConfiguration);
        return new BasicResult<Object>(sqlSelection.getValuesArrayPosition(), this.columnAlias, this.basicValueConverter.getDomainJavaType(), this.basicValueConverter, null, false, false);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DynamicResultBuilderBasicConverted<?, ?> that = (DynamicResultBuilderBasicConverted<?, ?>)o;
        return Objects.equals(this.columnAlias, that.columnAlias) && this.basicValueConverter.equals(that.basicValueConverter);
    }
    
    @Override
    public int hashCode() {
        int result = (this.columnAlias != null) ? this.columnAlias.hashCode() : 0;
        result = 31 * result + this.basicValueConverter.hashCode();
        return result;
    }
}
