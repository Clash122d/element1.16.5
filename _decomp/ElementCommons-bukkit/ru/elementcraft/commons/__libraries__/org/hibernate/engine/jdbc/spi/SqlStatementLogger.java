// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.stat.spi.StatisticsImplementor;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc.spi.JdbcSessionContext;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.build.AllowSysOut;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.Formatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.FormatStyle;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public class SqlStatementLogger implements Service
{
    private static final Logger LOG;
    private static final Logger LOG_SLOW;
    private final boolean logToStdout;
    private final boolean format;
    private final boolean highlight;
    private final long logSlowQuery;
    
    public SqlStatementLogger() {
        this(false, false, false);
    }
    
    public SqlStatementLogger(final boolean logToStdout, final boolean format) {
        this(logToStdout, format, false);
    }
    
    public SqlStatementLogger(final boolean logToStdout, final boolean format, final boolean highlight) {
        this(logToStdout, format, highlight, 0L);
    }
    
    public SqlStatementLogger(final boolean logToStdout, final boolean format, final boolean highlight, final long logSlowQuery) {
        this.logToStdout = logToStdout;
        this.format = format;
        this.highlight = highlight;
        this.logSlowQuery = logSlowQuery;
    }
    
    public boolean isLogToStdout() {
        return this.logToStdout;
    }
    
    public boolean isFormat() {
        return this.format;
    }
    
    public long getLogSlowQuery() {
        return this.logSlowQuery;
    }
    
    public void logStatement(final String statement) {
        this.logStatement(statement, FormatStyle.BASIC.getFormatter());
    }
    
    @AllowSysOut
    public void logStatement(String statement, final Formatter formatter) {
        if (!this.logToStdout && !SqlStatementLogger.LOG.isDebugEnabled()) {
            return;
        }
        try {
            if (this.format) {
                statement = formatter.format(statement);
            }
            if (this.highlight) {
                statement = FormatStyle.HIGHLIGHT.getFormatter().format(statement);
            }
        }
        catch (final RuntimeException ex) {
            SqlStatementLogger.LOG.warn("Couldn't format statement", ex);
        }
        SqlStatementLogger.LOG.debug(statement);
        if (this.logToStdout) {
            final String prefix = this.highlight ? "\u001b[35m[Hibernate]\u001b[0m " : "Hibernate: ";
            System.out.println(prefix + statement);
        }
    }
    
    public void logSlowQuery(final Statement statement, final long startTimeNanos, final JdbcSessionContext context) {
        if (this.logSlowQuery < 1L) {
            return;
        }
        if (startTimeNanos <= 0L) {
            throw new IllegalArgumentException("startTimeNanos [" + startTimeNanos + "] should be greater than 0");
        }
        final long queryExecutionMillis = elapsedFrom(startTimeNanos);
        if (queryExecutionMillis > this.logSlowQuery) {
            final String sql = statement.toString();
            this.logSlowQueryInternal(context, queryExecutionMillis, sql);
        }
    }
    
    public void logSlowQuery(final String sql, final long startTimeNanos, final JdbcSessionContext context) {
        if (this.logSlowQuery < 1L) {
            return;
        }
        if (startTimeNanos <= 0L) {
            throw new IllegalArgumentException("startTimeNanos [" + startTimeNanos + "] should be greater than 0");
        }
        final long queryExecutionMillis = elapsedFrom(startTimeNanos);
        if (queryExecutionMillis > this.logSlowQuery) {
            this.logSlowQueryInternal(context, queryExecutionMillis, sql);
        }
    }
    
    private static long elapsedFrom(final long startTimeNanos) {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startTimeNanos);
    }
    
    @AllowSysOut
    private void logSlowQueryInternal(final JdbcSessionContext context, final long queryExecutionMillis, final String sql) {
        final String logData = "Slow query took " + queryExecutionMillis + " milliseconds [" + sql;
        SqlStatementLogger.LOG_SLOW.info(logData);
        if (this.logToStdout) {
            System.out.println(logData);
        }
        if (context != null) {
            final StatisticsImplementor statisticsImplementor = context.getStatistics();
            if (statisticsImplementor != null && statisticsImplementor.isStatisticsEnabled()) {
                statisticsImplementor.slowQuery(sql, queryExecutionMillis);
            }
        }
    }
    
    static {
        LOG = CoreLogging.logger("ru.elementcraft.commons.__libraries__.org.hibernate.SQL");
        LOG_SLOW = CoreLogging.logger("ru.elementcraft.commons.__libraries__.org.hibernate.SQL_SLOW");
    }
}
