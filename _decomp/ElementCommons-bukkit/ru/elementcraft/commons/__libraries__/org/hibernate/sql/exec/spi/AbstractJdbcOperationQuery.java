// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterJdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.Map;
import java.util.Set;
import java.util.List;

public class AbstractJdbcOperationQuery implements JdbcOperationQuery
{
    protected final String sql;
    protected final List<JdbcParameterBinder> parameterBinders;
    protected final Set<String> affectedTableNames;
    protected final Map<JdbcParameter, JdbcParameterBinding> appliedParameters;
    
    @Deprecated
    public AbstractJdbcOperationQuery(final String sql, final List<JdbcParameterBinder> parameterBinders, final Set<String> affectedTableNames, final Set<FilterJdbcParameter> filterJdbcParameters) {
        this(sql, parameterBinders, affectedTableNames);
    }
    
    public AbstractJdbcOperationQuery(final String sql, final List<JdbcParameterBinder> parameterBinders, final Set<String> affectedTableNames) {
        this(sql, parameterBinders, affectedTableNames, Collections.emptyMap());
    }
    
    @Deprecated
    public AbstractJdbcOperationQuery(final String sql, final List<JdbcParameterBinder> parameterBinders, final Set<String> affectedTableNames, final Set<FilterJdbcParameter> filterJdbcParameters, final Map<JdbcParameter, JdbcParameterBinding> appliedParameters) {
        this(sql, parameterBinders, affectedTableNames, appliedParameters);
    }
    
    public AbstractJdbcOperationQuery(final String sql, final List<JdbcParameterBinder> parameterBinders, final Set<String> affectedTableNames, final Map<JdbcParameter, JdbcParameterBinding> appliedParameters) {
        this.sql = sql;
        this.parameterBinders = parameterBinders;
        this.affectedTableNames = affectedTableNames;
        this.appliedParameters = appliedParameters;
    }
    
    @Override
    public String getSqlString() {
        return this.sql;
    }
    
    @Override
    public List<JdbcParameterBinder> getParameterBinders() {
        return this.parameterBinders;
    }
    
    @Override
    public Set<String> getAffectedTableNames() {
        return this.affectedTableNames;
    }
    
    @Override
    public boolean dependsOnParameterBindings() {
        return !this.appliedParameters.isEmpty();
    }
    
    @Override
    public Map<JdbcParameter, JdbcParameterBinding> getAppliedParameters() {
        return this.appliedParameters;
    }
    
    @Override
    public boolean isCompatibleWith(final JdbcParameterBindings jdbcParameterBindings, final QueryOptions queryOptions) {
        if (!this.appliedParameters.isEmpty()) {
            if (jdbcParameterBindings == null) {
                return false;
            }
            for (final Map.Entry<JdbcParameter, JdbcParameterBinding> entry : this.appliedParameters.entrySet()) {
                final JdbcParameterBinding binding = jdbcParameterBindings.getBinding(entry.getKey());
                final JdbcParameterBinding appliedBinding = entry.getValue();
                if (binding == null || !appliedBinding.getBindType().getJavaTypeDescriptor().areEqual(binding.getBindValue(), appliedBinding.getBindValue())) {
                    return false;
                }
            }
        }
        return true;
    }
}
