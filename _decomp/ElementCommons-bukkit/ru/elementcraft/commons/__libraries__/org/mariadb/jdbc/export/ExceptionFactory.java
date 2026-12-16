// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export;

import java.util.Collection;
import java.util.HashSet;
import java.sql.PreparedStatement;
import java.sql.SQLTransientConnectionException;
import java.sql.SQLTransactionRollbackException;
import java.sql.SQLNonTransientConnectionException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.SQLInvalidAuthorizationSpecException;
import java.sql.SQLSyntaxErrorException;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.SQLTimeoutException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.OkPacket;
import java.sql.BatchUpdateException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Completion;
import java.util.List;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.ThreadUtils;
import java.sql.SQLException;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.MariaDbPoolConnection;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Connection;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import java.util.Set;

public class ExceptionFactory
{
    private static final Set<Integer> LOCK_DEADLOCK_ERROR_CODES;
    private final Configuration conf;
    private final HostAddress hostAddress;
    private Connection connection;
    private MariaDbPoolConnection poolConnection;
    private long threadId;
    private Statement statement;
    
    public ExceptionFactory(final Configuration conf, final HostAddress hostAddress) {
        this.conf = conf;
        this.hostAddress = hostAddress;
    }
    
    private ExceptionFactory(final Connection connection, final MariaDbPoolConnection poolConnection, final Configuration conf, final HostAddress hostAddress, final long threadId, final Statement statement) {
        this.connection = connection;
        this.poolConnection = poolConnection;
        this.conf = conf;
        this.hostAddress = hostAddress;
        this.threadId = threadId;
        this.statement = statement;
    }
    
    private static String buildMsgText(final String initialMessage, final long threadId, final Configuration conf, final String sql, final int errorCode, final Connection connection) {
        final StringBuilder msg = new StringBuilder();
        if (threadId != 0L) {
            msg.append("(conn=").append(threadId).append(") ");
        }
        msg.append(initialMessage);
        if (conf.dumpQueriesOnException() && sql != null) {
            if (conf.maxQuerySizeToLog() != 0 && sql.length() > conf.maxQuerySizeToLog() - 3) {
                msg.append("\nQuery is: ").append(sql, 0, conf.maxQuerySizeToLog() - 3).append("...");
            }
            else {
                msg.append("\nQuery is: ").append(sql);
            }
        }
        if (conf.includeInnodbStatusInDeadlockExceptions() && ExceptionFactory.LOCK_DEADLOCK_ERROR_CODES.contains(errorCode) && connection != null) {
            final Statement stmt = connection.createStatement();
            try {
                final ResultSet rs = stmt.executeQuery("SHOW ENGINE INNODB STATUS");
                rs.next();
                msg.append("\ndeadlock information: ").append(rs.getString(3));
            }
            catch (final SQLException ex) {}
        }
        if (conf.includeThreadDumpInDeadlockExceptions() && ExceptionFactory.LOCK_DEADLOCK_ERROR_CODES.contains(errorCode)) {
            msg.append("\nthread name: ").append(Thread.currentThread().getName());
            msg.append("\ncurrent threads: ");
            Thread.getAllStackTraces().forEach((thread, traces) -> {
                msg.append("\n  name:\"").append(thread.getName()).append("\" pid:").append(ThreadUtils.getId(thread)).append(" status:").append(thread.getState());
                int i = 0;
                for (int length = traces.length; i < length; ++i) {
                    final StackTraceElement trace = traces[i];
                    msg.append("\n    ").append(trace);
                }
                return;
            });
        }
        return msg.toString();
    }
    
    public void setConnection(final ExceptionFactory oldExceptionFactory) {
        this.connection = oldExceptionFactory.connection;
    }
    
    public ExceptionFactory setConnection(final Connection connection) {
        this.connection = connection;
        return this;
    }
    
    public ExceptionFactory setPoolConnection(final MariaDbPoolConnection internalPoolConnection) {
        this.poolConnection = internalPoolConnection;
        return this;
    }
    
    public void setThreadId(final long threadId) {
        this.threadId = threadId;
    }
    
    public BatchUpdateException createBatchUpdate(final List<Completion> res, final int length, final SQLException sqle) {
        final int[] updateCounts = new int[length];
        for (int i = 0; i < length; ++i) {
            if (i < res.size()) {
                if (res.get(i) instanceof OkPacket) {
                    updateCounts[i] = (int)res.get(i).getAffectedRows();
                }
                else {
                    updateCounts[i] = -2;
                }
            }
            else {
                updateCounts[i] = -3;
            }
        }
        return new BatchUpdateException(sqle.getMessage(), sqle.getSQLState(), sqle.getErrorCode(), updateCounts, sqle);
    }
    
