// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.result.internal;

import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.NoMoreOutputsException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowProcessingStateStandardImpl;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesSourceProcessingStateStandardImpl;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesSourceProcessingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.CachedJdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.QueryKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.ResultSetAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.JdbcValuesResultSetImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.internal.ProcedureCallImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.DirectResultSetAccess;
import java.sql.ResultSet;
import java.util.List;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.Output;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.spi.ResultContext;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.Outputs;

public class OutputsImpl implements Outputs
{
    private static final Logger log;
    private final ResultContext context;
    private final PreparedStatement jdbcStatement;
    private final SqlStatementLogger sqlStatementLogger;
    private final String sql;
    private CurrentReturnState currentReturnState;
    
    public OutputsImpl(final ResultContext context, final PreparedStatement jdbcStatement, final String sql) {
        this.context = context;
        this.jdbcStatement = jdbcStatement;
        this.sqlStatementLogger = context.getSession().getJdbcServices().getSqlStatementLogger();
        this.sql = sql;
    }
    
    protected ResultContext getResultContext() {
        return this.context;
    }
    
    protected void executeStatement() {
        long executeStartNanos = 0L;
        if (this.sqlStatementLogger.getLogSlowQuery() > 0L) {
            executeStartNanos = System.nanoTime();
        }
        final EventManager eventManager = this.context.getSession().getEventManager();
        final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
        try {
            final boolean isResultSet = this.jdbcStatement.execute();
            this.currentReturnState = this.buildCurrentReturnState(isResultSet);
        }
        catch (final SQLException e) {
            throw this.convert(e, "Error calling CallableStatement.getMoreResults");
        }
        finally {
            eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, this.sql);
            this.sqlStatementLogger.logSlowQuery(this.sql, executeStartNanos, this.context.getSession().getJdbcSessionContext());
        }
    }
    
    private CurrentReturnState buildCurrentReturnState(final boolean isResultSet) {
        int updateCount = -1;
        if (!isResultSet) {
            try {
                updateCount = this.jdbcStatement.getUpdateCount();
            }
            catch (final SQLException e) {
                throw this.convert(e, "Error calling CallableStatement.getUpdateCount");
            }
        }
        return this.buildCurrentReturnState(isResultSet, updateCount);
    }
    
    protected CurrentReturnState buildCurrentReturnState(final boolean isResultSet, final int updateCount) {
        return new CurrentReturnState(isResultSet, updateCount);
    }
    
    protected JDBCException convert(final SQLException e, final String message) {
        return this.context.getSession().getJdbcServices().getSqlExceptionHelper().convert(e, message, this.jdbcStatement.toString());
    }
    
    @Override
    public Output getCurrent() {
        if (this.currentReturnState == null) {
            return null;
        }
        return this.currentReturnState.getOutput();
    }
    
    @Override
    public boolean goToNext() {
        if (this.currentReturnState == null) {
            return false;
        }
        if (this.currentReturnState.indicatesMoreOutputs()) {
            try {
                final boolean isResultSet = this.jdbcStatement.getMoreResults();
                this.currentReturnState = this.buildCurrentReturnState(isResultSet);
            }
            catch (final SQLException e) {
                throw this.convert(e, "Error calling CallableStatement.getMoreResults");
            }
        }
        return this.currentReturnState != null && this.currentReturnState.indicatesMoreOutputs();
    }
    
    @Override
    public void release() {
        this.context.getSession().getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(this.jdbcStatement);
    }
    
    private List<?> extractCurrentResults() {
        try {
            return this.extractResults(this.jdbcStatement.getResultSet());
        }
        catch (final SQLException e) {
            throw this.convert(e, "Error calling CallableStatement.getResultSet");
        }
    }
    
    protected List<Object> extractResults(final ResultSet resultSet) {
        final DirectResultSetAccess resultSetAccess = new DirectResultSetAccess(this.context.getSession(), this.jdbcStatement, resultSet);
        final ProcedureCallImpl<?> procedureCall = (ProcedureCallImpl<?>)this.context;
        final ResultSetMapping resultSetMapping = procedureCall.getResultSetMapping();
        final ExecutionContext executionContext = new OutputsExecutionContext(this.context.getSession());
        final JdbcValues jdbcValues = new JdbcValuesResultSetImpl(resultSetAccess, null, null, this.context.getQueryOptions(), true, resultSetMapping.resolve(resultSetAccess, this.context.getSession().getLoadQueryInfluencers(), this.getSessionFactory()), null, executionContext);
        try {
            final RowReader<Object> rowReader = ResultsHelper.createRowReader(this.getSessionFactory(), RowTransformerStandardImpl.INSTANCE, (Class<Object>)null, jdbcValues);
            final JdbcValuesSourceProcessingOptions processingOptions = new JdbcValuesSourceProcessingOptions() {
                @Override
                public Object getEffectiveOptionalObject() {
                    return null;
                }
                
                @Override
                public String getEffectiveOptionalEntityName() {
                    return null;
                }
                
                @Override
                public Serializable getEffectiveOptionalId() {
                    return null;
                }
                
                @Override
                public boolean shouldReturnProxies() {
                    return true;
                }
            };
            final JdbcValuesSourceProcessingStateStandardImpl jdbcValuesSourceProcessingState = new JdbcValuesSourceProcessingStateStandardImpl(executionContext, processingOptions);
            final ArrayList<Object> results = new ArrayList<Object>();
            final RowProcessingStateStandardImpl rowProcessingState = new RowProcessingStateStandardImpl(jdbcValuesSourceProcessingState, executionContext, rowReader, jdbcValues);
            try {
                rowReader.startLoading(rowProcessingState);
                while (rowProcessingState.next()) {
                    results.add(rowReader.readRow(rowProcessingState));
                    rowProcessingState.finishRowProcessing(true);
                }
                if (resultSetMapping.getNumberOfResultBuilders() == 0 && procedureCall.isFunctionCall() && procedureCall.getFunctionReturn().getJdbcTypeCode() == 2012 && results.size() == 1 && results.get(0) instanceof ResultSet) {
                    return this.extractResults(results.get(0));
                }
                return results;
            }
            finally {
                rowReader.finishUp(rowProcessingState);
                jdbcValuesSourceProcessingState.finishUp(results.size() > 1);
            }
        }
        finally {
            jdbcValues.finishUp(this.context.getSession());
        }
    }
    
    private SessionFactoryImplementor getSessionFactory() {
        return this.context.getSession().getFactory();
    }
    
    static {
        log = CoreLogging.logger(OutputsImpl.class);
    }
    
    protected class CurrentReturnState
    {
        private final boolean isResultSet;
        private final int updateCount;
        private Output rtn;
        
        protected CurrentReturnState(final boolean isResultSet, final int updateCount) {
            this.isResultSet = isResultSet;
            this.updateCount = updateCount;
        }
        
        public boolean indicatesMoreOutputs() {
            return this.isResultSet() || this.getUpdateCount() >= 0;
        }
        
        public boolean isResultSet() {
            return this.isResultSet;
        }
        
        public int getUpdateCount() {
            return this.updateCount;
        }
        
        public Output getOutput() {
            if (this.rtn == null) {
                this.rtn = this.buildOutput();
            }
            return this.rtn;
        }
        
        protected Output buildOutput() {
            if (OutputsImpl.log.isDebugEnabled()) {
                OutputsImpl.log.debugf("Building Return [isResultSet=%s, updateCount=%s, extendedReturn=%s]", (Object)this.isResultSet(), this.getUpdateCount(), this.hasExtendedReturns());
            }
            if (this.isResultSet()) {
                return this.buildResultSetOutput(OutputsImpl.this.extractCurrentResults());
            }
            if (this.getUpdateCount() >= 0) {
                return this.buildUpdateCountOutput(this.updateCount);
            }
            if (this.hasExtendedReturns()) {
                return this.buildExtendedReturn();
            }
            if (this.hasFunctionReturns()) {
                return this.buildFunctionReturn();
            }
            throw new NoMoreOutputsException();
        }
        
        protected Output buildResultSetOutput(final List<?> list) {
            return new ResultSetOutputImpl(list);
        }
        
        protected Output buildResultSetOutput(final Supplier<List<?>> listSupplier) {
            return new ResultSetOutputImpl(listSupplier);
        }
        
        protected Output buildUpdateCountOutput(final int updateCount) {
            return new UpdateCountOutputImpl(updateCount);
        }
        
        protected boolean hasExtendedReturns() {
            return false;
        }
        
        protected Output buildExtendedReturn() {
            throw new IllegalStateException("State does not define extended returns");
        }
        
        protected boolean hasFunctionReturns() {
            return false;
        }
        
        protected Output buildFunctionReturn() {
            throw new IllegalStateException("State does not define function returns");
        }
    }
}
