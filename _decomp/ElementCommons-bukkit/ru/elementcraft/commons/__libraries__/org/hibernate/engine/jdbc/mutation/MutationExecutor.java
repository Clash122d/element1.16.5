// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface MutationExecutor
{
    JdbcValueBindings getJdbcValueBindings();
    
    PreparedStatementDetails getPreparedStatementDetails(final String p0);
    
    GeneratedValues execute(final Object p0, final ValuesAnalysis p1, final TableInclusionChecker p2, final OperationResultChecker p3, final SharedSessionContractImplementor p4);
    
    void release();
}
