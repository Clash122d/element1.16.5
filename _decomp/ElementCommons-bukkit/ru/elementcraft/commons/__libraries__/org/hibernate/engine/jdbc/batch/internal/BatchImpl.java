// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.JdbcLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcObserver;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionOwner;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.JdbcBatchLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchObserver;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.Batch;

public class BatchImpl implements Batch
{
    private final BatchKey key;
    private final int batchSizeToUse;
    private final PreparedStatementGroup statementGroup;
    private final JdbcCoordinator jdbcCoordinator;
    private final SqlStatementLogger sqlStatementLogger;
    private final SqlExceptionHelper sqlExceptionHelper;
    private final LinkedHashSet<BatchObserver> observers;
    private int batchPosition;
    private boolean batchExecuted;
    
    public BatchImpl(final BatchKey key, final PreparedStatementGroup statementGroup, final int batchSizeToUse, final JdbcCoordinator jdbcCoordinator) {
        this.observers = new LinkedHashSet<BatchObserver>();
        if (key == null) {
            throw new IllegalArgumentException("Batch key cannot be null");
        }
        if (jdbcCoordinator == null) {
            throw new IllegalArgumentException("JDBC coordinator cannot be null");
        }
        this.key = key;
        this.jdbcCoordinator = jdbcCoordinator;
        this.statementGroup = statementGroup;
        final JdbcServices jdbcServices = jdbcCoordinator.getJdbcSessionOwner().getJdbcSessionContext().getJdbcServices();
        this.sqlStatementLogger = jdbcServices.getSqlStatementLogger();
        this.sqlExceptionHelper = jdbcServices.getSqlExceptionHelper();
        this.batchSizeToUse = batchSizeToUse;
        if (JdbcBatchLogging.BATCH_LOGGER.isTraceEnabled()) {
            JdbcBatchLogging.BATCH_LOGGER.tracef("Created Batch (%s) - `%s`", batchSizeToUse, key.toLoggableString());
        }
    }
    
    @Override
    public final BatchKey getKey() {
        return this.key;
    }
    
    @Override
    public PreparedStatementGroup getStatementGroup() {
        return this.statementGroup;
    }
    
    @Override
    public void addObserver(final BatchObserver observer) {
        this.observers.add(observer);
    }
    
    @Override
    public void addToBatch(final JdbcValueBindings jdbcValueBindings, final TableInclusionChecker inclusionChecker) {
        final boolean loggerTraceEnabled = JdbcBatchLogging.BATCH_LOGGER.isTraceEnabled();
        if (loggerTraceEnabled) {
            JdbcBatchLogging.BATCH_LOGGER.tracef("Adding to JDBC batch (%s) - `%s`", this.batchPosition + 1, this.getKey().toLoggableString());
        }
        try {
            this.getStatementGroup().forEachStatement((tableName, statementDetails) -> {
                if (inclusionChecker != null && !inclusionChecker.include(statementDetails.getMutatingTableDetails())) {
                    if (loggerTraceEnabled) {
                        ModelMutationLogging.MODEL_MUTATION_LOGGER.tracef("Skipping addBatch for table : %s (batch-position=%s)", statementDetails.getMutatingTableDetails().getTableName(), this.batchPosition + 1);
                    }
                    return;
                }
                else {
                    final PreparedStatement statement = statementDetails.resolveStatement();
                    this.sqlStatementLogger.logStatement(statementDetails.getSqlString());
                    jdbcValueBindings.beforeStatement(statementDetails);
                    try {
                        statement.addBatch();
                    }
                    catch (final SQLException e2) {
                        JdbcBatchLogging.BATCH_LOGGER.debug("SQLException escaped proxy", e2);
                        throw this.sqlExceptionHelper.convert(e2, "Could not perform addBatch", statementDetails.getSqlString());
                    }
                    finally {
                        jdbcValueBindings.afterStatement(statementDetails.getMutatingTableDetails());
                    }
                    return;
                }
            });
        }
        catch (final RuntimeException e) {
            this.abortBatch(e);
            throw e;
        }
        ++this.batchPosition;
        if (this.batchPosition == this.batchSizeToUse) {
            this.notifyObserversImplicitExecution();
            this.performExecution();
            this.batchPosition = 0;
            this.batchExecuted = true;
        }
    }
    
    protected void releaseStatements() {
        this.statementGroup.forEachStatement((tableName, statementDetails) -> {
            if (statementDetails.getStatement() == null) {
                JdbcBatchLogging.BATCH_LOGGER.debugf("PreparedStatementDetails did not contain PreparedStatement on #releaseStatements : %s", statementDetails.getSqlString());
                return;
            }
            else {
                this.clearBatch(statementDetails);
                return;
            }
        });
        this.statementGroup.release();
        this.jdbcCoordinator.afterStatementExecution();
    }
    
