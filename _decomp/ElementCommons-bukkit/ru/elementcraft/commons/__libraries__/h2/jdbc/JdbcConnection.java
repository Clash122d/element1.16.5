// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import ru.elementcraft.commons.__libraries__.h2.api.JavaObjectSerializer;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import java.util.concurrent.Executor;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.sql.ClientInfoStatus;
import java.util.regex.Pattern;
import java.sql.SQLClientInfoException;
import java.util.Collections;
import java.util.Objects;
import java.sql.Struct;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter;
import java.sql.Array;
import java.sql.SQLXML;
import java.sql.NClob;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarbinary;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Savepoint;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.IsolationLevel;
import java.sql.SQLWarning;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.HashMap;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionRemote;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.engine.ConnectionInfo;
import java.util.Properties;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.util.CloseWatcher;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public class JdbcConnection extends TraceObject implements Connection, JdbcConnectionBackwardsCompat, CastDataProvider
{
    private static final String NUM_SERVERS = "numServers";
    private static final String PREFIX_SERVER = "server";
    private static boolean keepOpenStackTrace;
    private final String url;
    private final String user;
    private int holdability;
    private Session session;
    private CommandInterface commit;
    private CommandInterface rollback;
    private CommandInterface getReadOnly;
    private CommandInterface getGeneratedKeys;
    private CommandInterface setQueryTimeout;
    private CommandInterface getQueryTimeout;
    private int savepointId;
    private String catalog;
    private Statement executingStatement;
    private final CloseWatcher watcher;
    private int queryTimeoutCache;
    private Map<String, String> clientInfo;
    
    public JdbcConnection(final String s, final Properties properties, final String s2, final Object o, final boolean b) throws SQLException {
        this.holdability = 1;
        this.queryTimeoutCache = -1;
        try {
            final ConnectionInfo connectionInfo = new ConnectionInfo(s, properties, s2, o);
            if (b) {
                connectionInfo.setProperty("FORBID_CREATION", "TRUE");
            }
            final String baseDir = SysProperties.getBaseDir();
            if (baseDir != null) {
                connectionInfo.setBaseDir(baseDir);
            }
            this.session = new SessionRemote(connectionInfo).connectEmbeddedOrServer(false);
            this.setTrace(this.session.getTrace(), 1, TraceObject.getNextId(1));
            this.user = connectionInfo.getUserName();
            if (this.isInfoEnabled()) {
                this.trace.infoCode("Connection " + this.getTraceObjectName() + " = DriverManager.getConnection(" + TraceObject.quote(connectionInfo.getOriginalURL()) + ", " + TraceObject.quote(this.user) + ", \"\");");
            }
            this.url = connectionInfo.getURL();
            this.closeOld();
            this.watcher = CloseWatcher.register(this, this.session, JdbcConnection.keepOpenStackTrace);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    public JdbcConnection(final JdbcConnection jdbcConnection) {
        this.holdability = 1;
        this.queryTimeoutCache = -1;
        this.session = jdbcConnection.session;
        this.setTrace(this.session.getTrace(), 1, TraceObject.getNextId(1));
        this.user = jdbcConnection.user;
        this.url = jdbcConnection.url;
        this.catalog = jdbcConnection.catalog;
        this.commit = jdbcConnection.commit;
        this.getGeneratedKeys = jdbcConnection.getGeneratedKeys;
        this.getQueryTimeout = jdbcConnection.getQueryTimeout;
        this.getReadOnly = jdbcConnection.getReadOnly;
        this.rollback = jdbcConnection.rollback;
        this.watcher = null;
        if (jdbcConnection.clientInfo != null) {
            this.clientInfo = new HashMap<String, String>(jdbcConnection.clientInfo);
        }
    }
    
    public JdbcConnection(final Session session, final String user, final String url) {
        this.holdability = 1;
        this.queryTimeoutCache = -1;
        this.session = session;
        this.setTrace(session.getTrace(), 1, TraceObject.getNextId(1));
        this.user = user;
        this.url = url;
        this.watcher = null;
    }
    
    private void closeOld() {
        while (true) {
            final CloseWatcher pollUnclosed = CloseWatcher.pollUnclosed();
            if (pollUnclosed == null) {
                break;
            }
            try {
                pollUnclosed.getCloseable().close();
            }
            catch (final Exception ex) {
                this.trace.error(ex, "closing session");
            }
            JdbcConnection.keepOpenStackTrace = true;
            this.trace.error(DbException.get(90018), pollUnclosed.getOpenStackTrace());
        }
    }
    
    @Override
    public Statement createStatement() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(8);
            this.debugCodeAssign("Statement", 8, nextId, "createStatement()");
            this.checkClosed();
            return new JdbcStatement(this, nextId, 1003, 1007);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Statement createStatement(final int i, final int j) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(8);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("Statement", 8, nextId, "createStatement(" + i + ", " + j + ')');
            }
            checkTypeConcurrency(i, j);
            this.checkClosed();
            return new JdbcStatement(this, nextId, i, j);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Statement createStatement(final int i, final int j, final int k) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(8);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("Statement", 8, nextId, "createStatement(" + i + ", " + j + ", " + k + ')');
            }
            checkTypeConcurrency(i, j);
            checkHoldability(k);
            this.checkClosed();
            return new JdbcStatement(this, nextId, i, j);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(String translateSQL) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(3);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("PreparedStatement", 3, nextId, "prepareStatement(" + TraceObject.quote(translateSQL) + ')');
            }
            this.checkClosed();
            translateSQL = translateSQL(translateSQL);
            return new JdbcPreparedStatement(this, translateSQL, nextId, 1003, 1007, null);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public DatabaseMetaData getMetaData() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(2);
            this.debugCodeAssign("DatabaseMetaData", 2, nextId, "getMetaData()");
            this.checkClosed();
            return new JdbcDatabaseMetaData(this, this.trace, nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    public Session getSession() {
        return this.session;
    }
    
    @Override
    public synchronized void close() throws SQLException {
        try {
            this.debugCodeCall("close");
            if (this.session == null) {
                return;
            }
            CloseWatcher.unregister(this.watcher);
            this.session.cancel();
            synchronized (this.session) {
                if (this.executingStatement != null) {
                    try {
                        this.executingStatement.cancel();
                    }
                    catch (final NullPointerException | SQLException ex) {}
                }
                try {
                    if (!this.session.isClosed()) {
                        try {
                            if (this.session.hasPendingTransaction()) {
                                try {
                                    this.rollbackInternal();
                                }
                                catch (final DbException ex2) {
                                    if (ex2.getErrorCode() != 90067 && ex2.getErrorCode() != 90098) {
                                        throw ex2;
                                    }
                                }
                            }
                            this.closePreparedCommands();
                        }
                        finally {
                            this.session.close();
                        }
                    }
                }
                finally {
                    this.session = null;
                }
            }
        }
        catch (final Throwable t) {
            throw this.logAndConvert(t);
        }
    }
    
    private void closePreparedCommands() {
        this.commit = closeAndSetNull(this.commit);
        this.rollback = closeAndSetNull(this.rollback);
        this.getReadOnly = closeAndSetNull(this.getReadOnly);
        this.getGeneratedKeys = closeAndSetNull(this.getGeneratedKeys);
        this.getQueryTimeout = closeAndSetNull(this.getQueryTimeout);
        this.setQueryTimeout = closeAndSetNull(this.setQueryTimeout);
    }
    
    private static CommandInterface closeAndSetNull(final CommandInterface commandInterface) {
        if (commandInterface != null) {
            commandInterface.close();
        }
        return null;
    }
    
    @Override
    public synchronized void setAutoCommit(final boolean b) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setAutoCommit(" + b + ')');
            }
            this.checkClosed();
            synchronized (this.session) {
                if (b && !this.session.getAutoCommit()) {
                    this.commit();
                }
                this.session.setAutoCommit(b);
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public synchronized boolean getAutoCommit() throws SQLException {
        try {
            this.checkClosed();
            this.debugCodeCall("getAutoCommit");
            return this.session.getAutoCommit();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public synchronized void commit() throws SQLException {
        try {
            this.debugCodeCall("commit");
            this.checkClosed();
            if (SysProperties.FORCE_AUTOCOMMIT_OFF_ON_COMMIT && this.getAutoCommit()) {
                throw DbException.get(90147, "commit()");
            }
            (this.commit = this.prepareCommand("COMMIT", this.commit)).executeUpdate(null);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public synchronized void rollback() throws SQLException {
        try {
            this.debugCodeCall("rollback");
            this.checkClosed();
            if (SysProperties.FORCE_AUTOCOMMIT_OFF_ON_COMMIT && this.getAutoCommit()) {
                throw DbException.get(90147, "rollback()");
            }
            this.rollbackInternal();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isClosed() throws SQLException {
        try {
            this.debugCodeCall("isClosed");
            return this.session == null || this.session.isClosed();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String nativeSQL(final String s) throws SQLException {
        try {
            this.debugCodeCall("nativeSQL", s);
            this.checkClosed();
            return translateSQL(s);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setReadOnly(final boolean b) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setReadOnly(" + b + ')');
            }
            this.checkClosed();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isReadOnly() throws SQLException {
        try {
            this.debugCodeCall("isReadOnly");
            this.checkClosed();
            this.getReadOnly = this.prepareCommand("CALL READONLY()", this.getReadOnly);
            final ResultInterface executeQuery = this.getReadOnly.executeQuery(0L, false);
            executeQuery.next();
            return executeQuery.currentRow()[0].getBoolean();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setCatalog(final String s) throws SQLException {
        try {
            this.debugCodeCall("setCatalog", s);
            this.checkClosed();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getCatalog() throws SQLException {
        try {
            this.debugCodeCall("getCatalog");
            this.checkClosed();
            if (this.catalog == null) {
                final CommandInterface prepareCommand = this.prepareCommand("CALL DATABASE()", Integer.MAX_VALUE);
                final ResultInterface executeQuery = prepareCommand.executeQuery(0L, false);
                executeQuery.next();
                this.catalog = executeQuery.currentRow()[0].getString();
                prepareCommand.close();
            }
            return this.catalog;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public SQLWarning getWarnings() throws SQLException {
        try {
            this.debugCodeCall("getWarnings");
            this.checkClosed();
            return null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void clearWarnings() throws SQLException {
        try {
            this.debugCodeCall("clearWarnings");
            this.checkClosed();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(String translateSQL, final int i, final int j) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(3);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("PreparedStatement", 3, nextId, "prepareStatement(" + TraceObject.quote(translateSQL) + ", " + i + ", " + j + ')');
            }
            checkTypeConcurrency(i, j);
            this.checkClosed();
            translateSQL = translateSQL(translateSQL);
            return new JdbcPreparedStatement(this, translateSQL, nextId, i, j, null);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setTransactionIsolation(final int n) throws SQLException {
        try {
            this.debugCodeCall("setTransactionIsolation", n);
            this.checkClosed();
            if (!this.getAutoCommit()) {
                this.commit();
            }
            this.session.setIsolationLevel(IsolationLevel.fromJdbc(n));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    void setQueryTimeout(final int queryTimeoutCache) throws SQLException {
        try {
            this.debugCodeCall("setQueryTimeout", queryTimeoutCache);
            this.checkClosed();
            this.setQueryTimeout = this.prepareCommand("SET QUERY_TIMEOUT ?", this.setQueryTimeout);
            ((ParameterInterface)this.setQueryTimeout.getParameters().get(0)).setValue(ValueInteger.get(queryTimeoutCache * 1000), false);
            this.setQueryTimeout.executeUpdate(null);
            this.queryTimeoutCache = queryTimeoutCache;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    int getQueryTimeout() throws SQLException {
        try {
            if (this.queryTimeoutCache == -1) {
                this.checkClosed();
                this.getQueryTimeout = this.prepareCommand(this.session.isOldInformationSchema() ? "SELECT `VALUE` FROM INFORMATION_SCHEMA.SETTINGS WHERE NAME=?" : "SELECT SETTING_VALUE FROM INFORMATION_SCHEMA.SETTINGS WHERE SETTING_NAME=?", this.getQueryTimeout);
                ((ParameterInterface)this.getQueryTimeout.getParameters().get(0)).setValue(ValueVarchar.get("QUERY_TIMEOUT"), false);
                final ResultInterface executeQuery = this.getQueryTimeout.executeQuery(0L, false);
                executeQuery.next();
                int int1 = executeQuery.currentRow()[0].getInt();
                executeQuery.close();
                if (int1 != 0) {
                    int1 = (int1 + 999) / 1000;
                }
                this.queryTimeoutCache = int1;
            }
            return this.queryTimeoutCache;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getTransactionIsolation() throws SQLException {
        try {
            this.debugCodeCall("getTransactionIsolation");
            this.checkClosed();
            return this.session.getIsolationLevel().getJdbc();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setHoldability(final int holdability) throws SQLException {
        try {
            this.debugCodeCall("setHoldability", holdability);
            this.checkClosed();
            checkHoldability(holdability);
            this.holdability = holdability;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getHoldability() throws SQLException {
        try {
            this.debugCodeCall("getHoldability");
            this.checkClosed();
            return this.holdability;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Map<String, Class<?>> getTypeMap() throws SQLException {
        try {
            this.debugCodeCall("getTypeMap");
            this.checkClosed();
            return null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setTypeMap(final Map<String, Class<?>> map) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setTypeMap(" + TraceObject.quoteMap(map) + ')');
            }
            checkMap(map);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public CallableStatement prepareCall(String translateSQL) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(0);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("CallableStatement", 0, nextId, "prepareCall(" + TraceObject.quote(translateSQL) + ')');
            }
            this.checkClosed();
            translateSQL = translateSQL(translateSQL);
            return new JdbcCallableStatement(this, translateSQL, nextId, 1003, 1007);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public CallableStatement prepareCall(String translateSQL, final int i, final int j) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(0);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("CallableStatement", 0, nextId, "prepareCall(" + TraceObject.quote(translateSQL) + ", " + i + ", " + j + ')');
            }
            checkTypeConcurrency(i, j);
            this.checkClosed();
            translateSQL = translateSQL(translateSQL);
            return new JdbcCallableStatement(this, translateSQL, nextId, i, j);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public CallableStatement prepareCall(String translateSQL, final int i, final int j, final int k) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(0);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("CallableStatement", 0, nextId, "prepareCall(" + TraceObject.quote(translateSQL) + ", " + i + ", " + j + ", " + k + ')');
            }
            checkTypeConcurrency(i, j);
            checkHoldability(k);
            this.checkClosed();
            translateSQL = translateSQL(translateSQL);
            return new JdbcCallableStatement(this, translateSQL, nextId, i, j);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Savepoint setSavepoint() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(6);
            this.debugCodeAssign("Savepoint", 6, nextId, "setSavepoint()");
            this.checkClosed();
            this.prepareCommand("SAVEPOINT " + JdbcSavepoint.getName(null, this.savepointId), Integer.MAX_VALUE).executeUpdate(null);
            final JdbcSavepoint jdbcSavepoint = new JdbcSavepoint(this, this.savepointId, null, this.trace, nextId);
            ++this.savepointId;
            return jdbcSavepoint;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Savepoint setSavepoint(final String s) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(6);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("Savepoint", 6, nextId, "setSavepoint(" + TraceObject.quote(s) + ')');
            }
            this.checkClosed();
            this.prepareCommand("SAVEPOINT " + JdbcSavepoint.getName(s, 0), Integer.MAX_VALUE).executeUpdate(null);
            return new JdbcSavepoint(this, 0, s, this.trace, nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void rollback(final Savepoint savepoint) throws SQLException {
        try {
            final JdbcSavepoint convertSavepoint = convertSavepoint(savepoint);
            if (this.isDebugEnabled()) {
                this.debugCode("rollback(" + convertSavepoint.getTraceObjectName() + ')');
            }
            this.checkClosed();
            convertSavepoint.rollback();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void releaseSavepoint(final Savepoint savepoint) throws SQLException {
        try {
            this.debugCode("releaseSavepoint(savepoint)");
            this.checkClosed();
            convertSavepoint(savepoint).release();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private static JdbcSavepoint convertSavepoint(final Savepoint obj) {
        if (!(obj instanceof JdbcSavepoint)) {
            throw DbException.get(90063, String.valueOf(obj));
        }
        return (JdbcSavepoint)obj;
    }
    
    @Override
    public PreparedStatement prepareStatement(String translateSQL, final int i, final int j, final int k) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(3);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("PreparedStatement", 3, nextId, "prepareStatement(" + TraceObject.quote(translateSQL) + ", " + i + ", " + j + ", " + k + ')');
            }
            checkTypeConcurrency(i, j);
            checkHoldability(k);
            this.checkClosed();
            translateSQL = translateSQL(translateSQL);
            return new JdbcPreparedStatement(this, translateSQL, nextId, i, j, null);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(String translateSQL, final int i) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(3);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("PreparedStatement", 3, nextId, "prepareStatement(" + TraceObject.quote(translateSQL) + ", " + i + ')');
            }
            this.checkClosed();
            translateSQL = translateSQL(translateSQL);
            return new JdbcPreparedStatement(this, translateSQL, nextId, 1003, 1007, i == 1);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(String translateSQL, final int[] array) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(3);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("PreparedStatement", 3, nextId, "prepareStatement(" + TraceObject.quote(translateSQL) + ", " + TraceObject.quoteIntArray(array) + ')');
            }
            this.checkClosed();
            translateSQL = translateSQL(translateSQL);
            return new JdbcPreparedStatement(this, translateSQL, nextId, 1003, 1007, array);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public PreparedStatement prepareStatement(String translateSQL, final String[] array) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(3);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("PreparedStatement", 3, nextId, "prepareStatement(" + TraceObject.quote(translateSQL) + ", " + TraceObject.quoteArray(array) + ')');
            }
            this.checkClosed();
            translateSQL = translateSQL(translateSQL);
            return new JdbcPreparedStatement(this, translateSQL, nextId, 1003, 1007, array);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    CommandInterface prepareCommand(final String s, final int n) {
        return this.session.prepareCommand(s, n);
    }
    
    private CommandInterface prepareCommand(final String s, final CommandInterface commandInterface) {
        return (commandInterface == null) ? this.session.prepareCommand(s, Integer.MAX_VALUE) : commandInterface;
    }
    
    private static int translateGetEnd(final String s, int n, final char c) {
        final int length = s.length();
        switch (c) {
            case '$': {
                if (n >= length - 1 || s.charAt(n + 1) != '$' || (n != 0 && s.charAt(n - 1) > ' ')) {
                    return n;
                }
                final int index = s.indexOf("$$", n + 2);
                if (index < 0) {
                    throw DbException.getSyntaxError(s, n);
                }
                return index + 1;
            }
            case '\'': {
                final int index2 = s.indexOf(39, n + 1);
                if (index2 < 0) {
                    throw DbException.getSyntaxError(s, n);
                }
                return index2;
            }
            case '\"': {
                final int index3 = s.indexOf(34, n + 1);
                if (index3 < 0) {
                    throw DbException.getSyntaxError(s, n);
                }
                return index3;
            }
            case '/': {
                checkRunOver(n + 1, length, s);
                if (s.charAt(n + 1) == '*') {
                    final int index4 = s.indexOf("*/", n + 2);
                    if (index4 < 0) {
                        throw DbException.getSyntaxError(s, n);
                    }
                    n = index4 + 1;
                }
                else if (s.charAt(n + 1) == '/') {
                    char char1;
                    for (n += 2; n < length && (char1 = s.charAt(n)) != '\r' && char1 != '\n'; ++n) {}
                }
                return n;
            }
            case '-': {
                checkRunOver(n + 1, length, s);
                if (s.charAt(n + 1) == '-') {
                    char char2;
                    for (n += 2; n < length && (char2 = s.charAt(n)) != '\r' && char2 != '\n'; ++n) {}
                }
                return n;
            }
            default: {
                throw DbException.getInternalError("c=" + c);
            }
        }
    }
    
    private static String translateSQL(final String s) {
        return translateSQL(s, true);
    }
    
    static String translateSQL(final String s, final boolean b) {
        if (s == null) {
            throw DbException.getInvalidValueException("SQL", null);
        }
        if (!b || s.indexOf(123) < 0) {
            return s;
        }
        return translateSQLImpl(s);
    }
    
    private static String translateSQLImpl(String s) {
        final int length = s.length();
        char[] charArray = null;
        int n = 0;
        for (int i = 0; i < length; ++i) {
            final char char1 = s.charAt(i);
            switch (char1) {
                case 34:
                case 39:
                case 45:
                case 47: {
                    i = translateGetEnd(s, i, char1);
                    break;
                }
                case 123: {
                    ++n;
                    if (charArray == null) {
                        charArray = s.toCharArray();
                    }
                    charArray[i] = ' ';
                    while (Character.isSpaceChar(charArray[i])) {
                        checkRunOver(++i, length, s);
                    }
                    final int n2 = i;
                    if (charArray[i] >= '0' && charArray[i] <= '9') {
                        charArray[i - 1] = '{';
                        while (true) {
                            checkRunOver(i, length, s);
                            final char c = charArray[i];
                            if (c == '}') {
                                break;
                            }
                            switch (c) {
                                case 34:
                                case 39:
                                case 45:
                                case 47: {
                                    i = translateGetEnd(s, i, c);
                                    break;
                                }
                            }
                            ++i;
                        }
                        --n;
                        break;
                    }
                    if (charArray[i] == '?') {
                        checkRunOver(++i, length, s);
                        while (Character.isSpaceChar(charArray[i])) {
                            checkRunOver(++i, length, s);
                        }
                        if (s.charAt(i) != '=') {
                            throw DbException.getSyntaxError(s, i, "=");
                        }
                        checkRunOver(++i, length, s);
                        while (Character.isSpaceChar(charArray[i])) {
                            checkRunOver(++i, length, s);
                        }
                    }
                    while (!Character.isSpaceChar(charArray[i])) {
                        checkRunOver(++i, length, s);
                    }
                    int j = 0;
                    if (found(s, n2, "fn")) {
                        j = 2;
                    }
                    else {
                        if (found(s, n2, "escape")) {
                            break;
                        }
                        if (found(s, n2, "call")) {
                            break;
                        }
                        if (found(s, n2, "oj")) {
                            j = 2;
                        }
                        else {
                            if (found(s, n2, "ts")) {
                                break;
                            }
                            if (found(s, n2, "t")) {
                                break;
                            }
                            if (found(s, n2, "d")) {
                                break;
                            }
                            if (found(s, n2, "params")) {
                                j = "params".length();
                            }
                        }
                    }
                    i = n2;
                    while (j > 0) {
                        charArray[i] = ' ';
                        ++i;
                        --j;
                    }
                    break;
                }
                case 125: {
                    if (--n < 0) {
                        throw DbException.getSyntaxError(s, i);
                    }
                    charArray[i] = ' ';
                    break;
                }
                case 36: {
                    i = translateGetEnd(s, i, char1);
                    break;
                }
            }
        }
        if (n != 0) {
            throw DbException.getSyntaxError(s, s.length() - 1);
        }
        if (charArray != null) {
            s = new String(charArray);
        }
        return s;
    }
    
    private static void checkRunOver(final int n, final int n2, final String s) {
        if (n >= n2) {
            throw DbException.getSyntaxError(s, n);
        }
    }
    
    private static boolean found(final String s, final int toffset, final String other) {
        return s.regionMatches(true, toffset, other, 0, other.length());
    }
    
    private static void checkTypeConcurrency(final int i, final int j) {
        switch (i) {
            case 1003:
            case 1004:
            case 1005: {
                switch (j) {
                    case 1007:
                    case 1008: {
                        return;
                    }
                    default: {
                        throw DbException.getInvalidValueException("resultSetConcurrency", j);
                    }
                }
                break;
            }
            default: {
                throw DbException.getInvalidValueException("resultSetType", i);
            }
        }
    }
    
    private static void checkHoldability(final int i) {
        if (i != 1 && i != 2) {
            throw DbException.getInvalidValueException("resultSetHoldability", i);
        }
    }
    
    protected void checkClosed() {
        if (this.session == null) {
            throw DbException.get(90007);
        }
        if (this.session.isClosed()) {
            throw DbException.get(90121);
        }
    }
    
    String getURL() {
        this.checkClosed();
        return this.url;
    }
    
    String getUser() {
        this.checkClosed();
        return this.user;
    }
    
    private void rollbackInternal() {
        (this.rollback = this.prepareCommand("ROLLBACK", this.rollback)).executeUpdate(null);
    }
    
    void setExecutingStatement(final Statement executingStatement) {
        this.executingStatement = executingStatement;
    }
    
    @Override
    public Clob createClob() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(10);
            this.debugCodeAssign("Clob", 10, nextId, "createClob()");
            this.checkClosed();
            return new JdbcClob(this, ValueVarchar.EMPTY, JdbcLob.State.NEW, nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Blob createBlob() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(9);
            this.debugCodeAssign("Blob", 9, nextId, "createClob()");
            this.checkClosed();
            return new JdbcBlob(this, ValueVarbinary.EMPTY, JdbcLob.State.NEW, nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public NClob createNClob() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(10);
            this.debugCodeAssign("NClob", 10, nextId, "createNClob()");
            this.checkClosed();
            return new JdbcClob(this, ValueVarchar.EMPTY, JdbcLob.State.NEW, nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public SQLXML createSQLXML() throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(17);
            this.debugCodeAssign("SQLXML", 17, nextId, "createSQLXML()");
            this.checkClosed();
            return new JdbcSQLXML(this, ValueVarchar.EMPTY, JdbcLob.State.NEW, nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Array createArrayOf(final String s, final Object[] array) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(16);
            this.debugCodeAssign("Array", 16, nextId, "createArrayOf()");
            this.checkClosed();
            return new JdbcArray(this, ValueToObjectConverter.objectToValue(this.session, array, 40), nextId);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Struct createStruct(final String s, final Object[] array) throws SQLException {
        throw this.unsupported("Struct");
    }
    
    @Override
    public synchronized boolean isValid(final int n) {
        try {
            this.debugCodeCall("isValid", n);
            if (this.session == null || this.session.isClosed()) {
                return false;
            }
            this.getTransactionIsolation();
            return true;
        }
        catch (final Exception ex) {
            this.logAndConvert(ex);
            return false;
        }
    }
    
    @Override
    public void setClientInfo(final String str, final String a) throws SQLClientInfoException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setClientInfo(" + TraceObject.quote(str) + ", " + TraceObject.quote(a) + ')');
            }
            this.checkClosed();
            if (Objects.equals(a, this.getClientInfo(str))) {
                return;
            }
            if (isInternalProperty(str)) {
                throw new SQLClientInfoException("Property name '" + str + " is used internally by H2.", Collections.emptyMap());
            }
            final Pattern supportedClientInfoPropertiesRegEx = this.getMode().supportedClientInfoPropertiesRegEx;
            if (supportedClientInfoPropertiesRegEx == null || !supportedClientInfoPropertiesRegEx.matcher(str).matches()) {
                throw new SQLClientInfoException("Client info name '" + str + "' not supported.", Collections.emptyMap());
            }
            if (this.clientInfo == null) {
                this.clientInfo = new HashMap<String, String>();
            }
            this.clientInfo.put(str, a);
        }
        catch (final Exception ex) {
            throw convertToClientInfoException(this.logAndConvert(ex));
        }
    }
    
    private static boolean isInternalProperty(final String anObject) {
        return "numServers".equals(anObject) || anObject.startsWith("server");
    }
    
    private static SQLClientInfoException convertToClientInfoException(final SQLException ex) {
        if (ex instanceof SQLClientInfoException) {
            return (SQLClientInfoException)ex;
        }
        return new SQLClientInfoException(ex.getMessage(), ex.getSQLState(), ex.getErrorCode(), null, null);
    }
    
    @Override
    public void setClientInfo(final Properties properties) throws SQLClientInfoException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setClientInfo(properties)");
            }
            this.checkClosed();
            if (this.clientInfo == null) {
                this.clientInfo = new HashMap<String, String>();
            }
            else {
                this.clientInfo.clear();
            }
            for (final Map.Entry entry : properties.entrySet()) {
                this.setClientInfo((String)entry.getKey(), (String)entry.getValue());
            }
        }
        catch (final Exception ex) {
            throw convertToClientInfoException(this.logAndConvert(ex));
        }
    }
    
    @Override
    public Properties getClientInfo() throws SQLException {
        try {
            this.debugCodeCall("getClientInfo");
            this.checkClosed();
            final ArrayList<String> clusterServers = this.session.getClusterServers();
            final Properties properties = new Properties();
            if (this.clientInfo != null) {
                for (final Map.Entry entry : this.clientInfo.entrySet()) {
                    properties.setProperty((String)entry.getKey(), (String)entry.getValue());
                }
            }
            properties.setProperty("numServers", Integer.toString(clusterServers.size()));
            for (int i = 0; i < clusterServers.size(); ++i) {
                properties.setProperty("server" + i, (String)clusterServers.get(i));
            }
            return properties;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getClientInfo(final String key) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCodeCall("getClientInfo", key);
            }
            this.checkClosed();
            if (key == null) {
                throw DbException.getInvalidValueException("name", null);
            }
            return this.getClientInfo().getProperty(key);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) throws SQLException {
        try {
            if (this.isWrapperFor(clazz)) {
                return (T)this;
            }
            throw DbException.getInvalidValueException("iface", clazz);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> clazz) throws SQLException {
        return clazz != null && clazz.isAssignableFrom(this.getClass());
    }
    
    Value createClob(final Reader reader, long n) {
        if (reader == null) {
            return ValueNull.INSTANCE;
        }
        if (n <= 0L) {
            n = -1L;
        }
        return this.session.addTemporaryLob(this.session.getDataHandler().getLobStorage().createClob(reader, n));
    }
    
    Value createBlob(final InputStream inputStream, long n) {
        if (inputStream == null) {
            return ValueNull.INSTANCE;
        }
        if (n <= 0L) {
            n = -1L;
        }
        return this.session.addTemporaryLob(this.session.getDataHandler().getLobStorage().createBlob(inputStream, n));
    }
    
    @Override
    public void setSchema(final String currentSchemaName) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCodeCall("setSchema", currentSchemaName);
            }
            this.checkClosed();
            this.session.setCurrentSchemaName(currentSchemaName);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public String getSchema() throws SQLException {
        try {
            this.debugCodeCall("getSchema");
            this.checkClosed();
            return this.session.getCurrentSchemaName();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void abort(final Executor executor) {
    }
    
    @Override
    public void setNetworkTimeout(final Executor executor, final int n) {
    }
    
    @Override
    public int getNetworkTimeout() {
        return 0;
    }
    
    static void checkMap(final Map<String, Class<?>> map) {
        if (map != null && map.size() > 0) {
            throw DbException.getUnsupportedException("map.size > 0");
        }
    }
    
    @Override
    public String toString() {
        return this.getTraceObjectName() + ": url=" + this.url + " user=" + this.user;
    }
    
    CompareMode getCompareMode() {
        return this.session.getDataHandler().getCompareMode();
    }
    
    @Override
    public Mode getMode() {
        return this.session.getMode();
    }
    
    public Session.StaticSettings getStaticSettings() {
        this.checkClosed();
        return this.session.getStaticSettings();
    }
    
    @Override
    public ValueTimestampTimeZone currentTimestamp() {
        final Session session = this.session;
        if (session == null) {
            throw DbException.get(90007);
        }
        return session.currentTimestamp();
    }
    
    @Override
    public TimeZoneProvider currentTimeZone() {
        final Session session = this.session;
        if (session == null) {
            throw DbException.get(90007);
        }
        return session.currentTimeZone();
    }
    
    @Override
    public JavaObjectSerializer getJavaObjectSerializer() {
        final Session session = this.session;
        if (session == null) {
            throw DbException.get(90007);
        }
        return session.getJavaObjectSerializer();
    }
    
    @Override
    public boolean zeroBasedEnums() {
        final Session session = this.session;
        if (session == null) {
            throw DbException.get(90007);
        }
        return session.zeroBasedEnums();
    }
}
