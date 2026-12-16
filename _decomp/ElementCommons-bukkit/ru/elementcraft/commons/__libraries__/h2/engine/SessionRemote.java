// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.store.LobStorageInterface;
import ru.elementcraft.commons.__libraries__.h2.jdbc.meta.DatabaseMetaLegacy;
import ru.elementcraft.commons.__libraries__.h2.jdbc.meta.DatabaseMetaRemote;
import ru.elementcraft.commons.__libraries__.h2.jdbc.meta.DatabaseMeta;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.util.SmallLRUCache;
import ru.elementcraft.commons.__libraries__.h2.store.FileStore;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.command.CommandRemote;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.util.NetUtils;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.api.JavaObjectSerializer;
import ru.elementcraft.commons.__libraries__.h2.util.TempFileDeleter;
import ru.elementcraft.commons.__libraries__.h2.store.LobStorageFrontend;
import ru.elementcraft.commons.__libraries__.h2.api.DatabaseEventListener;
import ru.elementcraft.commons.__libraries__.h2.value.Transfer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.message.TraceSystem;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;

public final class SessionRemote extends Session implements DataHandler
{
    public static final int SESSION_PREPARE = 0;
    public static final int SESSION_CLOSE = 1;
    public static final int COMMAND_EXECUTE_QUERY = 2;
    public static final int COMMAND_EXECUTE_UPDATE = 3;
    public static final int COMMAND_CLOSE = 4;
    public static final int RESULT_FETCH_ROWS = 5;
    public static final int RESULT_RESET = 6;
    public static final int RESULT_CLOSE = 7;
    public static final int COMMAND_COMMIT = 8;
    public static final int CHANGE_ID = 9;
    public static final int COMMAND_GET_META_DATA = 10;
    public static final int SESSION_SET_ID = 12;
    public static final int SESSION_CANCEL_STATEMENT = 13;
    public static final int SESSION_CHECK_KEY = 14;
    public static final int SESSION_SET_AUTOCOMMIT = 15;
    public static final int SESSION_HAS_PENDING_TRANSACTION = 16;
    public static final int LOB_READ = 17;
    public static final int SESSION_PREPARE_READ_PARAMS2 = 18;
    public static final int GET_JDBC_META = 19;
    public static final int STATUS_ERROR = 0;
    public static final int STATUS_OK = 1;
    public static final int STATUS_CLOSED = 2;
    public static final int STATUS_OK_STATE_CHANGED = 3;
    private TraceSystem traceSystem;
    private Trace trace;
    private ArrayList<Transfer> transferList;
    private int nextId;
    private boolean autoCommit;
    private ConnectionInfo connectionInfo;
    private String databaseName;
    private String cipher;
    private byte[] fileEncryptionKey;
    private final Object lobSyncObject;
    private String sessionId;
    private int clientVersion;
    private boolean autoReconnect;
    private int lastReconnect;
    private Session embedded;
    private DatabaseEventListener eventListener;
    private LobStorageFrontend lobStorage;
    private boolean cluster;
    private TempFileDeleter tempFileDeleter;
    private JavaObjectSerializer javaObjectSerializer;
    private final CompareMode compareMode;
    private final boolean oldInformationSchema;
    private String currentSchemaName;
    private volatile DynamicSettings dynamicSettings;
    
    public SessionRemote(final ConnectionInfo connectionInfo) {
        this.transferList = Utils.newSmallArrayList();
        this.autoCommit = true;
        this.lobSyncObject = new Object();
        this.compareMode = CompareMode.getInstance(null, 0);
        this.connectionInfo = connectionInfo;
        this.oldInformationSchema = connectionInfo.getProperty("OLD_INFORMATION_SCHEMA", false);
    }
    
    @Override
    public ArrayList<String> getClusterServers() {
        final ArrayList list = new ArrayList();
        for (final Transfer transfer : this.transferList) {
            list.add(transfer.getSocket().getInetAddress().getHostAddress() + ":" + transfer.getSocket().getPort());
        }
        return list;
    }
    
