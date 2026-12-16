// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.result.SimpleResult;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.sql.SQLWarning;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.result.ResultWithGeneratedKeys;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.h2.message.TraceObject;

public class JdbcStatement extends TraceObject implements Statement, JdbcStatementBackwardsCompat
{
    protected JdbcConnection conn;
    protected Session session;
    protected JdbcResultSet resultSet;
    protected long maxRows;
    protected int fetchSize;
    protected long updateCount;
    protected JdbcResultSet generatedKeys;
    protected final int resultSetType;
    protected final int resultSetConcurrency;
    private volatile CommandInterface executingCommand;
    private ArrayList<String> batchCommands;
    private boolean escapeProcessing;
    private volatile boolean cancelled;
    private boolean closeOnCompletion;
    
    JdbcStatement(final JdbcConnection conn, final int n, final int resultSetType, final int resultSetConcurrency) {
        this.fetchSize = SysProperties.SERVER_RESULT_SET_FETCH_SIZE;
        this.escapeProcessing = true;
        this.conn = conn;
        this.session = conn.getSession();
        this.setTrace(this.session.getTrace(), 8, n);
        this.resultSetType = resultSetType;
        this.resultSetConcurrency = resultSetConcurrency;
    }
    
    @Override
    public ResultSet executeQuery(String translateSQL) throws SQLException {
        try {
            final int nextId = TraceObject.getNextId(4);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("ResultSet", 4, nextId, "executeQuery(" + TraceObject.quote(translateSQL) + ')');
            }
            synchronized (this.session) {
                this.checkClosed();
                this.closeOldResultSet();
                translateSQL = JdbcConnection.translateSQL(translateSQL, this.escapeProcessing);
                final CommandInterface prepareCommand = this.conn.prepareCommand(translateSQL, this.fetchSize);
                boolean lazy = false;
                final boolean b = this.resultSetType != 1003;
                final boolean b2 = this.resultSetConcurrency == 1008;
                this.setExecutingStatement(prepareCommand);
                ResultInterface executeQuery;
                try {
                    executeQuery = prepareCommand.executeQuery(this.maxRows, b);
                    lazy = executeQuery.isLazy();
                }
                finally {
                    if (!lazy) {
                        this.setExecutingStatement(null);
                    }
                }
                if (!lazy) {
                    prepareCommand.close();
                }
                this.resultSet = new JdbcResultSet(this.conn, this, prepareCommand, executeQuery, nextId, b, b2, false);
            }
            return this.resultSet;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final int executeUpdate(final String s) throws SQLException {
        try {
            this.debugCodeCall("executeUpdate", s);
            final long executeUpdateInternal = this.executeUpdateInternal(s, null);
            return (executeUpdateInternal <= 2147483647L) ? ((int)executeUpdateInternal) : -2;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final long executeLargeUpdate(final String s) throws SQLException {
        try {
            this.debugCodeCall("executeLargeUpdate", s);
            return this.executeUpdateInternal(s, null);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private long executeUpdateInternal(String translateSQL, final Object o) {
        if (this.getClass() != JdbcStatement.class) {
            throw DbException.get(90130);
        }
        this.checkClosed();
        this.closeOldResultSet();
        translateSQL = JdbcConnection.translateSQL(translateSQL, this.escapeProcessing);
        final CommandInterface prepareCommand = this.conn.prepareCommand(translateSQL, this.fetchSize);
        synchronized (this.session) {
            this.setExecutingStatement(prepareCommand);
            try {
                final ResultWithGeneratedKeys executeUpdate = prepareCommand.executeUpdate(o);
                this.updateCount = executeUpdate.getUpdateCount();
                final ResultInterface generatedKeys = executeUpdate.getGeneratedKeys();
                if (generatedKeys != null) {
                    this.generatedKeys = new JdbcResultSet(this.conn, this, prepareCommand, generatedKeys, TraceObject.getNextId(4), true, false, false);
                }
            }
            finally {
                this.setExecutingStatement(null);
            }
        }
        prepareCommand.close();
        return this.updateCount;
    }
    
    @Override
    public final boolean execute(final String s) throws SQLException {
        try {
            this.debugCodeCall("execute", s);
            return this.executeInternal(s, false);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private boolean executeInternal(String translateSQL, final Object o) {
        if (this.getClass() != JdbcStatement.class) {
            throw DbException.get(90130);
        }
        final int nextId = TraceObject.getNextId(4);
        this.checkClosed();
        this.closeOldResultSet();
        translateSQL = JdbcConnection.translateSQL(translateSQL, this.escapeProcessing);
        final CommandInterface prepareCommand = this.conn.prepareCommand(translateSQL, this.fetchSize);
        boolean lazy = false;
        boolean b;
        synchronized (this.session) {
            this.setExecutingStatement(prepareCommand);
            try {
                if (prepareCommand.isQuery()) {
                    b = true;
                    final boolean b2 = this.resultSetType != 1003;
                    final boolean b3 = this.resultSetConcurrency == 1008;
                    final ResultInterface executeQuery = prepareCommand.executeQuery(this.maxRows, b2);
                    lazy = executeQuery.isLazy();
                    this.resultSet = new JdbcResultSet(this.conn, this, prepareCommand, executeQuery, nextId, b2, b3, false);
                }
                else {
                    b = false;
                    final ResultWithGeneratedKeys executeUpdate = prepareCommand.executeUpdate(o);
                    this.updateCount = executeUpdate.getUpdateCount();
                    final ResultInterface generatedKeys = executeUpdate.getGeneratedKeys();
                    if (generatedKeys != null) {
                        this.generatedKeys = new JdbcResultSet(this.conn, this, prepareCommand, generatedKeys, nextId, true, false, false);
                    }
                }
            }
            finally {
                if (!lazy) {
                    this.setExecutingStatement(null);
                }
            }
        }
        if (!lazy) {
            prepareCommand.close();
        }
        return b;
    }
    
    @Override
    public ResultSet getResultSet() throws SQLException {
        try {
            this.checkClosed();
            if (this.resultSet != null) {
                this.debugCodeAssign("ResultSet", 4, this.resultSet.getTraceId(), "getResultSet()");
            }
            else {
                this.debugCodeCall("getResultSet");
            }
            return this.resultSet;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final int getUpdateCount() throws SQLException {
        try {
            this.debugCodeCall("getUpdateCount");
            this.checkClosed();
            return (this.updateCount <= 2147483647L) ? ((int)this.updateCount) : -2;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final long getLargeUpdateCount() throws SQLException {
        try {
            this.debugCodeCall("getLargeUpdateCount");
            this.checkClosed();
            return this.updateCount;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void close() throws SQLException {
        try {
            this.debugCodeCall("close");
            this.closeInternal();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private void closeInternal() {
        synchronized (this.session) {
            this.closeOldResultSet();
            if (this.conn != null) {
                this.conn = null;
            }
        }
    }
    
    @Override
    public Connection getConnection() {
        this.debugCodeCall("getConnection");
        return this.conn;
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
    public void setCursorName(final String s) throws SQLException {
        try {
            this.debugCodeCall("setCursorName", s);
            this.checkClosed();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setFetchDirection(final int n) throws SQLException {
        try {
            this.debugCodeCall("setFetchDirection", n);
            this.checkClosed();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getFetchDirection() throws SQLException {
        try {
            this.debugCodeCall("getFetchDirection");
            this.checkClosed();
            return 1000;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getMaxRows() throws SQLException {
        try {
            this.debugCodeCall("getMaxRows");
            this.checkClosed();
            return (this.maxRows <= 2147483647L) ? ((int)this.maxRows) : 0;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public long getLargeMaxRows() throws SQLException {
        try {
            this.debugCodeCall("getLargeMaxRows");
            this.checkClosed();
            return this.maxRows;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setMaxRows(final int i) throws SQLException {
        try {
            this.debugCodeCall("setMaxRows", i);
            this.checkClosed();
            if (i < 0) {
                throw DbException.getInvalidValueException("maxRows", i);
            }
            this.maxRows = i;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setLargeMaxRows(final long n) throws SQLException {
        try {
            this.debugCodeCall("setLargeMaxRows", n);
            this.checkClosed();
            if (n < 0L) {
                throw DbException.getInvalidValueException("maxRows", n);
            }
            this.maxRows = n;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setFetchSize(int server_RESULT_SET_FETCH_SIZE) throws SQLException {
        try {
            this.debugCodeCall("setFetchSize", server_RESULT_SET_FETCH_SIZE);
            this.checkClosed();
            if (server_RESULT_SET_FETCH_SIZE < 0 || (server_RESULT_SET_FETCH_SIZE > 0 && this.maxRows > 0L && server_RESULT_SET_FETCH_SIZE > this.maxRows)) {
                throw DbException.getInvalidValueException("rows", server_RESULT_SET_FETCH_SIZE);
            }
            if (server_RESULT_SET_FETCH_SIZE == 0) {
                server_RESULT_SET_FETCH_SIZE = SysProperties.SERVER_RESULT_SET_FETCH_SIZE;
            }
            this.fetchSize = server_RESULT_SET_FETCH_SIZE;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getFetchSize() throws SQLException {
        try {
            this.debugCodeCall("getFetchSize");
            this.checkClosed();
            return this.fetchSize;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getResultSetConcurrency() throws SQLException {
        try {
            this.debugCodeCall("getResultSetConcurrency");
            this.checkClosed();
            return this.resultSetConcurrency;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getResultSetType() throws SQLException {
        try {
            this.debugCodeCall("getResultSetType");
            this.checkClosed();
            return this.resultSetType;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getMaxFieldSize() throws SQLException {
        try {
            this.debugCodeCall("getMaxFieldSize");
            this.checkClosed();
            return 0;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setMaxFieldSize(final int n) throws SQLException {
        try {
            this.debugCodeCall("setMaxFieldSize", n);
            this.checkClosed();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setEscapeProcessing(final boolean b) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setEscapeProcessing(" + b + ')');
            }
            this.checkClosed();
            this.escapeProcessing = b;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void cancel() throws SQLException {
        try {
            this.debugCodeCall("cancel");
            this.checkClosed();
            final CommandInterface executingCommand = this.executingCommand;
            try {
                if (executingCommand != null) {
                    executingCommand.cancel();
                    this.cancelled = true;
                }
            }
            finally {
                this.setExecutingStatement(null);
            }
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Override
    public int getQueryTimeout() throws SQLException {
        try {
            this.debugCodeCall("getQueryTimeout");
            this.checkClosed();
            return this.conn.getQueryTimeout();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setQueryTimeout(final int n) throws SQLException {
        try {
            this.debugCodeCall("setQueryTimeout", n);
            this.checkClosed();
            if (n < 0) {
                throw DbException.getInvalidValueException("seconds", n);
            }
            this.conn.setQueryTimeout(n);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void addBatch(String translateSQL) throws SQLException {
        try {
            this.debugCodeCall("addBatch", translateSQL);
            this.checkClosed();
            translateSQL = JdbcConnection.translateSQL(translateSQL, this.escapeProcessing);
            if (this.batchCommands == null) {
                this.batchCommands = Utils.newSmallArrayList();
            }
            this.batchCommands.add(translateSQL);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void clearBatch() throws SQLException {
        try {
            this.debugCodeCall("clearBatch");
            this.checkClosed();
            this.batchCommands = null;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int[] executeBatch() throws SQLException {
        try {
            this.debugCodeCall("executeBatch");
            this.checkClosed();
            if (this.batchCommands == null) {
                this.batchCommands = new ArrayList<String>();
            }
            final int size = this.batchCommands.size();
            final int[] array = new int[size];
            final SQLException ex = new SQLException();
            for (int i = 0; i < size; ++i) {
                final long executeBatchElement = this.executeBatchElement(this.batchCommands.get(i), ex);
                array[i] = ((executeBatchElement <= 2147483647L) ? ((int)executeBatchElement) : -2);
            }
            this.batchCommands = null;
            final SQLException nextException = ex.getNextException();
            if (nextException != null) {
                throw new JdbcBatchUpdateException(nextException, array);
            }
            return array;
        }
        catch (final Exception ex2) {
            throw this.logAndConvert(ex2);
        }
    }
    
    @Override
    public long[] executeLargeBatch() throws SQLException {
        try {
            this.debugCodeCall("executeLargeBatch");
            this.checkClosed();
            if (this.batchCommands == null) {
                this.batchCommands = new ArrayList<String>();
            }
            final int size = this.batchCommands.size();
            final long[] array = new long[size];
            final SQLException ex = new SQLException();
            for (int i = 0; i < size; ++i) {
                array[i] = this.executeBatchElement(this.batchCommands.get(i), ex);
            }
            this.batchCommands = null;
            final SQLException nextException = ex.getNextException();
            if (nextException != null) {
                throw new JdbcBatchUpdateException(nextException, array);
            }
            return array;
        }
        catch (final Exception ex2) {
            throw this.logAndConvert(ex2);
        }
    }
    
    private long executeBatchElement(final String s, final SQLException ex) {
        long executeUpdateInternal;
        try {
            executeUpdateInternal = this.executeUpdateInternal(s, null);
        }
        catch (final Exception ex2) {
            ex.setNextException(this.logAndConvert(ex2));
            executeUpdateInternal = -3L;
        }
        return executeUpdateInternal;
    }
    
    @Override
    public ResultSet getGeneratedKeys() throws SQLException {
        try {
            final int n = (this.generatedKeys != null) ? this.generatedKeys.getTraceId() : TraceObject.getNextId(4);
            if (this.isDebugEnabled()) {
                this.debugCodeAssign("ResultSet", 4, n, "getGeneratedKeys()");
            }
            this.checkClosed();
            if (this.generatedKeys == null) {
                this.generatedKeys = new JdbcResultSet(this.conn, this, null, new SimpleResult(), n, true, false, false);
            }
            return this.generatedKeys;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean getMoreResults() throws SQLException {
        try {
            this.debugCodeCall("getMoreResults");
            this.checkClosed();
            this.closeOldResultSet();
            return false;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean getMoreResults(final int i) throws SQLException {
        try {
            this.debugCodeCall("getMoreResults", i);
            switch (i) {
                case 1:
                case 3: {
                    this.checkClosed();
                    this.closeOldResultSet();
                    break;
                }
                case 2: {
                    break;
                }
                default: {
                    throw DbException.getInvalidValueException("current", i);
                }
            }
            return false;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final int executeUpdate(final String s, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("executeUpdate(" + TraceObject.quote(s) + ", " + i + ')');
            }
            final long executeUpdateInternal = this.executeUpdateInternal(s, i == 1);
            return (executeUpdateInternal <= 2147483647L) ? ((int)executeUpdateInternal) : -2;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final long executeLargeUpdate(final String s, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("executeLargeUpdate(" + TraceObject.quote(s) + ", " + i + ')');
            }
            return this.executeUpdateInternal(s, i == 1);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final int executeUpdate(final String s, final int[] array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("executeUpdate(" + TraceObject.quote(s) + ", " + TraceObject.quoteIntArray(array) + ')');
            }
            final long executeUpdateInternal = this.executeUpdateInternal(s, array);
            return (executeUpdateInternal <= 2147483647L) ? ((int)executeUpdateInternal) : -2;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final long executeLargeUpdate(final String s, final int[] array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("executeLargeUpdate(" + TraceObject.quote(s) + ", " + TraceObject.quoteIntArray(array) + ')');
            }
            return this.executeUpdateInternal(s, array);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final int executeUpdate(final String s, final String[] array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("executeUpdate(" + TraceObject.quote(s) + ", " + TraceObject.quoteArray(array) + ')');
            }
            final long executeUpdateInternal = this.executeUpdateInternal(s, array);
            return (executeUpdateInternal <= 2147483647L) ? ((int)executeUpdateInternal) : -2;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final long executeLargeUpdate(final String s, final String[] array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("executeLargeUpdate(" + TraceObject.quote(s) + ", " + TraceObject.quoteArray(array) + ')');
            }
            return this.executeUpdateInternal(s, array);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final boolean execute(final String s, final int i) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("execute(" + TraceObject.quote(s) + ", " + i + ')');
            }
            return this.executeInternal(s, i == 1);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final boolean execute(final String s, final int[] array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("execute(" + TraceObject.quote(s) + ", " + TraceObject.quoteIntArray(array) + ')');
            }
            return this.executeInternal(s, array);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public final boolean execute(final String s, final String[] array) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("execute(" + TraceObject.quote(s) + ", " + TraceObject.quoteArray(array) + ')');
            }
            return this.executeInternal(s, array);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public int getResultSetHoldability() throws SQLException {
        try {
            this.debugCodeCall("getResultSetHoldability");
            this.checkClosed();
            return 1;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void closeOnCompletion() throws SQLException {
        try {
            this.debugCodeCall("closeOnCompletion");
            this.checkClosed();
            this.closeOnCompletion = true;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public boolean isCloseOnCompletion() throws SQLException {
        try {
            this.debugCodeCall("isCloseOnCompletion");
            this.checkClosed();
            return this.closeOnCompletion;
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    void closeIfCloseOnCompletion() {
        if (this.closeOnCompletion) {
            try {
                this.closeInternal();
            }
            catch (final Exception ex) {
                this.logAndConvert(ex);
            }
        }
    }
    
    void checkClosed() {
        if (this.conn == null) {
            throw DbException.get(90007);
        }
        this.conn.checkClosed();
    }
    
    protected void closeOldResultSet() {
        try {
            if (this.resultSet != null) {
                this.resultSet.closeInternal(true);
            }
            if (this.generatedKeys != null) {
                this.generatedKeys.closeInternal(true);
            }
        }
        finally {
            this.cancelled = false;
            this.resultSet = null;
            this.updateCount = -1L;
            this.generatedKeys = null;
        }
    }
    
    void setExecutingStatement(final CommandInterface executingCommand) {
        if (executingCommand == null) {
            this.conn.setExecutingStatement(null);
        }
        else {
            this.conn.setExecutingStatement(this);
        }
        this.executingCommand = executingCommand;
    }
    
    void onLazyResultSetClose(final CommandInterface commandInterface, final boolean b) {
        this.setExecutingStatement(null);
        commandInterface.stop();
        if (b) {
            commandInterface.close();
        }
    }
    
    @Override
    public boolean isClosed() throws SQLException {
        try {
            this.debugCodeCall("isClosed");
            return this.conn == null;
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
    
    @Override
    public boolean isPoolable() {
        this.debugCodeCall("isPoolable");
        return false;
    }
    
    @Override
    public void setPoolable(final boolean b) {
        if (this.isDebugEnabled()) {
            this.debugCode("setPoolable(" + b + ')');
        }
    }
    
    @Override
    public String enquoteIdentifier(final String str, final boolean b) throws SQLException {
        if (this.isSimpleIdentifier(str)) {
            return b ? ('\"' + str + '\"') : str;
        }
        try {
            final int length = str.length();
            if (length > 0) {
                if (str.charAt(0) == '\"') {
                    checkQuotes(str, 1, length);
                    return str;
                }
                if (str.startsWith("U&\"") || str.startsWith("u&\"")) {
                    checkQuotes(str, 3, length);
                    StringUtils.decodeUnicodeStringSQL(str, 92);
                    return str;
                }
            }
            return StringUtils.quoteIdentifier(str);
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    private static void checkQuotes(final String s, final int n, final int n2) {
        boolean b = true;
        for (int i = n; i < n2; ++i) {
            if (s.charAt(i) == '\"') {
                b = !b;
            }
            else if (!b) {
                throw DbException.get(42602, s);
            }
        }
        if (b) {
            throw DbException.get(42602, s);
        }
    }
    
    @Override
    public boolean isSimpleIdentifier(final String s) throws SQLException {
        Session.StaticSettings staticSettings;
        try {
            this.checkClosed();
            staticSettings = this.conn.getStaticSettings();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
        return ParserUtil.isSimpleIdentifier(s, staticSettings.databaseToUpper, staticSettings.databaseToLower);
    }
    
    @Override
    public String toString() {
        return this.getTraceObjectName();
    }
}
