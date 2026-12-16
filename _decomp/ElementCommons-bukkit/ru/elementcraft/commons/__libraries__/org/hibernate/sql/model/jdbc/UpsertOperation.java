// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectations;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;

public class UpsertOperation extends AbstractJdbcMutation
{
    public UpsertOperation(final TableMapping tableDetails, final MutationTarget<?> mutationTarget, final String sql, final List<? extends JdbcParameterBinder> parameterBinders) {
        super(tableDetails, mutationTarget, sql, false, Expectations.NONE, parameterBinders);
    }
    
    @Override
    public MutationType getMutationType() {
        return MutationType.UPDATE;
    }
}