    private Transfer initTransfer(final ConnectionInfo connectionInfo, final String s, final String s2) throws IOException {
        final Transfer transfer = new Transfer(this, NetUtils.createSocket(s2, 9092, connectionInfo.isSSL(), connectionInfo.getProperty("NETWORK_TIMEOUT", 0)));
        transfer.setSSL(connectionInfo.isSSL());
        transfer.init();
        transfer.writeInt(17);
        transfer.writeInt(20);
        transfer.writeString(s);
        transfer.writeString(connectionInfo.getOriginalURL());
        transfer.writeString(connectionInfo.getUserName());
        transfer.writeBytes(connectionInfo.getUserPasswordHash());
        transfer.writeBytes(connectionInfo.getFilePasswordHash());
        final String[] keys = connectionInfo.getKeys();
        transfer.writeInt(keys.length);
        for (final String s3 : keys) {
            transfer.writeString(s3).writeString(connectionInfo.getProperty(s3));
        }
        try {
            this.done(transfer);
            transfer.setVersion(this.clientVersion = transfer.readInt());
            if (connectionInfo.getFileEncryptionKey() != null) {
                transfer.writeBytes(connectionInfo.getFileEncryptionKey());
            }
            transfer.writeInt(12);
            transfer.writeString(this.sessionId);
            if (this.clientVersion >= 20) {
                TimeZoneProvider timeZoneProvider = connectionInfo.getTimeZone();
                if (timeZoneProvider == null) {
                    timeZoneProvider = DateTimeUtils.getTimeZone();
                }
                transfer.writeString(timeZoneProvider.getId());
            }
            this.done(transfer);
            this.autoCommit = transfer.readBoolean();
            return transfer;
        }
        catch (final DbException ex) {
            transfer.close();
            throw ex;
        }
    }
    
    @Override
    public boolean hasPendingTransaction() {
        int i = 0;
        int n = 0;
        while (i < this.transferList.size()) {
            final Transfer transfer = this.transferList.get(i);
            try {
                this.traceOperation("SESSION_HAS_PENDING_TRANSACTION", 0);
                transfer.writeInt(16);
                this.done(transfer);
                return transfer.readInt() != 0;
            }
            catch (final IOException ex) {
                this.removeServer(ex, i--, ++n);
                ++i;
                continue;
            }
            break;
        }
        return true;
    }
    
    @Override
    public void cancel() {
    }
    
    public void cancelStatement(final int n) {
        for (final Transfer transfer : this.transferList) {
            try {
                final Transfer openNewConnection = transfer.openNewConnection();
                openNewConnection.init();
                openNewConnection.writeInt(this.clientVersion);
                openNewConnection.writeInt(this.clientVersion);
                openNewConnection.writeString(null);
                openNewConnection.writeString(null);
                openNewConnection.writeString(this.sessionId);
                openNewConnection.writeInt(13);
                openNewConnection.writeInt(n);
                openNewConnection.close();
            }
            catch (final IOException ex) {
                this.trace.debug(ex, "could not cancel statement");
            }
        }
    }
    
    private void checkClusterDisableAutoCommit(final String str) {
        if (this.autoCommit && this.transferList.size() > 1) {
            this.setAutoCommitSend(false);
            this.prepareCommand("SET CLUSTER " + str, Integer.MAX_VALUE).executeUpdate(null);
            this.autoCommit = true;
            this.cluster = true;
        }
    }
    
    public int getClientVersion() {
        return this.clientVersion;
    }
    
    @Override
    public boolean getAutoCommit() {
        return this.autoCommit;
    }
    
    @Override
    public void setAutoCommit(final boolean b) {
        if (!this.cluster) {
            this.setAutoCommitSend(b);
        }
        this.autoCommit = b;
    }
    
    public void setAutoCommitFromServer(final boolean autoCommit) {
        if (this.cluster) {
            if (autoCommit) {
                this.setAutoCommitSend(false);
                this.autoCommit = true;
            }
        }
        else {
            this.autoCommit = autoCommit;
        }
    }
    
    private synchronized void setAutoCommitSend(final boolean b) {
        int i = 0;
        int n = 0;
        while (i < this.transferList.size()) {
            final Transfer transfer = this.transferList.get(i);
            try {
                this.traceOperation("SESSION_SET_AUTOCOMMIT", b ? 1 : 0);
                transfer.writeInt(15).writeBoolean(b);
                this.done(transfer);
            }
            catch (final IOException ex) {
                this.removeServer(ex, i--, ++n);
            }
            ++i;
        }
    }
    
