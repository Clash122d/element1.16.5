// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.Output;
import java.util.List;
import java.sql.ResultSet;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ParameterMisuseException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.spi.ResultContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallRefCursorExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.procedure.ProcedureParameter;
import java.util.Map;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.ProcedureOutputs;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.internal.OutputsImpl;

public class ProcedureOutputsImpl extends OutputsImpl implements ProcedureOutputs
{
    private final ProcedureCallImpl<?> procedureCall;
    private final CallableStatement callableStatement;
    private final Map<ProcedureParameter<?>, JdbcCallParameterRegistration> parameterRegistrations;
    private final JdbcCallRefCursorExtractor[] refCursorParameters;
    private int refCursorParamIndex;
    
    ProcedureOutputsImpl(final ProcedureCallImpl<?> procedureCall, final Map<ProcedureParameter<?>, JdbcCallParameterRegistration> parameterRegistrations, final JdbcCallRefCursorExtractor[] refCursorParameters, final CallableStatement callableStatement, final String sql) {
        super(procedureCall, callableStatement, sql);
        this.procedureCall = procedureCall;
        this.callableStatement = callableStatement;
        this.parameterRegistrations = parameterRegistrations;
        this.refCursorParameters = refCursorParameters;
        this.executeStatement();
    }
    
    @Override
    public <T> T getOutputParameterValue(final ProcedureParameter<T> parameter) {
        if (parameter.getMode() == ParameterMode.IN) {
            throw new ParameterMisuseException("IN parameter not valid for output extraction");
        }
        final JdbcCallParameterRegistration registration = this.parameterRegistrations.get(parameter);
        if (registration == null) {
            throw new IllegalArgumentException("Parameter [" + parameter + "] is not registered with this procedure call");
        }
        try {
            if (registration.getParameterMode() == ParameterMode.REF_CURSOR) {
                return (T)registration.getRefCursorExtractor().extractResultSet(this.callableStatement, this.procedureCall.getSession());
            }
            return (T)registration.getParameterExtractor().extractValue(this.callableStatement, parameter.getPosition() == null, this.procedureCall.getSession());
        }
        catch (final Exception e) {
            throw new ExecutionException("Error extracting procedure output parameter value [" + parameter, (Throwable)e);
        }
    }
    
    @Override
    public Object getOutputParameterValue(final String name) {
        return this.getOutputParameterValue(this.procedureCall.getParameterMetadata().getQueryParameter(name));
    }
    
    @Override
    public Object getOutputParameterValue(final int position) {
        return this.getOutputParameterValue(this.procedureCall.getParameterMetadata().getQueryParameter(position));
    }
    
    @Override
    protected CurrentReturnState buildCurrentReturnState(final boolean isResultSet, final int updateCount) {
        return new ProcedureCurrentReturnState(isResultSet, updateCount, this.refCursorParamIndex);
    }
    
    @Override
    public void release() {
        super.release();
        this.getResultContext().getSession().getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(this.callableStatement);
    }
    
    protected class ProcedureCurrentReturnState extends CurrentReturnState
    {
        private final int refCursorParamIndex;
        
        private ProcedureCurrentReturnState(final boolean isResultSet, final int updateCount, final int refCursorParamIndex) {
            super(isResultSet, updateCount);
            this.refCursorParamIndex = refCursorParamIndex;
        }
        
        @Override
        public boolean indicatesMoreOutputs() {
            return super.indicatesMoreOutputs() || ProcedureOutputsImpl.this.refCursorParamIndex < ProcedureOutputsImpl.this.refCursorParameters.length;
        }
        
        @Override
        protected boolean hasExtendedReturns() {
            return this.refCursorParamIndex < ProcedureOutputsImpl.this.refCursorParameters.length;
        }
        
        @Override
        protected Output buildExtendedReturn() {
            final JdbcCallRefCursorExtractor refCursorParam = ProcedureOutputsImpl.this.refCursorParameters[ProcedureOutputsImpl.this.refCursorParamIndex++];
            final ResultSet resultSet = refCursorParam.extractResultSet(ProcedureOutputsImpl.this.callableStatement, ProcedureOutputsImpl.this.procedureCall.getSession());
            return this.buildResultSetOutput(() -> OutputsImpl.this.extractResults(resultSet));
        }
        
        @Override
        protected boolean hasFunctionReturns() {
            return ProcedureOutputsImpl.this.parameterRegistrations.get(ProcedureOutputsImpl.this.procedureCall.getFunctionReturn()) != null;
        }
        
        @Override
        protected Output buildFunctionReturn() {
            final Object result = ProcedureOutputsImpl.this.parameterRegistrations.get(ProcedureOutputsImpl.this.procedureCall.getFunctionReturn()).getParameterExtractor().extractValue(ProcedureOutputsImpl.this.callableStatement, false, ProcedureOutputsImpl.this.procedureCall.getSession());
            final List<Object> results = new ArrayList<Object>(1);
            results.add(result);
            return this.buildResultSetOutput(() -> results);
        }
    }
}
