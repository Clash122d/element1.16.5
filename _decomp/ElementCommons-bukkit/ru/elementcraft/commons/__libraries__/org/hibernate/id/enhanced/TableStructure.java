// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.InitCommand;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.ExportableColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.HibernateMonitoringEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.FormatStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.WorkExecutorVisitable;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerationException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.AbstractReturningWork;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionEventListenerManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGeneratorHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IntegralDataTypeHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class TableStructure implements DatabaseStructure
{
    private static final CoreMessageLogger LOG;
    private final QualifiedName logicalQualifiedTableName;
    private final Identifier logicalValueColumnNameIdentifier;
    private final int initialValue;
    private final int incrementSize;
    private final Class numberType;
    private String contributor;
    private QualifiedName physicalTableName;
    private String valueColumnNameText;
    private String selectQuery;
    private String updateQuery;
    private boolean applyIncrementSizeToSourceValues;
    private int accessCounter;
    
    public TableStructure(final JdbcEnvironment jdbcEnvironment, final String contributor, final QualifiedName qualifiedTableName, final Identifier valueColumnNameIdentifier, final int initialValue, final int incrementSize, final Class numberType) {
        this.contributor = contributor;
        this.logicalQualifiedTableName = qualifiedTableName;
        this.logicalValueColumnNameIdentifier = valueColumnNameIdentifier;
        this.initialValue = initialValue;
        this.incrementSize = incrementSize;
        this.numberType = numberType;
    }
    
    @Override
    public QualifiedName getPhysicalName() {
        return this.physicalTableName;
    }
    
    @Override
    public int getInitialValue() {
        return this.initialValue;
    }
    
    @Override
    public int getIncrementSize() {
        return this.incrementSize;
    }
    
    @Override
    public int getTimesAccessed() {
        return this.accessCounter;
    }
    
    @Override
    public String[] getAllSqlForTests() {
        return new String[] { this.selectQuery, this.updateQuery };
    }
    
    @Override
    public void prepare(final Optimizer optimizer) {
        this.applyIncrementSizeToSourceValues = optimizer.applyIncrementSizeToSourceValues();
    }
    
    private IntegralDataTypeHolder makeValue() {
        return IdentifierGeneratorHelper.getIntegralDataTypeHolder(this.numberType);
    }
    
    @Override
    public AccessCallback buildCallback(final SharedSessionContractImplementor session) {
        final SqlStatementLogger statementLogger = session.getFactory().getJdbcServices().getSqlStatementLogger();
        if (this.selectQuery == null || this.updateQuery == null) {
            throw new AssertionFailure("SequenceStyleGenerator's TableStructure was not properly initialized");
        }
        final SessionEventListenerManager statsCollector = session.getEventListenerManager();
        return new AccessCallback() {
            @Override
            public IntegralDataTypeHolder getNextValue() {
                return session.getTransactionCoordinator().createIsolationDelegate().delegateWork((WorkExecutorVisitable<IntegralDataTypeHolder>)new AbstractReturningWork<IntegralDataTypeHolder>() {
                    @Override
                    public IntegralDataTypeHolder execute(final Connection connection) throws SQLException {
                        final IntegralDataTypeHolder value = TableStructure.this.makeValue();
                        int rows;
                        do {
                            try {
                                final PreparedStatement selectStatement = TableStructure.this.prepareStatement(connection, TableStructure.this.selectQuery, statementLogger, statsCollector, session);
                                try {
                                    final ResultSet selectRS = TableStructure.this.executeQuery(selectStatement, statsCollector, TableStructure.this.selectQuery, session);
                                    if (!selectRS.next()) {
                                        final String err = "could not read a hi value - you need to populate the table: " + TableStructure.this.physicalTableName;
                                        TableStructure.LOG.error(err);
                                        throw new IdentifierGenerationException(err);
                                    }
                                    value.initialize(selectRS, 1L);
                                    selectRS.close();
                                    if (selectStatement != null) {
                                        selectStatement.close();
                                    }
                                }
                                catch (final Throwable t) {
                                    if (selectStatement != null) {
                                        try {
                                            selectStatement.close();
                                        }
                                        catch (final Throwable exception) {
                                            t.addSuppressed(exception);
                                        }
                                    }
                                    throw t;
                                }
                            }
                            catch (final SQLException sqle) {
                                TableStructure.LOG.error("could not read a hi value", sqle);
                                throw sqle;
                            }
                            try (final PreparedStatement updatePS = TableStructure.this.prepareStatement(connection, TableStructure.this.updateQuery, statementLogger, statsCollector, session)) {
                                final int increment = TableStructure.this.applyIncrementSizeToSourceValues ? TableStructure.this.incrementSize : 1;
                                final IntegralDataTypeHolder updateValue = value.copy().add(increment);
                                updateValue.bind(updatePS, 1);
                                value.bind(updatePS, 2);
                                rows = TableStructure.this.executeUpdate(updatePS, statsCollector, TableStructure.this.updateQuery, session);
                            }
                            catch (final SQLException e) {
                                TableStructure.LOG.unableToUpdateQueryHiValue(TableStructure.this.physicalTableName.render(), e);
                                throw e;
                            }
                        } while (rows == 0);
                        final TableStructure this$0 = TableStructure.this;
                        ++this$0.accessCounter;
                        return value;
                    }
                }, true);
            }
            
            @Override
            public String getTenantIdentifier() {
                return session.getTenantIdentifier();
            }
        };
    }
    
    private PreparedStatement prepareStatement(final Connection connection, final String sql, final SqlStatementLogger statementLogger, final SessionEventListenerManager statsCollector, final SharedSessionContractImplementor session) throws SQLException {
        statementLogger.logStatement(sql, FormatStyle.BASIC.getFormatter());
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent jdbcPreparedStatementCreation = eventManager.beginJdbcPreparedStatementCreationEvent();
        try {
            statsCollector.jdbcPrepareStatementStart();
            return connection.prepareStatement(sql);
        }
        finally {
            eventManager.completeJdbcPreparedStatementCreationEvent(jdbcPreparedStatementCreation, sql);
            statsCollector.jdbcPrepareStatementEnd();
        }
    }
    
    private int executeUpdate(final PreparedStatement ps, final SessionEventListenerManager statsCollector, final String sql, final SharedSessionContractImplementor session) throws SQLException {
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
        try {
            statsCollector.jdbcExecuteStatementStart();
            return ps.executeUpdate();
        }
        finally {
            eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, sql);
            statsCollector.jdbcExecuteStatementEnd();
        }
    }
    
    private ResultSet executeQuery(final PreparedStatement ps, final SessionEventListenerManager statsCollector, final String sql, final SharedSessionContractImplementor session) throws SQLException {
        final EventManager eventManager = session.getEventManager();
        final HibernateMonitoringEvent jdbcPreparedStatementExecutionEvent = eventManager.beginJdbcPreparedStatementExecutionEvent();
        try {
            statsCollector.jdbcExecuteStatementStart();
            return ps.executeQuery();
        }
        finally {
            eventManager.completeJdbcPreparedStatementExecutionEvent(jdbcPreparedStatementExecutionEvent, sql);
            statsCollector.jdbcExecuteStatementEnd();
        }
    }
    
    @Override
    public boolean isPhysicalSequence() {
        return false;
    }
    
    @Override
    public void registerExportables(final Database database) {
        final JdbcEnvironment jdbcEnvironment = database.getJdbcEnvironment();
        final Dialect dialect = jdbcEnvironment.getDialect();
        final Namespace namespace = database.locateNamespace(this.logicalQualifiedTableName.getCatalogName(), this.logicalQualifiedTableName.getSchemaName());
        Table table = namespace.locateTable(this.logicalQualifiedTableName.getObjectName());
        boolean tableCreated = false;
        if (table == null) {
            table = namespace.createTable(this.logicalQualifiedTableName.getObjectName(), identifier -> new Table(this.contributor, namespace, identifier, false));
            tableCreated = true;
        }
        this.physicalTableName = table.getQualifiedTableName();
        this.valueColumnNameText = this.logicalValueColumnNameIdentifier.render(dialect);
        if (tableCreated) {
            final ExportableColumn valueColumn = new ExportableColumn(database, table, this.valueColumnNameText, database.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.LONG));
            table.addColumn(valueColumn);
            table.addInitCommand(context -> {
                new InitCommand(new String[] { "insert into " + context.format(this.physicalTableName) + " values ( " + this.initialValue + " )" });
                return;
            });
        }
    }
    
    @Override
    public void initialize(final SqlStringGenerationContext context) {
        final Dialect dialect = context.getDialect();
        final String formattedPhysicalTableName = context.format(this.physicalTableName);
        this.selectQuery = "select " + this.valueColumnNameText + " as id_val from " + dialect.appendLockHint(new LockOptions(LockMode.PESSIMISTIC_WRITE), formattedPhysicalTableName) + dialect.getForUpdateString();
        this.updateQuery = "update " + formattedPhysicalTableName + " set " + this.valueColumnNameText + "= ? where " + this.valueColumnNameText + "=?";
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, TableStructure.class.getName());
    }
}