    public BatchUpdateException createBatchUpdate(final List<Completion> res, final int length, final int[] responseMsg, final SQLException sqle) {
        final int[] updateCounts = new int[length];
        for (int i = 0; i < length; ++i) {
            if (i >= responseMsg.length) {
                Arrays.fill(updateCounts, i, length, -3);
                break;
            }
            final int MsgResponseNo = responseMsg[i];
            if (MsgResponseNo < 1) {
                updateCounts[0] = -3;
                return new BatchUpdateException(updateCounts, sqle);
            }
            if (MsgResponseNo == 1) {
                if (i >= res.size() || res.get(i) == null) {
                    updateCounts[i] = -3;
                }
                else if (res.get(i) instanceof OkPacket) {
                    updateCounts[i] = (int)res.get(i).getAffectedRows();
                }
                else {
                    updateCounts[i] = -2;
                }
            }
            else {
                updateCounts[i] = -2;
            }
        }
        return new BatchUpdateException(sqle.getMessage(), sqle.getSQLState(), sqle.getErrorCode(), updateCounts, sqle);
    }
    
    public ExceptionFactory of(final Statement statement) {
        return new ExceptionFactory(this.connection, this.poolConnection, this.conf, this.hostAddress, this.threadId, statement);
    }
    
    public ExceptionFactory withSql(final String sql) {
        return new SqlExceptionFactory(this.connection, this.poolConnection, this.conf, this.hostAddress, this.threadId, this.statement, sql);
    }
    
    private SQLException createException(final String initialMessage, final String sqlState, final int errorCode, final Exception cause) {
        final String msg = buildMsgText(initialMessage, this.threadId, this.conf, this.getSql(), errorCode, this.connection);
        if ("70100".equals(sqlState)) {
            return new SQLTimeoutException(msg, sqlState, errorCode);
        }
        if ((errorCode == 4166 || errorCode == 3948 || errorCode == 1148) && !this.conf.allowLocalInfile()) {
            return new SQLException("Local infile is disabled by connector. Enable `allowLocalInfile` to allow local infile commands", sqlState, errorCode, cause);
        }
        final String s;
        final String sqlClass = s = ((sqlState == null) ? "42" : sqlState.substring(0, 2));
        SQLException returnEx = null;
        switch (s) {
            case "0A": {
                returnEx = new SQLFeatureNotSupportedException(msg, sqlState, errorCode, cause);
                break;
            }
            case "22":
            case "26":
            case "2F":
            case "20":
            case "42":
            case "XA": {
                returnEx = new SQLSyntaxErrorException(msg, sqlState, errorCode, cause);
                break;
            }
            case "25":
            case "28": {
                returnEx = new SQLInvalidAuthorizationSpecException(msg, sqlState, errorCode, cause);
                break;
            }
            case "21":
            case "23": {
                returnEx = new SQLIntegrityConstraintViolationException(msg, sqlState, errorCode, cause);
                break;
            }
            case "08": {
                returnEx = new SQLNonTransientConnectionException(msg, sqlState, errorCode, cause);
                break;
            }
            case "40": {
                returnEx = new SQLTransactionRollbackException(msg, sqlState, errorCode, cause);
                break;
            }
            case "HY": {
                returnEx = new SQLException(msg, sqlState, errorCode, cause);
                break;
            }
            default: {
                returnEx = new SQLTransientConnectionException(msg, sqlState, errorCode, cause);
                break;
            }
        }
        if (this.poolConnection != null) {
            if (this.statement != null && this.statement instanceof PreparedStatement) {
                this.poolConnection.fireStatementErrorOccurred((PreparedStatement)this.statement, returnEx);
            }
            if (returnEx instanceof SQLNonTransientConnectionException || returnEx instanceof SQLTransientConnectionException) {
                this.poolConnection.fireConnectionErrorOccurred(returnEx);
            }
        }
        return returnEx;
    }
    
    public SQLException notSupported(final String message) {
        return this.createException(message, "0A000", -1, null);
    }
    
    public SQLException create(final String message) {
        return this.createException(message, "42000", -1, null);
    }
    
    public SQLException create(final String message, final String sqlState) {
        return this.createException(message, sqlState, -1, null);
    }
    
    public SQLException create(final String message, final String sqlState, final Exception cause) {
        return this.createException(message, sqlState, -1, cause);
    }
    
    public SQLException create(final String message, final String sqlState, final int errorCode) {
        return this.createException(message, sqlState, errorCode, null);
    }
    
    public String getSql() {
        return null;
    }
    
    static {
        LOCK_DEADLOCK_ERROR_CODES = new HashSet<Integer>(Arrays.asList(1205, 1213, 1614));
    }
    
    public class SqlExceptionFactory extends ExceptionFactory
    {
        private final String sql;
        
        public SqlExceptionFactory(final Connection connection, final MariaDbPoolConnection poolConnection, final Configuration conf, final HostAddress hostAddress, final long threadId, final Statement statement, final String sql) {
            super(connection, poolConnection, conf, hostAddress, threadId, statement, null);
            this.sql = sql;
        }
        
        @Override
        public String getSql() {
            return this.sql;
        }
    }
}
