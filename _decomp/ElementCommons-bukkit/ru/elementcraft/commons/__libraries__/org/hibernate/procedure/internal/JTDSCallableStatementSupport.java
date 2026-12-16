// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ProcedureParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.FunctionReturnImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureCallImplementor;

public class JTDSCallableStatementSupport extends AbstractStandardCallableStatementSupport
{
    public static final JTDSCallableStatementSupport INSTANCE;
    
    @Override
    public JdbcOperationQueryCall interpretCall(final ProcedureCallImplementor<?> procedureCall) {
        final String procedureName = procedureCall.getProcedureName();
        final FunctionReturnImplementor<?> functionReturn = procedureCall.getFunctionReturn();
        final ProcedureParameterMetadataImplementor parameterMetadata = procedureCall.getParameterMetadata();
        final List<? extends ProcedureParameterImplementor<?>> registrations = parameterMetadata.getRegistrationsAsList();
        int paramStringSizeEstimate;
        if (functionReturn == null && parameterMetadata.hasNamedParameters()) {
            paramStringSizeEstimate = registrations.size() * 12;
        }
        else {
            paramStringSizeEstimate = registrations.size() * 2;
        }
        final JdbcCallImpl.Builder builder = new JdbcCallImpl.Builder();
        if (functionReturn != null) {
            throw new QueryException("The jTDS driver does not support calling functions through the JDBC CallableStatement API");
        }
        final int offset = 1;
        final StringBuilder buffer = new StringBuilder(9 + procedureName.length() + paramStringSizeEstimate).append("{call ");
        buffer.append(procedureName);
        if (registrations.isEmpty()) {
            buffer.append('(');
        }
        else {
            char sep = '(';
            for (int i = 0; i < registrations.size(); ++i) {
                final ProcedureParameterImplementor<?> parameter = (ProcedureParameterImplementor<?>)registrations.get(i);
                if (parameter.getMode() == ParameterMode.REF_CURSOR) {
                    throw new QueryException("Dialect [" + procedureCall.getSession().getJdbcServices().getJdbcEnvironment().getDialect().getClass().getName() + "] not known to support REF_CURSOR parameters");
                }
                buffer.append(sep);
                final JdbcCallParameterRegistration registration = parameter.toJdbcParameterRegistration(i + offset, procedureCall);
                if (parameter.getName() != null) {
                    buffer.append('@').append(parameter.getName()).append("=?");
                }
                else {
                    buffer.append("?");
                }
                sep = ',';
                builder.addParameterRegistration(registration);
            }
        }
        buffer.append(")}");
        builder.setCallableName(buffer.toString());
        return builder.buildJdbcCall();
    }
    
    static {
        INSTANCE = new JTDSCallableStatementSupport();
    }
}
