// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.Map;
import java.util.Set;
import java.util.List;

public class JdbcOperationQueryMutationNative implements JdbcOperationQueryMutation
{
    private final String sql;
    private final List<JdbcParameterBinder> parameterBinders;
    private final Set<String> affectedTableNames;
    
    public JdbcOperationQueryMutationNative(final String sql, final List<JdbcParameterBinder> parameterBinders, final Set<String> affectedTableNames) {
        this.sql = sql;
        this.parameterBinders = parameterBinders;
        this.affectedTableNames = affectedTableNames;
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
        return false;
    }
    
    @Override
    public Map<JdbcParameter, JdbcParameterBinding> getAppliedParameters() {
        return Collections.emptyMap();
    }
    
    @Override
    public boolean isCompatibleWith(final JdbcParameterBindings jdbcParameterBindings, final QueryOptions queryOptions) {
        return true;
    }
}
