// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ProcedureParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.FunctionReturnImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureCallImplementor;

public class StandardCallableStatementSupport extends AbstractStandardCallableStatementSupport
{
    public static final StandardCallableStatementSupport NO_REF_CURSOR_INSTANCE;
    public static final StandardCallableStatementSupport REF_CURSOR_INSTANCE;
    private final boolean supportsRefCursors;
    private final boolean implicitReturn;
    
    public StandardCallableStatementSupport(final boolean supportsRefCursors) {
        this.supportsRefCursors = supportsRefCursors;
        this.implicitReturn = !supportsRefCursors;
    }
    
    @Override
    public JdbcOperationQueryCall interpretCall(final ProcedureCallImplementor<?> procedureCall) {
        final String procedureName = procedureCall.getProcedureName();
        final FunctionReturnImplementor<?> functionReturn = procedureCall.getFunctionReturn();
        final ProcedureParameterMetadataImplementor parameterMetadata = procedureCall.getParameterMetadata();
        final SharedSessionContractImplementor session = procedureCall.getSession();
        final List<? extends ProcedureParameterImplementor<?>> registrations = parameterMetadata.getRegistrationsAsList();
        int paramStringSizeEstimate;
        if (functionReturn == null && parameterMetadata.hasNamedParameters()) {
            paramStringSizeEstimate = registrations.size() * 10;
        }
        else {
            paramStringSizeEstimate = registrations.size() * 2;
        }
        final JdbcCallImpl.Builder builder = new JdbcCallImpl.Builder();
        int offset;
        StringBuilder buffer;
        if (functionReturn != null && !this.implicitReturn) {
            offset = 2;
            buffer = new StringBuilder(11 + procedureName.length() + paramStringSizeEstimate).append("{?=call ");
            builder.setFunctionReturn(functionReturn.toJdbcFunctionReturn(session));
        }
        else {
            offset = 1;
            buffer = new StringBuilder(9 + procedureName.length() + paramStringSizeEstimate).append("{call ");
        }
        buffer.append(procedureName);
        if (registrations.isEmpty()) {
            buffer.append('(');
        }
        else {
            char sep = '(';
            for (int i = 0; i < registrations.size(); ++i) {
                final ProcedureParameterImplementor<?> parameter = (ProcedureParameterImplementor<?>)registrations.get(i);
                if (parameter.getMode() == ParameterMode.REF_CURSOR) {
                    this.verifyRefCursorSupport(session.getJdbcServices().getJdbcEnvironment().getDialect());
                }
                buffer.append(sep);
                final JdbcCallParameterRegistration registration = parameter.toJdbcParameterRegistration(i + offset, procedureCall);
                if (parameter.getName() != null && session.getJdbcServices().getExtractedMetaDataSupport().supportsNamedParameters() && session.getFactory().getSessionFactoryOptions().isPassProcedureParameterNames()) {
                    this.appendNameParameter(buffer, parameter, registration);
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
    
    protected void appendNameParameter(final StringBuilder buffer, final ProcedureParameterImplementor parameter, final JdbcCallParameterRegistration registration) {
        buffer.append('?');
    }
    
    private void verifyRefCursorSupport(final Dialect dialect) {
        if (!this.supportsRefCursors) {
            throw new QueryException("Dialect [" + dialect.getClass().getName() + "] not known to support REF_CURSOR parameters");
        }
    }
    
    static {
        NO_REF_CURSOR_INSTANCE = new StandardCallableStatementSupport(false);
        REF_CURSOR_INSTANCE = new StandardCallableStatementSupport(true);
    }
}
