// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.backend.jdbc.spi.JdbcResourceTransaction;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.InvalidatableWrapper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcWrapper;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutorVisitable;
import ru.elementcraft.commons.__libraries__.org.hibernate.ConnectionReleaseMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.TransactionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.JdbcBatchLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.ResourceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.internal.LogicalConnectionManagedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.internal.LogicalConnectionProvidedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.internal.ResourceRegistryStandardImpl;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.ResultSetReturn;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.MutationStatementPreparer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.StatementPreparer;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.Batch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionOwner;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.LogicalConnectionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;

public class JdbcCoordinatorImpl implements JdbcCoordinator
{
    private static final CoreMessageLogger LOG;
    private final transient LogicalConnectionImplementor logicalConnection;
    private final transient JdbcSessionOwner owner;
    private final transient JdbcServices jdbcServices;
    private transient Batch currentBatch;
    private transient long transactionTimeOutInstant;
    private Statement lastQuery;
    private final boolean isUserSuppliedConnection;
    private boolean releasesEnabled;
    private int flushDepth;
    private transient StatementPreparer statementPreparer;
    private transient MutationStatementPreparer mutationStatementPreparer;
    private transient ResultSetReturn resultSetExtractor;
    
    public JdbcCoordinatorImpl(final Connection userSuppliedConnection, final JdbcSessionOwner owner, final JdbcServices jdbcServices) {
        this.transactionTimeOutInstant = -1L;
        this.releasesEnabled = true;
        this.isUserSuppliedConnection = (userSuppliedConnection != null);
        final ResourceRegistry resourceRegistry = new ResourceRegistryStandardImpl(owner.getJdbcSessionContext().getObserver());
        if (this.isUserSuppliedConnection) {
            this.logicalConnection = new LogicalConnectionProvidedImpl(userSuppliedConnection, resourceRegistry);
        }
        else {
            this.logicalConnection = new LogicalConnectionManagedImpl(owner.getJdbcConnectionAccess(), owner.getJdbcSessionContext(), owner.getSqlExceptionHelper(), resourceRegistry);
        }
        this.owner = owner;
        this.jdbcServices = jdbcServices;
    }
    
    private JdbcCoordinatorImpl(final LogicalConnectionImplementor logicalConnection, final boolean isUserSuppliedConnection, final JdbcSessionOwner owner) {
        this.transactionTimeOutInstant = -1L;
        this.releasesEnabled = true;
        this.logicalConnection = logicalConnection;
        this.isUserSuppliedConnection = isUserSuppliedConnection;
        this.owner = owner;
        this.jdbcServices = owner.getJdbcSessionContext().getJdbcServices();
    }
    
    @Override
    public LogicalConnectionImplementor getLogicalConnection() {
        return this.logicalConnection;
    }
    
    public SqlExceptionHelper sqlExceptionHelper() {
        return this.jdbcServices.getSqlExceptionHelper();
    }
    
    @Override
    public void flushBeginning() {
        if (this.flushDepth == 0) {
            this.releasesEnabled = false;
        }
        ++this.flushDepth;
    }
    
    @Override
    public void flushEnding() {
        --this.flushDepth;
        if (this.flushDepth < 0) {
            throw new HibernateException("Mismatched flush handling");
        }
        if (this.flushDepth == 0) {
            this.releasesEnabled = true;
        }
        this.afterStatementExecution();
    }
    
    @Override
    public Connection close() {
        JdbcCoordinatorImpl.LOG.tracev("Closing JDBC container [{0}]", this);
        Connection connection;
        try {
            if (this.currentBatch != null) {
                JdbcCoordinatorImpl.LOG.closingUnreleasedBatch();
                this.currentBatch.release();
            }
        }
        finally {
            connection = this.logicalConnection.close();
        }
        return connection;
    }
    
    @Override
    public Batch getBatch(final BatchKey key, final Integer batchSize, final Supplier<PreparedStatementGroup> statementGroupSupplier) {
        if (this.currentBatch != null) {
            if (this.currentBatch.getKey().equals(key)) {
                return this.currentBatch;
            }
            this.currentBatch.execute();
            this.currentBatch.release();
        }
        return this.currentBatch = this.owner.getJdbcSessionContext().getBatchBuilder().buildBatch(key, batchSize, statementGroupSupplier, this);
    }
    
    @Override
    public void executeBatch() {
        if (this.currentBatch != null) {
            try {
                this.currentBatch.execute();
            }
            finally {
                this.currentBatch.release();
            }
        }
    }
    
