// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;

public class JdbcDeleteMutation extends AbstractJdbcMutation
{
    private final MutationType mutationType;
    
    public JdbcDeleteMutation(final TableMapping tableDetails, final MutationTarget<?> mutationTarget, final String sql, final boolean callable, final Expectation expectation, final List<? extends JdbcParameterBinder> parameterBinders) {
        this(tableDetails, MutationType.DELETE, mutationTarget, sql, callable, expectation, parameterBinders);
    }
    
    public JdbcDeleteMutation(final TableMapping tableDetails, final MutationType mutationType, final MutationTarget<?> mutationTarget, final String sql, final boolean callable, final Expectation expectation, final List<? extends JdbcParameterBinder> parameterBinders) {
        super(tableDetails, mutationTarget, sql, callable, expectation, parameterBinders);
        this.mutationType = mutationType;
    }
    
    @Override
    public MutationType getMutationType() {
        return this.mutationType;
    }
    
    @Override
    public String toString() {
        return "JdbcDeleteMutation(" + this.getTableDetails().getTableName();
    }
}
