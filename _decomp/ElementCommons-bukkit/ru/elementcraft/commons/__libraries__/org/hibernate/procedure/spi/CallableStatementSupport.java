// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ProcedureParameterMetadataImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryCall;

public interface CallableStatementSupport
{
    JdbcOperationQueryCall interpretCall(final ProcedureCallImplementor<?> p0);
    
    void registerParameters(final String p0, final JdbcOperationQueryCall p1, final CallableStatement p2, final ProcedureParameterMetadataImplementor p3, final SharedSessionContractImplementor p4);
}
