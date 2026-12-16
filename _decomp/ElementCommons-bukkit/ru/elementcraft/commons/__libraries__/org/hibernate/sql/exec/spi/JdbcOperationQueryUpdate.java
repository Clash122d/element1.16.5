// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterJdbcParameter;
import java.util.Set;
import java.util.List;

public class JdbcOperationQueryUpdate extends AbstractJdbcOperationQuery implements JdbcOperationQueryMutation
{
    @Deprecated
    public JdbcOperationQueryUpdate(final String sql, final List<JdbcParameterBinder> parameterBinders, final Set<String> affectedTableNames, final Set<FilterJdbcParameter> filterJdbcParameters, final Map<JdbcParameter, JdbcParameterBinding> appliedParameters) {
        this(sql, parameterBinders, affectedTableNames, appliedParameters);
    }
    
    public JdbcOperationQueryUpdate(final String sql, final List<JdbcParameterBinder> parameterBinders, final Set<String> affectedTableNames, final Map<JdbcParameter, JdbcParameterBinding> appliedParameters) {
        super(sql, parameterBinders, affectedTableNames, appliedParameters);
    }
}
