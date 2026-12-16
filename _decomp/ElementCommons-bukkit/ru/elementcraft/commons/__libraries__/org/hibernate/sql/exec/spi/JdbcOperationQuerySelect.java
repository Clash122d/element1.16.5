// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.Limit;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import java.util.Map;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterJdbcParameter;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;

public class JdbcOperationQuerySelect extends AbstractJdbcOperationQuery
{
    private final JdbcValuesMappingProducer jdbcValuesMappingProducer;
    private final int rowsToSkip;
    private final int maxRows;
    private final JdbcParameter offsetParameter;
    private final JdbcParameter limitParameter;
    private final JdbcLockStrategy jdbcLockStrategy;
    
    @Deprecated
    public JdbcOperationQuerySelect(final String sql, final List<JdbcParameterBinder> parameterBinders, final JdbcValuesMappingProducer jdbcValuesMappingProducer, final Set<String> affectedTableNames, final Set<FilterJdbcParameter> filterJdbcParameters) {
        this(sql, parameterBinders, jdbcValuesMappingProducer, affectedTableNames);
    }
    
    public JdbcOperationQuerySelect(final String sql, final List<JdbcParameterBinder> parameterBinders, final JdbcValuesMappingProducer jdbcValuesMappingProducer, final Set<String> affectedTableNames) {
        this(sql, parameterBinders, jdbcValuesMappingProducer, affectedTableNames, null, 0, Integer.MAX_VALUE, Collections.emptyMap(), JdbcLockStrategy.AUTO, null, null);
    }
    
    @Deprecated
    public JdbcOperationQuerySelect(final String sql, final List<JdbcParameterBinder> parameterBinders, final JdbcValuesMappingProducer jdbcValuesMappingProducer, final Set<String> affectedTableNames, final Set<FilterJdbcParameter> filterJdbcParameters, final int rowsToSkip, final int maxRows, final Map<JdbcParameter, JdbcParameterBinding> appliedParameters, final JdbcLockStrategy jdbcLockStrategy, final JdbcParameter offsetParameter, final JdbcParameter limitParameter) {
        this(sql, parameterBinders, jdbcValuesMappingProducer, affectedTableNames, rowsToSkip, maxRows, appliedParameters, jdbcLockStrategy, offsetParameter, limitParameter);
    }
    
    public JdbcOperationQuerySelect(final String sql, final List<JdbcParameterBinder> parameterBinders, final JdbcValuesMappingProducer jdbcValuesMappingProducer, final Set<String> affectedTableNames, final int rowsToSkip, final int maxRows, final Map<JdbcParameter, JdbcParameterBinding> appliedParameters, final JdbcLockStrategy jdbcLockStrategy, final JdbcParameter offsetParameter, final JdbcParameter limitParameter) {
        super(sql, parameterBinders, affectedTableNames, appliedParameters);
        this.jdbcValuesMappingProducer = jdbcValuesMappingProducer;
        this.rowsToSkip = rowsToSkip;
        this.maxRows = maxRows;
        this.jdbcLockStrategy = jdbcLockStrategy;
        this.offsetParameter = offsetParameter;
        this.limitParameter = limitParameter;
    }
    
    public JdbcValuesMappingProducer getJdbcValuesMappingProducer() {
        return this.jdbcValuesMappingProducer;
    }
    
    public int getRowsToSkip() {
        return this.rowsToSkip;
    }
    
    public int getMaxRows() {
        return this.maxRows;
    }
    
    public boolean usesLimitParameters() {
        return this.offsetParameter != null || this.limitParameter != null;
    }
    
    public JdbcParameter getOffsetParameter() {
        return this.offsetParameter;
    }
    
    public JdbcParameter getLimitParameter() {
        return this.limitParameter;
    }
    
    public JdbcLockStrategy getLockStrategy() {
        return this.jdbcLockStrategy;
    }
    
    @Override
    public boolean isCompatibleWith(final JdbcParameterBindings jdbcParameterBindings, final QueryOptions queryOptions) {
        if (!this.appliedParameters.isEmpty()) {
            if (jdbcParameterBindings == null) {
                return false;
            }
            for (final Map.Entry<JdbcParameter, JdbcParameterBinding> entry : this.appliedParameters.entrySet()) {
                final JdbcParameter parameter = entry.getKey();
                final JdbcParameterBinding appliedBinding = entry.getValue();
                if (appliedBinding == null) {
                    if (parameter == this.offsetParameter) {
                        if (queryOptions.getLimit() == null || queryOptions.getLimit().getFirstRowJpa() == 0) {
                            return false;
                        }
                    }
                    else if (parameter == this.limitParameter) {
                        if (queryOptions.getLimit() == null || queryOptions.getLimit().getMaxRowsJpa() == Integer.MAX_VALUE) {
                            return false;
                        }
                    }
                    else if (jdbcParameterBindings.getBinding(parameter) == null) {
                        return false;
                    }
                }
                if (parameter != this.offsetParameter && parameter != this.limitParameter) {
                    final JdbcParameterBinding binding = jdbcParameterBindings.getBinding(parameter);
                    if (binding == null || !appliedBinding.getBindType().getJavaTypeDescriptor().areEqual(binding.getBindValue(), appliedBinding.getBindValue())) {
                        return false;
                    }
                    continue;
                }
            }
        }
        final Limit limit = queryOptions.getLimit();
        return (this.offsetParameter != null || this.limitParameter != null || limit == null || limit.isEmpty()) && this.isCompatible(this.offsetParameter, (limit == null) ? null : limit.getFirstRow(), 0) && this.isCompatible(this.limitParameter, (limit == null) ? null : limit.getMaxRows(), Integer.MAX_VALUE);
    }
    
    private boolean isCompatible(final JdbcParameter parameter, final Integer requestedValue, final int defaultValue) {
        if (parameter == null) {
            return requestedValue == null;
        }
        final JdbcParameterBinding jdbcParameterBinding = this.appliedParameters.get(parameter);
        if (jdbcParameterBinding == null) {
            return requestedValue != null;
        }
        int value;
        if (requestedValue == null) {
            value = defaultValue;
        }
        else {
            value = requestedValue;
        }
        return value == (int)jdbcParameterBinding.getBindValue();
    }
}
