// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ProcedureParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.FunctionReturnImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureCallImplementor;

public class DB2CallableStatementSupport extends AbstractStandardCallableStatementSupport
{
    public static final DB2CallableStatementSupport INSTANCE;
    private static final String FUNCTION_SYNTAX_START = "select ";
    private static final String FUNCTION_SYNTAX_END = ") from sysibm.dual";
    private static final String TABLE_FUNCTION_SYNTAX_START = "select * from table(";
    private static final String TABLE_FUNCTION_SYNTAX_END = "))";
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
            paramStringSizeEstimate = registrations.size() * 10;
        }
        else {
            paramStringSizeEstimate = registrations.size() * 2;
        }
        final JdbcCallImpl.Builder builder = new JdbcCallImpl.Builder();
        int offset;
        StringBuilder buffer;
        if (functionReturn != null) {
            offset = 1;
            if (functionReturn.getJdbcTypeCode() == 2012) {
                buffer = new StringBuilder("select * from table(".length() + "))".length() + procedureName.length() + paramStringSizeEstimate).append("select * from table(");
            }
            else {
                buffer = new StringBuilder("select ".length() + ") from sysibm.dual".length() + procedureName.length() + paramStringSizeEstimate).append("select ");
            }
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
                buffer.append(sep);
                final JdbcCallParameterRegistration registration = parameter.toJdbcParameterRegistration(i + offset, procedureCall);
                final SharedSessionContractImplementor session = procedureCall.getSession();
                if (parameter.getName() != null && session.getJdbcServices().getExtractedMetaDataSupport().supportsNamedParameters() && session.getFactory().getSessionFactoryOptions().isPassProcedureParameterNames()) {
                    buffer.append(parameter.getName()).append(" => ?");
                }
                else {
                    buffer.append("?");
                }
                sep = ',';
                builder.addParameterRegistration(registration);
            }
        }
        if (functionReturn != null) {
            if (functionReturn.getJdbcTypeCode() == 2012) {
                buffer.append("))");
            }
            else {
                buffer.append(") from sysibm.dual");
            }
        }
        else {
            buffer.append(")}");
        }
        builder.setCallableName(buffer.toString());
        return builder.buildJdbcCall();
    }
    
    static {
        INSTANCE = new DB2CallableStatementSupport();
    }
}
