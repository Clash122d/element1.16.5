// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.OutputableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ProcedureParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.FunctionReturnImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.AbstractPostgreSQLStructJdbcType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcCallImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryCall;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureCallImplementor;

public class PostgreSQLCallableStatementSupport extends AbstractStandardCallableStatementSupport
{
    public static final PostgreSQLCallableStatementSupport INSTANCE;
    public static final PostgreSQLCallableStatementSupport V10_INSTANCE;
    private final boolean supportsProcedures;
    
    private PostgreSQLCallableStatementSupport(final boolean supportsProcedures) {
        this.supportsProcedures = supportsProcedures;
    }
    
    @Override
    public JdbcOperationQueryCall interpretCall(final ProcedureCallImplementor<?> procedureCall) {
        final String procedureName = procedureCall.getProcedureName();
        final FunctionReturnImplementor<?> functionReturn = procedureCall.getFunctionReturn();
        final ProcedureParameterMetadataImplementor parameterMetadata = procedureCall.getParameterMetadata();
        final boolean firstParamIsRefCursor = parameterMetadata.getParameterCount() != 0 && isFirstParameterModeRefCursor(parameterMetadata);
        final List<? extends ProcedureParameterImplementor<?>> registrations = parameterMetadata.getRegistrationsAsList();
        int paramStringSizeEstimate;
        if (functionReturn == null && parameterMetadata.hasNamedParameters()) {
            paramStringSizeEstimate = registrations.size() * 10;
        }
        else {
            paramStringSizeEstimate = registrations.size() * 2;
        }
        final JdbcCallImpl.Builder builder = new JdbcCallImpl.Builder();
        CallMode callMode;
        int startIndex;
        int jdbcParameterOffset;
        if (functionReturn != null) {
            if (functionReturn.getJdbcTypeCode() == 2012) {
                if (firstParamIsRefCursor) {
                    if (parameterMetadata.hasNamedParameters()) {
                        throw new HibernateException("Cannot mix named parameters and REF_CURSOR parameter on PostgreSQL");
                    }
                    callMode = CallMode.CALL_RETURN;
                    startIndex = 1;
                    jdbcParameterOffset = 1;
                    builder.addParameterRegistration(((ProcedureParameterImplementor)registrations.get(0)).toJdbcParameterRegistration(1, procedureCall));
                }
                else {
                    callMode = CallMode.TABLE_FUNCTION;
                    startIndex = 0;
                    jdbcParameterOffset = 1;
                }
            }
            else {
                callMode = CallMode.FUNCTION;
                startIndex = 0;
                jdbcParameterOffset = 1;
            }
        }
        else if (this.supportsProcedures) {
            jdbcParameterOffset = 1;
            startIndex = 0;
            callMode = CallMode.NATIVE_CALL;
        }
        else if (firstParamIsRefCursor) {
            if (parameterMetadata.hasNamedParameters()) {
                throw new HibernateException("Cannot mix named parameters and REF_CURSOR parameter on PostgreSQL");
            }
            jdbcParameterOffset = 1;
            startIndex = 1;
            callMode = CallMode.CALL_RETURN;
            builder.addParameterRegistration(((ProcedureParameterImplementor)registrations.get(0)).toJdbcParameterRegistration(1, procedureCall));
        }
        else {
            jdbcParameterOffset = 1;
            startIndex = 0;
            callMode = CallMode.CALL;
        }
        final StringBuilder buffer = new StringBuilder(callMode.start.length() + callMode.end.length() + procedureName.length() + paramStringSizeEstimate).append(callMode.start);
        buffer.append(procedureName);
        if (startIndex == registrations.size()) {
            buffer.append('(');
        }
        else {
            char sep = '(';
            for (int i = startIndex; i < registrations.size(); ++i) {
                final ProcedureParameterImplementor<?> parameter = (ProcedureParameterImplementor<?>)registrations.get(i);
                if (!this.supportsProcedures && parameter.getMode() == ParameterMode.REF_CURSOR) {
                    throw new HibernateException("PostgreSQL supports only one REF_CURSOR parameter, but multiple were registered");
                }
                buffer.append(sep);
                final JdbcCallParameterRegistration registration = parameter.toJdbcParameterRegistration(i + jdbcParameterOffset, procedureCall);
                final OutputableType<?> type = registration.getParameterType();
                if (parameter.getName() != null) {
                    buffer.append(parameter.getName()).append(" => ");
                }
                String castType;
                if (type != null && type.getJdbcType() instanceof AbstractPostgreSQLStructJdbcType) {
                    castType = ((AbstractPostgreSQLStructJdbcType)type.getJdbcType()).getStructTypeName();
                    buffer.append("cast(");
                }
                else {
                    castType = null;
                }
                buffer.append("?");
                if (castType != null) {
                    buffer.append(" as ").append(castType).append(')');
                }
                sep = ',';
                builder.addParameterRegistration(registration);
            }
        }
        buffer.append(callMode.end);
        builder.setCallableName(buffer.toString());
        return builder.buildJdbcCall();
    }
    
    private static boolean isFirstParameterModeRefCursor(final ProcedureParameterMetadataImplementor parameterMetadata) {
        return ((ProcedureParameterImplementor)parameterMetadata.getRegistrationsAsList().get(0)).getMode() == ParameterMode.REF_CURSOR;
    }
    
    static {
        INSTANCE = new PostgreSQLCallableStatementSupport(true);
        V10_INSTANCE = new PostgreSQLCallableStatementSupport(false);
    }
    
    enum CallMode
    {
        TABLE_FUNCTION("select * from ", ")"), 
        FUNCTION("select ", ")"), 
        NATIVE_CALL("call ", ")"), 
        CALL_RETURN("{?=call ", ")}"), 
        CALL("{call ", ")}");
        
        private final String start;
        private final String end;
        
        private CallMode(final String start, final String end) {
            this.start = start;
            this.end = end;
        }
    }
}