    @Override
    public void conditionallyExecuteBatch(final BatchKey key) {
        if (this.currentBatch == null) {
            return;
        }
        if (!this.currentBatch.getKey().equals(key)) {
            JdbcBatchLogging.BATCH_LOGGER.debugf("Conditionally executing batch - %s", this.currentBatch.getKey());
            this.currentBatch.execute();
        }
    }
    
    @Override
    public void abortBatch() {
        if (this.currentBatch != null) {
            this.currentBatch.release();
        }
    }
    
    @Override
    public StatementPreparer getStatementPreparer() {
        if (this.statementPreparer == null) {
            this.statementPreparer = new StatementPreparerImpl(this, this.jdbcServices);
        }
        return this.statementPreparer;
    }
    
    @Override
    public MutationStatementPreparer getMutationStatementPreparer() {
        if (this.mutationStatementPreparer == null) {
            this.mutationStatementPreparer = new MutationStatementPreparerImpl(this, this.jdbcServices);
        }
        return this.mutationStatementPreparer;
    }
    
    @Override
    public ResultSetReturn getResultSetReturn() {
        if (this.resultSetExtractor == null) {
            this.resultSetExtractor = new ResultSetReturnImpl(this, this.jdbcServices);
        }
        return this.resultSetExtractor;
    }
    
    @Override
    public void setTransactionTimeOut(final int seconds) {
        this.transactionTimeOutInstant = System.currentTimeMillis() + seconds * 1000L;
    }
    
    @Override
    public void flushBeforeTransactionCompletion() {
        this.getJdbcSessionOwner().flushBeforeTransactionCompletion();
    }
    
    @Override
    public int determineRemainingTransactionTimeOutPeriod() {
        if (this.transactionTimeOutInstant < 0L) {
            return -1;
        }
        final long millisecondsRemaining = this.transactionTimeOutInstant - System.currentTimeMillis();
        if (millisecondsRemaining <= 0L) {
            throw new TransactionException("transaction timeout expired");
        }
        return Math.max((int)(millisecondsRemaining / 1000L), 1);
    }
    
    @Override
    public void afterStatementExecution() {
        final ConnectionReleaseMode connectionReleaseMode = this.getLogicalConnection().getConnectionHandlingMode().getReleaseMode();
        JdbcCoordinatorImpl.LOG.tracev("Starting after statement execution processing [{0}]", connectionReleaseMode);
        if (connectionReleaseMode == ConnectionReleaseMode.AFTER_STATEMENT) {
            if (!this.releasesEnabled) {
                JdbcCoordinatorImpl.LOG.debug("Skipping aggressive release due to manual disabling");
                return;
            }
            if (this.hasRegisteredResources()) {
                JdbcCoordinatorImpl.LOG.debug("Skipping aggressive release due to registered resources");
                return;
            }
            this.getLogicalConnection().afterStatement();
        }
    }
    
    @Override
    public void afterTransaction() {
        this.transactionTimeOutInstant = -1L;
        switch (this.getLogicalConnection().getConnectionHandlingMode().getReleaseMode()) {
            case AFTER_STATEMENT:
            case AFTER_TRANSACTION:
            case BEFORE_TRANSACTION_COMPLETION: {
                this.logicalConnection.afterTransaction();
                break;
            }
        }
    }
    
    private boolean hasRegisteredResources() {
        return this.getLogicalConnection().getResourceRegistry().hasRegisteredResources();
    }
    
    @Override
    public <T> T coordinateWork(final WorkExecutorVisitable<T> work) {
        final Connection connection = this.getLogicalConnection().getPhysicalConnection();
        try {
            final T result = work.accept(new WorkExecutor<T>(), connection);
            this.afterStatementExecution();
            return result;
        }
        catch (final SQLException e) {
            throw this.sqlExceptionHelper().convert(e, "error executing work");
        }
    }
    
    @Override
    public boolean isReadyForSerialization() {
        return this.isUserSuppliedConnection ? (!this.getLogicalConnection().isPhysicallyConnected()) : (!this.hasRegisteredResources());
    }
    
    @Override
    public void registerLastQuery(final Statement statement) {
        JdbcCoordinatorImpl.LOG.tracev("Registering last query statement [{0}]", statement);
        if (statement instanceof JdbcWrapper) {
            final JdbcWrapper<Statement> wrapper = (JdbcWrapper<Statement>)statement;
            this.registerLastQuery(wrapper.getWrappedObject());
            return;
        }
        this.lastQuery = statement;
    }
    