    public void autoCommitIfCluster() {
        if (this.autoCommit && this.cluster) {
            int i = 0;
            int n = 0;
            while (i < this.transferList.size()) {
                final Transfer transfer = this.transferList.get(i);
                try {
                    this.traceOperation("COMMAND_COMMIT", 0);
                    transfer.writeInt(8);
                    this.done(transfer);
                }
                catch (final IOException ex) {
                    this.removeServer(ex, i--, ++n);
                }
                ++i;
            }
        }
    }
    
    private String getFilePrefix(final String str) {
        final StringBuilder sb = new StringBuilder(str);
        sb.append('/');
        for (int i = 0; i < this.databaseName.length(); ++i) {
            final char char1 = this.databaseName.charAt(i);
            if (Character.isLetterOrDigit(char1)) {
                sb.append(char1);
            }
            else {
                sb.append('_');
            }
        }
        return sb.toString();
    }
    
    public Session connectEmbeddedOrServer(final boolean b) {
        final ConnectionInfo connectionInfo = this.connectionInfo;
        if (connectionInfo.isRemote()) {
            this.connectServer(connectionInfo);
            return this;
        }
        final boolean property = connectionInfo.getProperty("AUTO_SERVER", false);
        ConnectionInfo clone = null;
        try {
            if (property) {
                clone = connectionInfo.clone();
                this.connectionInfo = connectionInfo.clone();
            }
            if (b) {
                connectionInfo.setProperty("OPEN_NEW", "true");
            }
            return Engine.createSession(connectionInfo);
        }
        catch (final Exception ex) {
            final DbException convert = DbException.convert(ex);
            if (convert.getErrorCode() == 90020 && property) {
                final String sql = ((JdbcException)convert.getSQLException()).getSQL();
                if (sql != null) {
                    clone.setServerKey(sql);
                    clone.removeProperty("OPEN_NEW", null);
                    this.connectServer(clone);
                    return this;
                }
            }
            throw convert;
        }
    }
    
