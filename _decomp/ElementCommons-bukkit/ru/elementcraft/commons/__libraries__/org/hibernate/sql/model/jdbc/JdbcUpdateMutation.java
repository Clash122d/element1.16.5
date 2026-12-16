// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;

public class JdbcUpdateMutation extends AbstractJdbcMutation
{
    public JdbcUpdateMutation(final TableMapping tableDetails, final MutationTarget<?> mutationTarget, final String sql, final boolean callable, final Expectation expectation, final List<? extends JdbcParameterBinder> parameterBinders) {
        super(tableDetails, mutationTarget, sql, callable, expectation, parameterBinders);
    }
    
    @Override
    public MutationType getMutationType() {
        return MutationType.UPDATE;
    }
    
    @Override
    public String toString() {
        return "JdbcUpdateMutation(" + this.getTableDetails().getTableName();
    }
}
