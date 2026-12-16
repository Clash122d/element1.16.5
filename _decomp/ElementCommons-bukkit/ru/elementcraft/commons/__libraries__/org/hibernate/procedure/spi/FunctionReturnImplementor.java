// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallFunctionReturn;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.FunctionReturn;

public interface FunctionReturnImplementor<T> extends FunctionReturn<T>, ProcedureParameterImplementor<T>
{
    default JdbcCallParameterRegistration toJdbcParameterRegistration(final int startIndex, final ProcedureCallImplementor<?> procedureCall) {
        return this.toJdbcFunctionReturn(procedureCall.getSession());
    }
    
    JdbcCallFunctionReturn toJdbcFunctionReturn(final SharedSessionContractImplementor p0);
}
