// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal.StandardSQLExceptionConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.internal.SQLStateConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConversionDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.ViolatedConstraintNameExtractor;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.SQLWarning;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.JDBCException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi.SQLExceptionConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class SqlExceptionHelper
{
    private static final CoreMessageLogger LOG;
    private static final String DEFAULT_EXCEPTION_MSG = "SQL Exception";
    private static final String DEFAULT_WARNING_MSG = "SQL Warning";
    private final boolean logWarnings;
    private static final SQLExceptionConverter DEFAULT_CONVERTER;
    private SQLExceptionConverter sqlExceptionConverter;
    public static final StandardWarningHandler STANDARD_WARNING_HANDLER;
    
    public SqlExceptionHelper(final boolean logWarnings) {
        this(SqlExceptionHelper.DEFAULT_CONVERTER, logWarnings);
    }
    
    public SqlExceptionHelper(final SQLExceptionConverter sqlExceptionConverter, final boolean logWarnings) {
        this.sqlExceptionConverter = sqlExceptionConverter;
        this.logWarnings = logWarnings;
    }
    
    public SQLExceptionConverter getSqlExceptionConverter() {
        return this.sqlExceptionConverter;
    }
    
    public void setSqlExceptionConverter(final SQLExceptionConverter sqlExceptionConverter) {
        this.sqlExceptionConverter = ((sqlExceptionConverter == null) ? SqlExceptionHelper.DEFAULT_CONVERTER : sqlExceptionConverter);
    }
    
    public JDBCException convert(final SQLException sqlException, final String message) {
        return this.convert(sqlException, message, "n/a");
    }
    
    public JDBCException convert(final SQLException sqlException, final String message, final String sql) {
        this.logExceptions(sqlException, message + " [" + sql);
        return this.sqlExceptionConverter.convert(sqlException, message + " [" + sqlException.getMessage(), sql);
    }
    
    public JDBCException convert(final SQLException sqlException, final Supplier<String> messageSupplier, final String sql) {
        return this.convert(sqlException, messageSupplier.get(), sql);
    }
    
    public void logExceptions(SQLException sqlException, String message) {
        if (SqlExceptionHelper.LOG.isEnabled(Logger.Level.ERROR)) {
            if (SqlExceptionHelper.LOG.isDebugEnabled()) {
                message = (StringHelper.isNotEmpty(message) ? message : "SQL Exception");
                SqlExceptionHelper.LOG.debug(message, sqlException);
            }
            final boolean warnEnabled = SqlExceptionHelper.LOG.isEnabled(Logger.Level.WARN);
            final List<String> previousWarnMessages = new ArrayList<String>();
            final List<String> previousErrorMessages = new ArrayList<String>();
            while (sqlException != null) {
                if (warnEnabled) {
                    final String warnMessage = "SQL Error: " + sqlException.getErrorCode() + ", SQLState: " + sqlException.getSQLState();
                    if (!previousWarnMessages.contains(warnMessage)) {
                        SqlExceptionHelper.LOG.warn(warnMessage);
                        previousWarnMessages.add(warnMessage);
                    }
                }
                if (!previousErrorMessages.contains(sqlException.getMessage())) {
                    SqlExceptionHelper.LOG.error(sqlException.getMessage());
                    previousErrorMessages.add(sqlException.getMessage());
                }
                sqlException = sqlException.getNextException();
            }
        }
    }
    
    public void walkWarnings(SQLWarning warning, final WarningHandler handler) {
        if (warning == null || !handler.doProcess()) {
            return;
        }
        handler.prepare(warning);
        while (warning != null) {
            handler.handleWarning(warning);
            warning = warning.getNextWarning();
        }
    }
    
    public void logAndClearWarnings(final Connection connection) {
        this.handleAndClearWarnings(connection, SqlExceptionHelper.STANDARD_WARNING_HANDLER);
    }
    
    public void logAndClearWarnings(final Statement statement) {
        this.handleAndClearWarnings(statement, SqlExceptionHelper.STANDARD_WARNING_HANDLER);
    }
    
    public void handleAndClearWarnings(final Connection connection, final WarningHandler handler) {
        try {
            if (this.logWarnings) {
                this.walkWarnings(connection.getWarnings(), handler);
            }
        }
        catch (final SQLException sqle) {
            SqlExceptionHelper.LOG.debug("could not log warnings", sqle);
        }
        try {
            connection.clearWarnings();
        }
        catch (final SQLException sqle) {
            SqlExceptionHelper.LOG.debug("could not clear warnings", sqle);
        }
    }
    
    public void handleAndClearWarnings(final Statement statement, final WarningHandler handler) {
        if (this.logWarnings) {
            try {
                this.walkWarnings(statement.getWarnings(), handler);
            }
            catch (final SQLException sqlException) {
                SqlExceptionHelper.LOG.debug("could not log warnings", sqlException);
            }
        }
        try {
            statement.clearWarnings();
        }
        catch (final SQLException sqle) {
            SqlExceptionHelper.LOG.debug("could not clear warnings", sqle);
        }
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, SqlExceptionHelper.class.getName());
        DEFAULT_CONVERTER = new StandardSQLExceptionConverter(new SQLExceptionConversionDelegate[] { new SQLStateConversionDelegate(() -> e -> null) });
        STANDARD_WARNING_HANDLER = new StandardWarningHandler("SQL Warning");
    }
    
    public abstract static class WarningHandlerLoggingSupport implements WarningHandler
    {
        @Override
        public final void handleWarning(final SQLWarning warning) {
            this.logWarning("SQL Warning Code: " + warning.getErrorCode() + ", SQLState: " + warning.getSQLState(), warning.getMessage());
        }
        
        protected abstract void logWarning(final String p0, final String p1);
    }
    
    public static class StandardWarningHandler extends WarningHandlerLoggingSupport
    {
        private final String introMessage;
        
        public StandardWarningHandler(final String introMessage) {
            this.introMessage = introMessage;
        }
        
        @Override
        public boolean doProcess() {
            return SqlExceptionHelper.LOG.isEnabled(Logger.Level.WARN);
        }
        
        @Override
        public void prepare(final SQLWarning warning) {
            SqlExceptionHelper.LOG.debug(this.introMessage, warning);
        }
        
        @Override
        protected void logWarning(final String description, final String message) {
            SqlExceptionHelper.LOG.warn(description);
            SqlExceptionHelper.LOG.warn(message);
        }
    }
    
    public interface WarningHandler
    {
        boolean doProcess();
        
        void prepare(final SQLWarning p0);
        
        void handleWarning(final SQLWarning p0);
    }
}