    private void connectServer(final ConnectionInfo connectionInfo) {
        String s = connectionInfo.getName();
        if (s.startsWith("//")) {
            s = s.substring("//".length());
        }
        final int index = s.indexOf(47);
        if (index < 0) {
            throw connectionInfo.getFormatException();
        }
        this.databaseName = s.substring(index + 1);
        final String substring = s.substring(0, index);
        this.traceSystem = new TraceSystem(null);
        final String property = connectionInfo.getProperty(9, null);
        if (property != null) {
            final int int1 = Integer.parseInt(property);
            final String filePrefix = this.getFilePrefix(SysProperties.CLIENT_TRACE_DIRECTORY);
            try {
                this.traceSystem.setLevelFile(int1);
                if (int1 > 0 && int1 < 4) {
                    this.traceSystem.setFileName(FileUtils.createTempFile(filePrefix, ".trace.db", false));
                }
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, filePrefix);
            }
        }
        final String property2 = connectionInfo.getProperty(8, null);
        if (property2 != null) {
            this.traceSystem.setLevelSystemOut(Integer.parseInt(property2));
        }
        this.trace = this.traceSystem.getTrace(6);
        String quoteStringSQL = null;
        if (substring.indexOf(44) >= 0) {
            quoteStringSQL = StringUtils.quoteStringSQL(substring);
            connectionInfo.setProperty("CLUSTER", "TRUE");
        }
        this.autoReconnect = connectionInfo.getProperty("AUTO_RECONNECT", false);
        final boolean property3 = connectionInfo.getProperty("AUTO_SERVER", false);
        if (property3 && quoteStringSQL != null) {
            throw DbException.getUnsupportedException("autoServer && serverList != null");
        }
        this.autoReconnect |= property3;
        if (this.autoReconnect) {
            final String property4 = connectionInfo.getProperty("DATABASE_EVENT_LISTENER");
            if (property4 != null) {
                final String trim = StringUtils.trim(property4, true, true, "'");
                try {
                    this.eventListener = JdbcUtils.loadUserClass(trim).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                }
                catch (final Throwable t) {
                    throw DbException.convert(t);
                }
            }
        }
        this.cipher = connectionInfo.getProperty("CIPHER");
        if (this.cipher != null) {
            this.fileEncryptionKey = MathUtils.secureRandomBytes(32);
        }
        final String[] arraySplit = StringUtils.arraySplit(substring, ',', true);
        final int length = arraySplit.length;
        this.transferList.clear();
        this.sessionId = StringUtils.convertBytesToHex(MathUtils.secureRandomBytes(32));
        boolean b = false;
        try {
            for (final String str : arraySplit) {
                try {
                    this.transferList.add(this.initTransfer(connectionInfo, this.databaseName, str));
                }
                catch (final IOException obj) {
                    if (length == 1) {
                        throw DbException.get(90067, obj, obj + ": " + str);
                    }
                    b = true;
                }
            }
            this.checkClosed();
            if (b) {
                this.switchOffCluster();
            }
            this.checkClusterDisableAutoCommit(quoteStringSQL);
        }
        catch (final DbException ex2) {
            this.traceSystem.close();
            throw ex2;
        }
        this.getDynamicSettings();
    }
    
    private void switchOffCluster() {
        this.prepareCommand("SET CLUSTER ''", Integer.MAX_VALUE).executeUpdate(null);
    }
    
    public void removeServer(final IOException ex, final int index, final int n) {
        this.trace.debug(ex, "removing server because of exception");
        this.transferList.remove(index);
        if (this.transferList.isEmpty() && this.autoReconnect(n)) {
            return;
        }
        this.checkClosed();
        this.switchOffCluster();
    }
    
    @Override
    public synchronized CommandInterface prepareCommand(final String s, final int n) {
        this.checkClosed();
        return new CommandRemote(this, this.transferList, s, n);
    }
    
    private boolean autoReconnect(final int n) {
        if (!this.isClosed()) {
            return false;
        }
        if (!this.autoReconnect) {
            return false;
        }
        if (!this.cluster && !this.autoCommit) {
            return false;
        }
        if (n > SysProperties.MAX_RECONNECT) {
            return false;
        }
        ++this.lastReconnect;
        while (true) {
            try {
                this.embedded = this.connectEmbeddedOrServer(false);
            }
            catch (final DbException ex) {
                if (ex.getErrorCode() != 90135) {
                    throw ex;
                }
                try {
                    Thread.sleep(500L);
                }
                catch (final Exception ex2) {}
                continue;
            }
            break;
        }
        if (this.embedded == this) {
            this.embedded = null;
        }
        else {
            this.connectEmbeddedOrServer(true);
        }
        this.recreateSessionState();
        if (this.eventListener != null) {
            this.eventListener.setProgress(4, this.databaseName, n, SysProperties.MAX_RECONNECT);
        }
        return true;
    }
    
    public void checkClosed() {
        if (this.isClosed()) {
            throw DbException.get(90067, "session closed");
        }
    }
    
    @Override
    public void close() {
        RuntimeException ex = null;
        if (this.transferList != null) {
            synchronized (this) {
                for (final Transfer transfer : this.transferList) {
                    try {
                        this.traceOperation("SESSION_CLOSE", 0);
                        transfer.writeInt(1);
                        this.done(transfer);
                        transfer.close();
                    }
                    catch (final RuntimeException ex2) {
                        this.trace.error(ex2, "close");
                        ex = ex2;
                    }
                    catch (final Exception ex3) {
                        this.trace.error(ex3, "close");
                    }
                }
            }
            this.transferList = null;
        }
        this.traceSystem.close();
        if (this.embedded != null) {
            this.embedded.close();
            this.embedded = null;
        }
        if (ex != null) {
            throw ex;
        }
    }
    
    @Override
    public Trace getTrace() {
        return this.traceSystem.getTrace(6);
    }
    
    public int getNextId() {
        return this.nextId++;
    }
    
    public int getCurrentId() {
        return this.nextId;
    }
    
    public void done(final Transfer transfer) throws IOException {
        transfer.flush();
        final int int1 = transfer.readInt();
        switch (int1) {
            case 0: {
                throw readException(transfer);
            }
            case 1: {
                break;
            }
            case 2: {
                this.transferList = null;
                break;
            }
            case 3: {
                this.sessionStateChanged = true;
                this.currentSchemaName = null;
                this.dynamicSettings = null;
                break;
            }
            default: {
                throw DbException.get(90067, "unexpected status " + int1);
            }
        }
    }
    
    public static DbException readException(final Transfer transfer) throws IOException {
        final String string = transfer.readString();
        final String string2 = transfer.readString();
        final String string3 = transfer.readString();
        final int int1 = transfer.readInt();
        final SQLException jdbcSQLException = DbException.getJdbcSQLException(string2, string3, string, int1, null, transfer.readString());
        if (int1 == 90067) {
            throw new IOException(jdbcSQLException.toString(), jdbcSQLException);
        }
        return DbException.convert(jdbcSQLException);
    }
    
    public boolean isClustered() {
        return this.cluster;
    }
    
    @Override
    public boolean isClosed() {
        return this.transferList == null || this.transferList.isEmpty();
    }
    
    public void traceOperation(final String s, final int i) {
        if (this.trace.isDebugEnabled()) {
            this.trace.debug("{0} {1}", s, i);
        }
    }
    
    @Override
    public void checkPowerOff() {
    }
    
    @Override
    public void checkWritingAllowed() {
    }
    
    @Override
    public String getDatabasePath() {
        return "";
    }
    
    @Override
    public int getMaxLengthInplaceLob() {
        return SysProperties.LOB_CLIENT_MAX_SIZE_MEMORY;
    }
    
    @Override
    public FileStore openFile(final String s, final String s2, final boolean b) {
        if (b && !FileUtils.exists(s)) {
            throw DbException.get(90124, s);
        }
        FileStore fileStore;
        if (this.cipher == null) {
            fileStore = FileStore.open(this, s, s2);
        }
        else {
            fileStore = FileStore.open(this, s, s2, this.cipher, this.fileEncryptionKey, 0);
        }
        fileStore.setCheckedWriting(false);
        try {
            fileStore.init();
        }
        catch (final DbException ex) {
            fileStore.closeSilently();
            throw ex;
        }
        return fileStore;
    }
    
    @Override
    public DataHandler getDataHandler() {
        return this;
    }
    
    @Override
    public Object getLobSyncObject() {
        return this.lobSyncObject;
    }
    
    @Override
    public SmallLRUCache<String, String[]> getLobFileListCache() {
        return null;
    }
    
    public int getLastReconnect() {
        return this.lastReconnect;
    }
    
    @Override
    public TempFileDeleter getTempFileDeleter() {
        if (this.tempFileDeleter == null) {
            this.tempFileDeleter = TempFileDeleter.getInstance();
        }
        return this.tempFileDeleter;
    }
    
    @Override
    public LobStorageFrontend getLobStorage() {
        if (this.lobStorage == null) {
            this.lobStorage = new LobStorageFrontend(this);
        }
        return this.lobStorage;
    }
    
    @Override
    public synchronized int readLob(final long n, final byte[] array, final long n2, final byte[] array2, final int n3, int int1) {
        this.checkClosed();
        int i = 0;
        int n4 = 0;
        while (i < this.transferList.size()) {
            final Transfer transfer = this.transferList.get(i);
            try {
                this.traceOperation("LOB_READ", (int)n);
                transfer.writeInt(17);
                transfer.writeLong(n);
                transfer.writeBytes(array);
                transfer.writeLong(n2);
                transfer.writeInt(int1);
                this.done(transfer);
                int1 = transfer.readInt();
                if (int1 <= 0) {
                    return int1;
                }
                transfer.readBytes(array2, n3, int1);
                return int1;
            }
            catch (final IOException ex) {
                this.removeServer(ex, i--, ++n4);
                ++i;
                continue;
            }
            break;
        }
        return 1;
    }
    
    @Override
    public JavaObjectSerializer getJavaObjectSerializer() {
        if (this.dynamicSettings == null) {
            this.getDynamicSettings();
        }
        return this.javaObjectSerializer;
    }
    
    @Override
    public ValueLob addTemporaryLob(final ValueLob valueLob) {
        return valueLob;
    }
    
    @Override
    public CompareMode getCompareMode() {
        return this.compareMode;
    }
    
    @Override
    public boolean isRemote() {
        return true;
    }
    
    @Override
    public String getCurrentSchemaName() {
        String currentSchemaName = this.currentSchemaName;
        if (currentSchemaName == null) {
            synchronized (this) {
                try (final CommandInterface prepareCommand = this.prepareCommand("CALL SCHEMA()", 1);
                     final ResultInterface executeQuery = prepareCommand.executeQuery(1L, false)) {
                    executeQuery.next();
                    currentSchemaName = (this.currentSchemaName = executeQuery.currentRow()[0].getString());
                }
            }
        }
        return currentSchemaName;
    }
    
    @Override
    public synchronized void setCurrentSchemaName(final String currentSchemaName) {
        this.currentSchemaName = null;
        try (final CommandInterface prepareCommand = this.prepareCommand(StringUtils.quoteIdentifier(new StringBuilder("SET SCHEMA "), currentSchemaName).toString(), 0)) {
            prepareCommand.executeUpdate(null);
            this.currentSchemaName = currentSchemaName;
        }
    }
    
    @Override
    public void setNetworkConnectionInfo(final NetworkConnectionInfo networkConnectionInfo) {
    }
    
    @Override
    public IsolationLevel getIsolationLevel() {
        if (this.clientVersion >= 19) {
            try (final CommandInterface prepareCommand = this.prepareCommand(this.isOldInformationSchema() ? "SELECT ISOLATION_LEVEL FROM INFORMATION_SCHEMA.SESSIONS WHERE ID = SESSION_ID()" : "SELECT ISOLATION_LEVEL FROM INFORMATION_SCHEMA.SESSIONS WHERE SESSION_ID = SESSION_ID()", 1);
                 final ResultInterface executeQuery = prepareCommand.executeQuery(1L, false)) {
                executeQuery.next();
                return IsolationLevel.fromSql(executeQuery.currentRow()[0].getString());
            }
        }
        try (final CommandInterface prepareCommand2 = this.prepareCommand("CALL LOCK_MODE()", 1);
             final ResultInterface executeQuery2 = prepareCommand2.executeQuery(1L, false)) {
            executeQuery2.next();
            return IsolationLevel.fromLockMode(executeQuery2.currentRow()[0].getInt());
        }
    }
    
    @Override
    public void setIsolationLevel(final IsolationLevel isolationLevel) {
        if (this.clientVersion >= 19) {
            try (final CommandInterface prepareCommand = this.prepareCommand("SET SESSION CHARACTERISTICS AS TRANSACTION ISOLATION LEVEL " + isolationLevel.getSQL(), 0)) {
                prepareCommand.executeUpdate(null);
            }
        }
        else {
            try (final CommandInterface prepareCommand2 = this.prepareCommand("SET LOCK_MODE ?", 0)) {
                ((ParameterInterface)prepareCommand2.getParameters().get(0)).setValue(ValueInteger.get(isolationLevel.getLockMode()), false);
                prepareCommand2.executeUpdate(null);
            }
        }
    }
    
    @Override
    public StaticSettings getStaticSettings() {
        StaticSettings staticSettings = this.staticSettings;
        if (staticSettings == null) {
            boolean booleanValue = true;
            boolean booleanValue2 = false;
            boolean booleanValue3 = false;
            try (final CommandInterface settingsCommand = this.getSettingsCommand(" IN (?, ?, ?)")) {
                final ArrayList<? extends ParameterInterface> parameters = settingsCommand.getParameters();
                ((ParameterInterface)parameters.get(0)).setValue(ValueVarchar.get("DATABASE_TO_UPPER"), false);
                ((ParameterInterface)parameters.get(1)).setValue(ValueVarchar.get("DATABASE_TO_LOWER"), false);
                ((ParameterInterface)parameters.get(2)).setValue(ValueVarchar.get("CASE_INSENSITIVE_IDENTIFIERS"), false);
                try (final ResultInterface executeQuery = settingsCommand.executeQuery(0L, false)) {
                    while (executeQuery.next()) {
                        final Value[] currentRow = executeQuery.currentRow();
                        final String string = currentRow[1].getString();
                        final String string2 = currentRow[0].getString();
                        switch (string2) {
                            case "DATABASE_TO_UPPER": {
                                booleanValue = Boolean.valueOf(string);
                                continue;
                            }
                            case "DATABASE_TO_LOWER": {
                                booleanValue2 = Boolean.valueOf(string);
                                continue;
                            }
                            case "CASE_INSENSITIVE_IDENTIFIERS": {
                                booleanValue3 = Boolean.valueOf(string);
                                continue;
                            }
                        }
                    }
                }
            }
            if (this.clientVersion < 18) {
                booleanValue3 = !booleanValue;
            }
            staticSettings = (this.staticSettings = new StaticSettings(booleanValue, booleanValue2, booleanValue3));
        }
        return staticSettings;
    }
    
    @Override
    public DynamicSettings getDynamicSettings() {
        DynamicSettings dynamicSettings = this.dynamicSettings;
        if (dynamicSettings == null) {
            String name = Mode.ModeEnum.REGULAR.name();
            TimeZoneProvider timeZoneProvider = DateTimeUtils.getTimeZone();
            String s = null;
            try (final CommandInterface settingsCommand = this.getSettingsCommand(" IN (?, ?, ?)")) {
                final ArrayList<? extends ParameterInterface> parameters = settingsCommand.getParameters();
                ((ParameterInterface)parameters.get(0)).setValue(ValueVarchar.get("MODE"), false);
                ((ParameterInterface)parameters.get(1)).setValue(ValueVarchar.get("TIME ZONE"), false);
                ((ParameterInterface)parameters.get(2)).setValue(ValueVarchar.get("JAVA_OBJECT_SERIALIZER"), false);
                try (final ResultInterface executeQuery = settingsCommand.executeQuery(0L, false)) {
                    while (executeQuery.next()) {
                        final Value[] currentRow = executeQuery.currentRow();
                        final String string = currentRow[1].getString();
                        final String string2 = currentRow[0].getString();
                        switch (string2) {
                            case "MODE": {
                                name = string;
                                continue;
                            }
                            case "TIME ZONE": {
                                timeZoneProvider = TimeZoneProvider.ofId(string);
                                continue;
                            }
                            case "JAVA_OBJECT_SERIALIZER": {
                                s = string;
                                continue;
                            }
                        }
                    }
                }
            }
            Mode mode = Mode.getInstance(name);
            if (mode == null) {
                mode = Mode.getRegular();
            }
            dynamicSettings = (this.dynamicSettings = new DynamicSettings(mode, timeZoneProvider));
            final String trim;
            if (s != null && !(trim = s.trim()).isEmpty() && !trim.equals("null")) {
                try {
                    this.javaObjectSerializer = JdbcUtils.loadUserClass(trim).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                    return dynamicSettings;
                }
                catch (final Exception ex) {
                    throw DbException.convert(ex);
                }
            }
            this.javaObjectSerializer = null;
        }
        return dynamicSettings;
    }
    
    private CommandInterface getSettingsCommand(final String str) {
        return this.prepareCommand((this.isOldInformationSchema() ? "SELECT NAME, `VALUE` FROM INFORMATION_SCHEMA.SETTINGS WHERE NAME" : "SELECT SETTING_NAME, SETTING_VALUE FROM INFORMATION_SCHEMA.SETTINGS WHERE SETTING_NAME") + str, Integer.MAX_VALUE);
    }
    
    @Override
    public ValueTimestampTimeZone currentTimestamp() {
        return DateTimeUtils.currentTimestamp(this.getDynamicSettings().timeZone);
    }
    
    @Override
    public TimeZoneProvider currentTimeZone() {
        return this.getDynamicSettings().timeZone;
    }
    
    @Override
    public Mode getMode() {
        return this.getDynamicSettings().mode;
    }
    
    @Override
    public DatabaseMeta getDatabaseMeta() {
        return (this.clientVersion >= 20) ? new DatabaseMetaRemote(this, this.transferList) : new DatabaseMetaLegacy(this);
    }
    
    @Override
    public boolean isOldInformationSchema() {
        return this.oldInformationSchema || this.clientVersion < 20;
    }
    
    @Override
    public boolean zeroBasedEnums() {
        return false;
    }
}
