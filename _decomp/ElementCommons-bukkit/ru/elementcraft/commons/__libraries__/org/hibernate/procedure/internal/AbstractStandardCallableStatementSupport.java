// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ProcedureParameterMetadataImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.CallableStatementSupport;

public abstract class AbstractStandardCallableStatementSupport implements CallableStatementSupport
{
    @Override
    public void registerParameters(final String procedureName, final JdbcOperationQueryCall procedureCall, final CallableStatement statement, final ProcedureParameterMetadataImplementor parameterMetadata, final SharedSessionContractImplementor session) {
        if (procedureCall.getFunctionReturn() != null) {
            procedureCall.getFunctionReturn().registerParameter(statement, session);
        }
        for (final JdbcCallParameterRegistration parameterRegistration : procedureCall.getParameterRegistrations()) {
            parameterRegistration.registerParameter(statement, session);
        }
    }
}
