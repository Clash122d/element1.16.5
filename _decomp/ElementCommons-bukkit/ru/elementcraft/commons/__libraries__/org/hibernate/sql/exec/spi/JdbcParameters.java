// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;

public interface JdbcParameters
{
    void addParameter(final JdbcParameter p0);
    
    void addParameters(final Collection<JdbcParameter> p0);
    
    Set<JdbcParameter> getJdbcParameters();
    
    default void visitJdbcParameters(final Consumer<JdbcParameter> jdbcParameterAction) {
        for (final JdbcParameter jdbcParameter : this.getJdbcParameters()) {
            jdbcParameterAction.accept(jdbcParameter);
        }
    }
}
