// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable;

import java.sql.SQLException;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.AbstractWork;
import java.sql.SQLWarning;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.FormatStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import java.sql.PreparedStatement;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class TemporaryTableHelper
{
    private static final CoreMessageLogger log;
    public static final String SESSION_ID_COLUMN_NAME = "hib_sess_id";
    private static SqlExceptionHelper.WarningHandler WARNING_HANDLER;
    
    public static void cleanTemporaryTableRows(final TemporaryTable temporaryTable, final TemporaryTableExporter exporter, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final SharedSessionContractImplementor session) {
        PreparedStatement ps = null;
        try {
            final String sql = exporter.getSqlTruncateCommand(temporaryTable, sessionUidAccess, session);
            ps = session.getJdbcCoordinator().getStatementPreparer().prepareStatement(sql, false);
            if (temporaryTable.getSessionUidColumn() != null) {
                final String sessionUid = sessionUidAccess.apply(session);
                ps.setString(1, sessionUid);
            }
            session.getJdbcCoordinator().getResultSetReturn().executeUpdate(ps, sql);
        }
        catch (final Throwable t) {
            TemporaryTableHelper.log.unableToCleanupTemporaryIdTable(t);
        }
        finally {
            if (ps != null) {
                try {
                    session.getJdbcCoordinator().getLogicalConnection().getResourceRegistry().release(ps);
                }
                catch (final Throwable t2) {}
            }
        }
    }
    
    private static void logStatement(final String sql, final JdbcServices jdbcServices) {
        final SqlStatementLogger statementLogger = jdbcServices.getSqlStatementLogger();
        statementLogger.logStatement(sql, FormatStyle.BASIC.getFormatter());
    }
    
    static {
        log = CoreLogging.messageLogger(TemporaryTableHelper.class);
        TemporaryTableHelper.WARNING_HANDLER = new SqlExceptionHelper.WarningHandlerLoggingSupport() {
            @Override
            public boolean doProcess() {
                return TemporaryTableHelper.log.isDebugEnabled();
            }
            
            @Override
            public void prepare(final SQLWarning warning) {
                TemporaryTableHelper.log.warningsCreatingTempTable(warning);
            }
            
            @Override
            protected void logWarning(final String description, final String message) {
                TemporaryTableHelper.log.debug(description);
                TemporaryTableHelper.log.debug(message);
            }
        };
    }
    
    public static class TemporaryTableCreationWork extends AbstractWork
    {
        private final TemporaryTable temporaryTable;
        private final TemporaryTableExporter exporter;
        private final SessionFactoryImplementor sessionFactory;
        
        public TemporaryTableCreationWork(final TemporaryTable temporaryTable, final SessionFactoryImplementor sessionFactory) {
            this(temporaryTable, sessionFactory.getJdbcServices().getDialect().getTemporaryTableExporter(), sessionFactory);
        }
        
        public TemporaryTableCreationWork(final TemporaryTable temporaryTable, final TemporaryTableExporter exporter, final SessionFactoryImplementor sessionFactory) {
            this.temporaryTable = temporaryTable;
            this.exporter = exporter;
            this.sessionFactory = sessionFactory;
        }
        
        @Override
        public void execute(final Connection connection) {
            final JdbcServices jdbcServices = this.sessionFactory.getJdbcServices();
            try {
                final String creationCommand = this.exporter.getSqlCreateCommand(this.temporaryTable);
                TemporaryTableHelper.logStatement(creationCommand, jdbcServices);
                try (final Statement statement = connection.createStatement()) {
                    statement.executeUpdate(creationCommand);
                    jdbcServices.getSqlExceptionHelper().handleAndClearWarnings(statement, TemporaryTableHelper.WARNING_HANDLER);
                }
                catch (final SQLException e) {
                    TemporaryTableHelper.log.debugf("unable to create temporary table [%s]; `%s` failed : %s", this.temporaryTable.getQualifiedTableName(), creationCommand, e.getMessage());
                }
            }
            catch (final Exception e2) {
                TemporaryTableHelper.log.debugf("Error creating temporary table(s) : %s", e2.getMessage());
            }
        }
    }
    
    public static class TemporaryTableDropWork extends AbstractWork
    {
        private final TemporaryTable temporaryTable;
        private final TemporaryTableExporter exporter;
        private final SessionFactoryImplementor sessionFactory;
        
        public TemporaryTableDropWork(final TemporaryTable temporaryTable, final SessionFactoryImplementor sessionFactory) {
            this(temporaryTable, sessionFactory.getJdbcServices().getDialect().getTemporaryTableExporter(), sessionFactory);
        }
        
        public TemporaryTableDropWork(final TemporaryTable temporaryTable, final TemporaryTableExporter exporter, final SessionFactoryImplementor sessionFactory) {
            this.temporaryTable = temporaryTable;
            this.exporter = exporter;
            this.sessionFactory = sessionFactory;
        }
        
        @Override
        public void execute(final Connection connection) {
            final JdbcServices jdbcServices = this.sessionFactory.getJdbcServices();
            try {
                final String dropCommand = this.exporter.getSqlDropCommand(this.temporaryTable);
                TemporaryTableHelper.logStatement(dropCommand, jdbcServices);
                try (final Statement statement = connection.createStatement()) {
                    statement.executeUpdate(dropCommand);
                    jdbcServices.getSqlExceptionHelper().handleAndClearWarnings(statement, TemporaryTableHelper.WARNING_HANDLER);
                }
                catch (final SQLException e) {
                    TemporaryTableHelper.log.debugf("unable to drop temporary table [%s]; `%s` failed : %s", this.temporaryTable.getQualifiedTableName(), dropCommand, e.getMessage());
                }
            }
            catch (final Exception e2) {
                TemporaryTableHelper.log.debugf("Error dropping temporary table(s) : %s", e2.getMessage());
            }
        }
    }
}
