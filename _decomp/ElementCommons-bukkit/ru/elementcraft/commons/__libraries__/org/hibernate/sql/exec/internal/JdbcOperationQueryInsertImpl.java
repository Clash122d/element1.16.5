// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;

public class JdbcOperationQueryInsertImpl extends AbstractJdbcOperationQueryInsert implements JdbcOperationQueryMutation
{
    public JdbcOperationQueryInsertImpl(final String sql, final List<JdbcParameterBinder> parameterBinders, final Set<String> affectedTableNames) {
        super(sql, parameterBinders, affectedTableNames, (String)null);
    }
    
    public JdbcOperationQueryInsertImpl(final String sql, final List<JdbcParameterBinder> parameterBinders, final Set<String> affectedTableNames, final String uniqueConstraintNameThatMayFail) {
        super(sql, parameterBinders, affectedTableNames, uniqueConstraintNameThatMayFail);
    }
}
