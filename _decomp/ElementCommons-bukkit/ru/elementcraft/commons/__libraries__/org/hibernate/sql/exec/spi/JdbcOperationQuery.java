// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.Map;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterJdbcParameter;
import java.util.Set;

public interface JdbcOperationQuery extends JdbcOperation
{
    Set<String> getAffectedTableNames();
    
    @Deprecated(since = "6.2")
    default Set<FilterJdbcParameter> getFilterJdbcParameters() {
        return Collections.emptySet();
    }
    
    boolean dependsOnParameterBindings();
    
    Map<JdbcParameter, JdbcParameterBinding> getAppliedParameters();
    
    boolean isCompatibleWith(final JdbcParameterBindings p0, final QueryOptions p1);
}
