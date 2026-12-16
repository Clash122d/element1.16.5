// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CacheHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;

public abstract class AbstractJdbcParameter implements JdbcParameter, JdbcParameterBinder, MappingModelExpressible, SqlExpressible, BasicValuedMapping
{
    private final JdbcMapping jdbcMapping;
    
    public AbstractJdbcParameter(final JdbcMapping jdbcMapping) {
        this.jdbcMapping = jdbcMapping;
    }
    
    @Override
    public JdbcParameterBinder getParameterBinder() {
        return this;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
    
    @Override
    public MappingType getMappedType() {
        return this.jdbcMapping;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitParameter(this);
    }
    
    @Override
    public JdbcMapping getSingleJdbcMapping() {
        return this.jdbcMapping;
    }
    
    @Override
    public void bindParameterValue(final PreparedStatement statement, final int startPosition, final JdbcParameterBindings jdbcParamBindings, final ExecutionContext executionContext) throws SQLException {
        final JdbcParameterBinding binding = jdbcParamBindings.getBinding(this);
        if (binding == null) {
            throw new ExecutionException("JDBC parameter value not bound - " + this);
        }
        final JdbcMapping jdbcMapping = this.jdbcMapping(executionContext, binding);
        this.bindParameterValue(jdbcMapping, statement, binding.getBindValue(), startPosition, executionContext);
    }
    
    private JdbcMapping jdbcMapping(final ExecutionContext executionContext, final JdbcParameterBinding binding) {
        JdbcMapping jdbcMapping = binding.getBindType();
        if (jdbcMapping == null) {
            jdbcMapping = this.jdbcMapping;
        }
        if (jdbcMapping == null || jdbcMapping.getMappedJavaType().getJavaTypeClass() == Object.class) {
            jdbcMapping = this.guessBindType(executionContext, binding.getBindValue(), jdbcMapping);
        }
        if (jdbcMapping == null) {
            throw new ExecutionException("No JDBC mapping could be inferred for parameter - " + this);
        }
        return jdbcMapping;
    }
    
    protected void bindParameterValue(final JdbcMapping jdbcMapping, final PreparedStatement statement, final Object bindValue, final int startPosition, final ExecutionContext executionContext) throws SQLException {
        jdbcMapping.getJdbcValueBinder().bind(statement, bindValue, startPosition, executionContext.getSession());
    }
    
    private JdbcMapping guessBindType(final ExecutionContext executionContext, final Object bindValue, final JdbcMapping jdbcMapping) {
        if (bindValue == null && jdbcMapping != null) {
            return jdbcMapping;
        }
        final BindableType<?> parameterType = executionContext.getSession().getFactory().getMappingMetamodel().resolveParameterBindType(bindValue);
        if (parameterType == null && bindValue instanceof Enum) {
            return createEnumType(executionContext, bindValue.getClass());
        }
        return (parameterType instanceof JdbcMapping) ? parameterType : null;
    }
    
    private static <E extends Enum<E>> BasicType<E> createEnumType(final ExecutionContext executionContext, final Class<E> enumClass) {
        final EnumJavaType<E> enumJavaType = new EnumJavaType<E>(enumClass);
        final JdbcTypeIndicators indicators = executionContext.getSession().getTypeConfiguration().getCurrentBaseSqlTypeIndicators();
        final JdbcType jdbcType = enumJavaType.getRecommendedJdbcType(indicators);
        return indicators.getTypeConfiguration().getBasicTypeRegistry().resolve(enumJavaType, jdbcType);
    }
    
    @Override
    public MappingModelExpressible getExpressionType() {
        return this;
    }
    
    @Override
    public int getJdbcTypeCount() {
        return 1;
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.jdbcMapping);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return value;
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        CacheHelper.addBasicValueToCacheKey(cacheKey, value, this.getJdbcMapping(), session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, value, this.jdbcMapping);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, value, this.jdbcMapping);
        return this.getJdbcTypeCount();
    }
}
