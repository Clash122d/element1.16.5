// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ProcedureParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.FunctionReturnImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureCallImplementor;

public class SybaseCallableStatementSupport extends AbstractStandardCallableStatementSupport
{
    public static final SybaseCallableStatementSupport INSTANCE;
    private static final String FUNCTION_SYNTAX_START = "select ";
    private static final String FUNCTION_SYNTAX_END = ") from (select 1) t1(c1)";
    private static final String CALL_SYNTAX_START = "{call ";
    private static final String CALL_SYNTAX_END = ")}";
    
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
        int offset;
        StringBuilder buffer;
        if (functionReturn != null) {
            offset = 1;
            buffer = new StringBuilder("select ".length() + ") from (select 1) t1(c1)".length() + procedureName.length() + paramStringSizeEstimate).append("select ");
        }
        else {
            offset = 1;
            buffer = new StringBuilder("{call ".length() + ")}".length() + procedureName.length() + paramStringSizeEstimate).append("{call ");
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
                    throw new QueryException("Dialect [" + procedureCall.getSession().getJdbcServices().getJdbcEnvironment().getDialect().getClass().getName() + "] not known to support REF_CURSOR parameters");
                }
                buffer.append(sep);
                final JdbcCallParameterRegistration registration = parameter.toJdbcParameterRegistration(i + offset, procedureCall);
                final SharedSessionContractImplementor session = procedureCall.getSession();
                if (parameter.getName() != null && session.getJdbcServices().getExtractedMetaDataSupport().supportsNamedParameters() && session.getFactory().getSessionFactoryOptions().isPassProcedureParameterNames()) {
                    buffer.append("@").append(parameter.getName()).append(" = ?");
                }
                else {
                    buffer.append("?");
                }
                sep = ',';
                builder.addParameterRegistration(registration);
            }
        }
        if (functionReturn != null) {
            buffer.append(") from (select 1) t1(c1)");
        }
        else {
            buffer.append(")}");
        }
        builder.setCallableName(buffer.toString());
        return builder.buildJdbcCall();
    }
    
    static {
        INSTANCE = new SybaseCallableStatementSupport();
    }
}