    @Override
    public void cancelLastQuery() {
        try {
            if (this.lastQuery != null) {
                this.lastQuery.cancel();
            }
        }
        catch (final SQLException sqle) {
            throw this.safeSqlExceptionHelper().convert(sqle, "Cannot cancel query");
        }
        finally {
            this.lastQuery = null;
        }
    }
    
    private SqlExceptionHelper safeSqlExceptionHelper() {
        final SqlExceptionHelper sqlExceptionHelper = this.sqlExceptionHelper();
        return (sqlExceptionHelper == null) ? new SqlExceptionHelper(false) : sqlExceptionHelper;
    }
    
    @Override
    public void enableReleases() {
        this.releasesEnabled = true;
    }
    
    @Override
    public void disableReleases() {
        this.releasesEnabled = false;
    }
    
    protected void close(final Statement statement) {
        JdbcCoordinatorImpl.LOG.tracev("Closing prepared statement [{0}]", statement);
        this.sqlExceptionHelper().logAndClearWarnings(statement);
        if (statement instanceof InvalidatableWrapper) {
            final InvalidatableWrapper<Statement> wrapper = (InvalidatableWrapper<Statement>)statement;
            this.close(wrapper.getWrappedObject());
            wrapper.invalidate();
            return;
        }
        try {
            try {
                if (statement.getMaxRows() != 0) {
                    statement.setMaxRows(0);
                }
                if (statement.getQueryTimeout() != 0) {
                    statement.setQueryTimeout(0);
                }
            }
            catch (final SQLException sqle) {
                if (JdbcCoordinatorImpl.LOG.isDebugEnabled()) {
                    JdbcCoordinatorImpl.LOG.debugf("Exception clearing maxRows/queryTimeout [%s]", sqle.getMessage());
                }
                return;
            }
            statement.close();
            if (this.lastQuery == statement) {
                this.lastQuery = null;
            }
        }
        catch (final Exception e) {
            JdbcCoordinatorImpl.LOG.debugf("Unable to release JDBC statement [%s]", e.getMessage());
        }
    }
    
    protected void close(final ResultSet resultSet) {
        JdbcCoordinatorImpl.LOG.tracev("Closing result set [{0}]", resultSet);
        if (resultSet instanceof InvalidatableWrapper) {
            final InvalidatableWrapper<ResultSet> wrapper = (InvalidatableWrapper<ResultSet>)resultSet;
            this.close(wrapper.getWrappedObject());
            wrapper.invalidate();
            return;
        }
        try {
            resultSet.close();
        }
        catch (final Exception e) {
            JdbcCoordinatorImpl.LOG.debugf("Unable to release JDBC result set [%s]", e.getMessage());
        }
    }
    
    @Override
    public boolean isActive() {
        return this.owner.getJdbcSessionContext().isActive();
    }
    
    @Override
    public void afterTransactionBegin() {
        this.owner.afterTransactionBegin();
    }
    
    @Override
    public void beforeTransactionCompletion() {
        this.owner.beforeTransactionCompletion();
        this.logicalConnection.beforeTransactionCompletion();
    }
    
    @Override
    public void afterTransactionCompletion(final boolean successful, final boolean delayed) {
        this.afterTransaction();
        this.owner.afterTransactionCompletion(successful, delayed);
    }
    
    @Override
    public JdbcSessionOwner getJdbcSessionOwner() {
        return this.owner;
    }
    
    @Override
    public JdbcResourceTransaction getResourceLocalTransaction() {
        return this.logicalConnection.getPhysicalJdbcTransaction();
    }
    
    @Override
    public void serialize(final ObjectOutputStream oos) throws IOException {
        if (!this.isReadyForSerialization()) {
            throw new HibernateException("Cannot serialize Session while connected");
        }
        oos.writeBoolean(this.isUserSuppliedConnection);
        this.logicalConnection.serialize(oos);
    }
    
    public static JdbcCoordinatorImpl deserialize(final ObjectInputStream ois, final JdbcSessionOwner owner) throws IOException, ClassNotFoundException {
        final boolean isUserSuppliedConnection = ois.readBoolean();
        LogicalConnectionImplementor logicalConnection;
        if (isUserSuppliedConnection) {
            logicalConnection = LogicalConnectionProvidedImpl.deserialize(ois);
        }
        else {
            logicalConnection = LogicalConnectionManagedImpl.deserialize(ois, owner.getJdbcConnectionAccess(), owner.getJdbcSessionContext());
        }
        return new JdbcCoordinatorImpl(logicalConnection, isUserSuppliedConnection, owner);
    }
    
    static {
        LOG = CoreLogging.messageLogger(JdbcCoordinatorImpl.class);
    }
}