    protected void clearBatch(final PreparedStatementDetails statementDetails) {
        final PreparedStatement statement = statementDetails.getStatement();
        assert statement != null;
        try {
            if (!statement.isClosed()) {
                statement.clearBatch();
            }
        }
        catch (final SQLException e) {
            JdbcBatchLogging.BATCH_MESSAGE_LOGGER.unableToReleaseBatchStatement();
        }
    }
    
    protected final void notifyObserversExplicitExecution() {
        for (final BatchObserver observer : this.observers) {
            observer.batchExplicitlyExecuted();
        }
    }
    
    protected final void notifyObserversImplicitExecution() {
        for (final BatchObserver observer : this.observers) {
            observer.batchImplicitlyExecuted();
        }
    }
    
    protected void abortBatch(final Exception cause) {
        try {
            this.jdbcCoordinator.abortBatch();
        }
        catch (final RuntimeException e) {
            cause.addSuppressed(e);
        }
    }
    
    @Override
    public void execute() {
        this.notifyObserversExplicitExecution();
        if (this.getStatementGroup().getNumberOfStatements() == 0) {
            return;
        }
        try {
            if (this.batchPosition == 0) {
                if (!this.batchExecuted && JdbcBatchLogging.BATCH_LOGGER.isDebugEnabled()) {
                    JdbcBatchLogging.BATCH_LOGGER.debugf("No batched statements to execute - %s", this.getKey().toLoggableString());
                }
            }
            else {
                this.performExecution();
            }
        }
        finally {
            this.releaseStatements();
        }
    }
    
    protected void performExecution() {
        if (JdbcBatchLogging.BATCH_LOGGER.isTraceEnabled()) {
            JdbcBatchLogging.BATCH_LOGGER.tracef("Executing JDBC batch (%s / %s) - `%s`", this.batchPosition, this.batchSizeToUse, this.getKey().toLoggableString());
        }
        final JdbcSessionOwner jdbcSessionOwner = this.jdbcCoordinator.getJdbcSessionOwner();
        final JdbcObserver observer = jdbcSessionOwner.getJdbcSessionContext().getObserver();
        try {
            this.getStatementGroup().forEachStatement((tableName, statementDetails) -> {
                final String sql = statementDetails.getSqlString();
                final PreparedStatement statement = statementDetails.getStatement();
                if (statement != null) {
                    try {
                        if (statementDetails.getMutatingTableDetails().isIdentifierTable()) {
                            final EventManager eventManager = jdbcSessionOwner.getEventManager();
                            final HibernateMonitoringEvent jdbcBatchExecutionEvent = eventManager.beginJdbcBatchExecutionEvent();
                            int[] rowCounts;
                            try {
                                observer.jdbcExecuteBatchStart();
                                rowCounts = statement.executeBatch();
                            }
                            finally {
                                eventManager.completeJdbcBatchExecutionEvent(jdbcBatchExecutionEvent, sql);
                                observer.jdbcExecuteBatchEnd();
                            }
                            this.checkRowCounts(rowCounts, statementDetails);
                        }
                        else {
                            statement.executeBatch();
                        }
                    }
                    catch (final SQLException e) {
                        this.abortBatch(e);
                        throw this.sqlExceptionHelper.convert(e, "could not execute batch", sql);
                    }
                    catch (final RuntimeException re) {
                        this.abortBatch(re);
                        throw re;
                    }
                }
            });
        }
        finally {
            this.batchPosition = 0;
        }
    }
    
    private void checkRowCounts(final int[] rowCounts, final PreparedStatementDetails statementDetails) throws SQLException, HibernateException {
        final int numberOfRowCounts = rowCounts.length;
        if (this.batchPosition != 0 && numberOfRowCounts != this.batchPosition) {
            JdbcLogging.JDBC_MESSAGE_LOGGER.unexpectedRowCounts(statementDetails.getMutatingTableDetails().getTableName(), numberOfRowCounts, this.batchPosition);
        }
        for (int i = 0; i < numberOfRowCounts; ++i) {
            statementDetails.getExpectation().verifyOutcome(rowCounts[i], statementDetails.getStatement(), i, statementDetails.getSqlString());
        }
    }
    
    @Override
    public void release() {
        if (JdbcBatchLogging.BATCH_MESSAGE_LOGGER.isInfoEnabled()) {
            final PreparedStatementGroup statementGroup = this.getStatementGroup();
            if (statementGroup.getNumberOfStatements() != 0 && statementGroup.hasMatching(statementDetails -> statementDetails.getStatement() != null)) {
                JdbcBatchLogging.BATCH_MESSAGE_LOGGER.batchContainedStatementsOnRelease();
            }
        }
        this.releaseStatements();
        this.observers.clear();
    }
    
    @Override
    public String toString() {
        return "BatchImpl(" + this.getKey().toLoggableString();
    }
}
