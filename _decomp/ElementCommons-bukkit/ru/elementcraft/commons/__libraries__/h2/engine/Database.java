// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.CaseInsensitiveConcurrentMap;
import ru.elementcraft.commons.__libraries__.h2.value.CaseInsensitiveMap;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.store.InDoubtTransaction;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.table.TableType;
import ru.elementcraft.commons.__libraries__.h2.table.TableSynonym;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.tools.DeleteDbFiles;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStoreException;
import ru.elementcraft.commons.__libraries__.h2.schema.TriggerObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;
import ru.elementcraft.commons.__libraries__.h2.util.NetUtils;
import java.sql.SQLException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.h2.store.FileStore;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateTableData;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.LobStorageMap;
import ru.elementcraft.commons.__libraries__.h2.command.dml.SetTypes;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.TransactionStore;
import ru.elementcraft.commons.__libraries__.h2.mode.PgCatalogSchema;
import ru.elementcraft.commons.__libraries__.h2.schema.InformationSchema;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.Collections;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.security.auth.Authenticator;
import ru.elementcraft.commons.__libraries__.h2.result.RowFactory;
import ru.elementcraft.commons.__libraries__.h2.api.JavaObjectSerializer;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.Store;
import ru.elementcraft.commons.__libraries__.h2.store.LobStorageInterface;
import ru.elementcraft.commons.__libraries__.h2.util.SourceCompiler;
import ru.elementcraft.commons.__libraries__.h2.util.TempFileDeleter;
import ru.elementcraft.commons.__libraries__.h2.table.TableLinkConnection;
import ru.elementcraft.commons.__libraries__.h2.tools.Server;
import ru.elementcraft.commons.__libraries__.h2.util.SmallLRUCache;
import ru.elementcraft.commons.__libraries__.h2.mode.DefaultNullOrdering;
import ru.elementcraft.commons.__libraries__.h2.api.DatabaseEventListener;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.h2.store.FileLockMethod;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.message.TraceSystem;
import ru.elementcraft.commons.__libraries__.h2.store.FileLock;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.h2.api.TableEngine;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;

public final class Database implements DataHandler, CastDataProvider
{
    private static int initialPowerOffCount;
    private static final boolean ASSERT;
    private static final ThreadLocal<SessionLocal> META_LOCK_DEBUGGING;
    private static final ThreadLocal<Database> META_LOCK_DEBUGGING_DB;
    private static final ThreadLocal<Throwable> META_LOCK_DEBUGGING_STACK;
    private static final SessionLocal[] EMPTY_SESSION_ARRAY;
    private static final String SYSTEM_USER_NAME = "DBA";
    private final boolean persistent;
    private final String databaseName;
    private final String databaseShortName;
    private final String databaseURL;
    private final String cipher;
    private final byte[] filePasswordHash;
    private final ConcurrentHashMap<String, RightOwner> usersAndRoles;
    private final ConcurrentHashMap<String, Setting> settings;
    private final ConcurrentHashMap<String, Schema> schemas;
    private final ConcurrentHashMap<String, Right> rights;
    private final ConcurrentHashMap<String, Comment> comments;
    private final HashMap<String, TableEngine> tableEngines;
    private final Set<SessionLocal> userSessions;
    private final AtomicReference<SessionLocal> exclusiveSession;
    private final BitSet objectIds;
    private final Object lobSyncObject;
    private final Schema mainSchema;
    private final Schema infoSchema;
    private final Schema pgCatalogSchema;
    private int nextSessionId;
    private int nextTempTableId;
    private final User systemUser;
    private SessionLocal systemSession;
    private SessionLocal lobSession;
    private final Table meta;
    private final Index metaIdIndex;
    private FileLock lock;
    private volatile boolean starting;
    private final TraceSystem traceSystem;
    private final Trace trace;
    private final FileLockMethod fileLockMethod;
    private final Role publicRole;
    private final AtomicLong modificationDataId;
    private final AtomicLong modificationMetaId;
    private final AtomicLong remoteSettingsId;
    private CompareMode compareMode;
    private String cluster;
    private boolean readOnly;
    private DatabaseEventListener eventListener;
    private int maxMemoryRows;
    private int lockMode;
    private int maxLengthInplaceLob;
    private int allowLiterals;
    private int powerOffCount;
    private volatile int closeDelay;
    private DelayedDatabaseCloser delayedCloser;
    private volatile boolean closing;
    private boolean ignoreCase;
    private boolean deleteFilesOnDisconnect;
    private boolean optimizeReuseResults;
    private final String cacheType;
    private boolean referentialIntegrity;
    private Mode mode;
    private DefaultNullOrdering defaultNullOrdering;
    private int maxOperationMemory;
    private SmallLRUCache<String, String[]> lobFileListCache;
    private final boolean autoServerMode;
    private final int autoServerPort;
    private Server server;
    private HashMap<TableLinkConnection, TableLinkConnection> linkConnections;
    private final TempFileDeleter tempFileDeleter;
    private int compactMode;
    private SourceCompiler compiler;
    private final LobStorageInterface lobStorage;
    private final int pageSize;
    private int defaultTableType;
    private final DbSettings dbSettings;
    private final Store store;
    private boolean allowBuiltinAliasOverride;
    private final AtomicReference<DbException> backgroundException;
    private JavaObjectSerializer javaObjectSerializer;
    private String javaObjectSerializerName;
    private volatile boolean javaObjectSerializerInitialized;
    private volatile boolean queryStatistics;
    private int queryStatisticsMaxEntries;
    private QueryStatisticsData queryStatisticsData;
    private RowFactory rowFactory;
    private boolean ignoreCatalogs;
    private Authenticator authenticator;
    
    public Database(final ConnectionInfo connectionInfo, final String cipher) {
        this.usersAndRoles = new ConcurrentHashMap<String, RightOwner>();
        this.settings = new ConcurrentHashMap<String, Setting>();
        this.schemas = new ConcurrentHashMap<String, Schema>();
        this.rights = new ConcurrentHashMap<String, Right>();
        this.comments = new ConcurrentHashMap<String, Comment>();
        this.tableEngines = new HashMap<String, TableEngine>();
        this.userSessions = Collections.synchronizedSet(new HashSet<SessionLocal>());
        this.exclusiveSession = new AtomicReference<SessionLocal>();
        this.objectIds = new BitSet();
        this.lobSyncObject = new Object();
        this.modificationDataId = new AtomicLong();
        this.modificationMetaId = new AtomicLong();
        this.remoteSettingsId = new AtomicLong();
        this.cluster = "''";
        this.maxMemoryRows = SysProperties.MAX_MEMORY_ROWS;
        this.allowLiterals = 2;
        this.powerOffCount = Database.initialPowerOffCount;
        this.optimizeReuseResults = true;
        this.referentialIntegrity = true;
        this.mode = Mode.getRegular();
        this.defaultNullOrdering = DefaultNullOrdering.LOW;
        this.maxOperationMemory = 100000;
        this.tempFileDeleter = TempFileDeleter.getInstance();
        this.defaultTableType = 0;
        this.backgroundException = new AtomicReference<DbException>();
        this.queryStatisticsMaxEntries = 100;
        this.rowFactory = RowFactory.getRowFactory();
        if (Database.ASSERT) {
            Database.META_LOCK_DEBUGGING.set(null);
            Database.META_LOCK_DEBUGGING_DB.set(null);
            Database.META_LOCK_DEBUGGING_STACK.set(null);
        }
        final String name = connectionInfo.getName();
        this.dbSettings = connectionInfo.getDbSettings();
        this.compareMode = CompareMode.getInstance(null, 0);
        this.persistent = connectionInfo.isPersistent();
        this.filePasswordHash = connectionInfo.getFilePasswordHash();
        this.databaseName = name;
        this.databaseShortName = this.parseDatabaseShortName();
        this.maxLengthInplaceLob = 256;
        this.cipher = cipher;
        this.autoServerMode = connectionInfo.getProperty("AUTO_SERVER", false);
        this.autoServerPort = connectionInfo.getProperty("AUTO_SERVER_PORT", 0);
        this.pageSize = connectionInfo.getProperty("PAGE_SIZE", 4096);
        if (cipher != null && this.pageSize % 4096 != 0) {
            throw DbException.getUnsupportedException("CIPHER && PAGE_SIZE=" + this.pageSize);
        }
        if ("r".equals(StringUtils.toLowerEnglish(connectionInfo.getProperty("ACCESS_MODE_DATA", "rw")))) {
            this.readOnly = true;
        }
        final String property = connectionInfo.getProperty("FILE_LOCK", null);
        this.fileLockMethod = ((property != null) ? FileLock.getFileLockMethod(property) : (this.autoServerMode ? FileLockMethod.FILE : FileLockMethod.FS));
        this.databaseURL = connectionInfo.getURL();
        final String removeProperty = connectionInfo.removeProperty("DATABASE_EVENT_LISTENER", null);
        if (removeProperty != null) {
            this.setEventListenerClass(StringUtils.trim(removeProperty, true, true, "'"));
        }
        final String removeProperty2 = connectionInfo.removeProperty("MODE", null);
        if (removeProperty2 != null) {
            this.mode = Mode.getInstance(removeProperty2);
            if (this.mode == null) {
                throw DbException.get(90088, removeProperty2);
            }
        }
        final String removeProperty3 = connectionInfo.removeProperty("DEFAULT_NULL_ORDERING", null);
        if (removeProperty3 != null) {
            try {
                this.defaultNullOrdering = DefaultNullOrdering.valueOf(StringUtils.toUpperEnglish(removeProperty3));
            }
            catch (final RuntimeException ex) {
                throw DbException.getInvalidValueException("DEFAULT_NULL_ORDERING", removeProperty3);
            }
        }
        final String property2 = connectionInfo.getProperty("JAVA_OBJECT_SERIALIZER", null);
        if (property2 != null) {
            this.javaObjectSerializerName = StringUtils.trim(property2, true, true, "'");
        }
        this.allowBuiltinAliasOverride = connectionInfo.getProperty("BUILTIN_ALIAS_OVERRIDE", false);
        final boolean dbCloseOnExit = this.dbSettings.dbCloseOnExit;
        if (this.autoServerMode && !dbCloseOnExit) {
            throw DbException.getUnsupportedException("AUTO_SERVER=TRUE && DB_CLOSE_ON_EXIT=FALSE");
        }
        final int intProperty = connectionInfo.getIntProperty(9, 1);
        final int intProperty2 = connectionInfo.getIntProperty(8, 0);
        this.cacheType = StringUtils.toUpperEnglish(connectionInfo.removeProperty("CACHE_TYPE", "LRU"));
        this.ignoreCatalogs = connectionInfo.getProperty("IGNORE_CATALOGS", this.dbSettings.ignoreCatalogs);
        this.lockMode = connectionInfo.getProperty("LOCK_MODE", 3);
        String s;
        if (this.persistent) {
            if (this.readOnly) {
                if (intProperty >= 3) {
                    s = Utils.getProperty("java.io.tmpdir", ".") + "/h2_" + System.currentTimeMillis() + ".trace.db";
                }
                else {
                    s = null;
                }
            }
            else {
                s = name + ".trace.db";
            }
        }
        else {
            s = null;
        }
        (this.traceSystem = new TraceSystem(s)).setLevelFile(intProperty);
        this.traceSystem.setLevelSystemOut(intProperty2);
        (this.trace = this.traceSystem.getTrace(2)).info("opening {0} (build {1})", name, 214);
        try {
            if (this.autoServerMode && (this.readOnly || !this.persistent || this.fileLockMethod == FileLockMethod.NO || this.fileLockMethod == FileLockMethod.FS)) {
                throw DbException.getUnsupportedException("AUTO_SERVER=TRUE && (readOnly || inMemory || FILE_LOCK=NO || FILE_LOCK=FS)");
            }
            if (this.persistent) {
                final String string = name + ".lock.db";
                if (this.readOnly) {
                    if (FileUtils.exists(string)) {
                        throw DbException.get(90020, "Lock file exists: " + string);
                    }
                }
                else if (this.fileLockMethod != FileLockMethod.NO && this.fileLockMethod != FileLockMethod.FS) {
                    (this.lock = new FileLock(this.traceSystem, string, 1000)).lock(this.fileLockMethod);
                    if (this.autoServerMode) {
                        this.startServer(this.lock.getUniqueId());
                    }
                }
                this.deleteOldTempFiles();
            }
            this.starting = true;
            if (!this.dbSettings.mvStore) {
                throw new UnsupportedOperationException();
            }
            this.store = new Store(this, connectionInfo.getFileEncryptionKey());
            this.starting = false;
            (this.systemUser = new User(this, 0, "DBA", true)).setAdmin(true);
            this.mainSchema = new Schema(this, 0, this.sysIdentifier("PUBLIC"), this.systemUser, true);
            this.infoSchema = new InformationSchema(this, this.systemUser);
            this.schemas.put(this.mainSchema.getName(), this.mainSchema);
            this.schemas.put(this.infoSchema.getName(), this.infoSchema);
            if (this.mode.getEnum() == Mode.ModeEnum.PostgreSQL) {
                this.pgCatalogSchema = new PgCatalogSchema(this, this.systemUser);
                this.schemas.put(this.pgCatalogSchema.getName(), this.pgCatalogSchema);
            }
            else {
                this.pgCatalogSchema = null;
            }
            this.publicRole = new Role(this, 0, this.sysIdentifier("PUBLIC"), true);
            this.usersAndRoles.put(this.publicRole.getName(), this.publicRole);
            this.systemSession = this.createSession(this.systemUser);
            this.lobSession = this.createSession(this.systemUser);
            final Set<String> keySet = this.dbSettings.getSettings().keySet();
            this.store.getTransactionStore().init(this.lobSession);
            keySet.removeIf(s2 -> s2.startsWith("PAGE_STORE_"));
            final CreateTableData sysTableData = this.createSysTableData();
            this.starting = true;
            this.meta = this.mainSchema.createTable(sysTableData);
            this.metaIdIndex = this.meta.addIndex(this.systemSession, "SYS_ID", 0, IndexColumn.wrap(new Column[] { sysTableData.columns.get(0) }), 1, IndexType.createPrimaryKey(false, false), true, null);
            this.systemSession.commit(true);
            this.objectIds.set(0);
            this.executeMeta();
            this.systemSession.commit(true);
            this.store.getTransactionStore().endLeftoverTransactions();
            this.store.removeTemporaryMaps(this.objectIds);
            this.recompileInvalidViews();
            this.starting = false;
            if (!this.readOnly) {
                final String typeName = SetTypes.getTypeName(28);
                if (this.settings.get(typeName) == null) {
                    final Setting setting = new Setting(this, this.allocateObjectId(), typeName);
                    setting.setIntValue(214);
                    this.lockMeta(this.systemSession);
                    this.addDatabaseObject(this.systemSession, setting);
                }
            }
            this.lobStorage = new LobStorageMap(this);
            this.lobSession.commit(true);
            this.systemSession.commit(true);
            this.trace.info("opened {0}", name);
            if (this.persistent) {
                this.setWriteDelay(connectionInfo.getProperty("WRITE_DELAY", 500));
            }
            if (dbCloseOnExit) {
                OnExitDatabaseCloser.register(this);
            }
        }
        catch (final Throwable t) {
            try {
                if (t instanceof OutOfMemoryError) {
                    t.fillInStackTrace();
                }
                if (t instanceof DbException) {
                    if (((DbException)t).getErrorCode() == 90020) {
                        this.stopServer();
                    }
                    else {
                        this.trace.error(t, "opening {0}", name);
                    }
                }
                this.traceSystem.close();
                this.closeOpenFilesAndUnlock();
            }
            catch (final Throwable exception) {
                t.addSuppressed(exception);
            }
            throw DbException.convert(t);
        }
    }
    
    public int getLockTimeout() {
        final Setting setting = this.findSetting(SetTypes.getTypeName(5));
        return (setting == null) ? 2000 : setting.getIntValue();
    }
    
    public RowFactory getRowFactory() {
        return this.rowFactory;
    }
    
    public void setRowFactory(final RowFactory rowFactory) {
        this.rowFactory = rowFactory;
    }
    
    public static void setInitialPowerOffCount(final int initialPowerOffCount) {
        Database.initialPowerOffCount = initialPowerOffCount;
    }
    
    public void setPowerOffCount(final int powerOffCount) {
        if (this.powerOffCount == -1) {
            return;
        }
        this.powerOffCount = powerOffCount;
    }
    
    public Store getStore() {
        return this.store;
    }
    
    public long getModificationDataId() {
        return this.modificationDataId.get();
    }
    
    public long getNextModificationDataId() {
        return this.modificationDataId.incrementAndGet();
    }
    
    public long getModificationMetaId() {
        return this.modificationMetaId.get();
    }
    
    public long getNextModificationMetaId() {
        this.modificationDataId.incrementAndGet();
        return this.modificationMetaId.incrementAndGet() - 1L;
    }
    
    public long getRemoteSettingsId() {
        return this.remoteSettingsId.get();
    }
    
    public long getNextRemoteSettingsId() {
        return this.remoteSettingsId.incrementAndGet();
    }
    
    public int getPowerOffCount() {
        return this.powerOffCount;
    }
    
    @Override
    public void checkPowerOff() {
        if (this.powerOffCount != 0) {
            this.checkPowerOff2();
        }
    }
    
    private void checkPowerOff2() {
        if (this.powerOffCount > 1) {
            --this.powerOffCount;
            return;
        }
        if (this.powerOffCount != -1) {
            try {
                this.powerOffCount = -1;
                this.store.closeImmediately();
                if (this.lock != null) {
                    this.stopServer();
                    this.lock.unlock();
                    this.lock = null;
                }
                if (this.traceSystem != null) {
                    this.traceSystem.close();
                }
            }
            catch (final DbException ex) {
                DbException.traceThrowable(ex);
            }
        }
        Engine.close(this.databaseName);
        throw DbException.get(90098);
    }
    
    public Trace getTrace(final int n) {
        return this.traceSystem.getTrace(n);
    }
    
    @Override
    public FileStore openFile(final String s, final String s2, final boolean b) {
        if (b && !FileUtils.exists(s)) {
            throw DbException.get(90124, s);
        }
        final FileStore open = FileStore.open(this, s, s2, this.cipher, this.filePasswordHash);
        try {
            open.init();
        }
        catch (final DbException ex) {
            open.closeSilently();
            throw ex;
        }
        return open;
    }
    
    boolean validateFilePasswordHash(final String a, final byte[] array) {
        return Objects.equals(a, this.cipher) && Utils.compareSecure(array, this.filePasswordHash);
    }
    
    private String parseDatabaseShortName() {
        final String databaseName = this.databaseName;
        int length;
        final int n = length = databaseName.length();
    Label_0070:
        while (--length >= 0) {
            switch (databaseName.charAt(length)) {
                case '/':
                case ':':
                case '\\': {
                    break Label_0070;
                }
                default: {
                    continue;
                }
            }
        }
        final String s = (++length == n) ? "UNNAMED" : databaseName.substring(length);
        return StringUtils.truncateString(this.dbSettings.databaseToUpper ? StringUtils.toUpperEnglish(s) : (this.dbSettings.databaseToLower ? StringUtils.toLowerEnglish(s) : s), 256);
    }
    
    private CreateTableData createSysTableData() {
        final CreateTableData createTableData = new CreateTableData();
        final ArrayList<Column> columns = createTableData.columns;
        final Column e = new Column("ID", TypeInfo.TYPE_INTEGER);
        e.setNullable(false);
        columns.add(e);
        columns.add(new Column("HEAD", TypeInfo.TYPE_INTEGER));
        columns.add(new Column("TYPE", TypeInfo.TYPE_INTEGER));
        columns.add(new Column("SQL", TypeInfo.TYPE_VARCHAR));
        createTableData.tableName = "SYS";
        createTableData.id = 0;
        createTableData.temporary = false;
        createTableData.persistData = this.persistent;
        createTableData.persistIndexes = this.persistent;
        createTableData.isHidden = true;
        createTableData.session = this.systemSession;
        return createTableData;
    }
    
    private void executeMeta() {
        final Cursor find = this.metaIdIndex.find(this.systemSession, null, null);
        final ArrayList list = new ArrayList();
        final ArrayList list2 = new ArrayList();
        final ArrayList list3 = new ArrayList();
        final ArrayList list4 = new ArrayList();
        final ArrayList list5 = new ArrayList();
        while (find.next()) {
            final MetaRecord e = new MetaRecord(find.get());
            this.objectIds.set(e.getId());
            switch (e.getObjectType()) {
                case 2:
                case 6:
                case 9:
                case 10: {
                    list.add(e);
                    continue;
                }
                case 12: {
                    list2.add(e);
                    continue;
                }
                case 0:
                case 1:
                case 3:
                case 11: {
                    list3.add(e);
                    continue;
                }
                case 5: {
                    list4.add(e);
                    continue;
                }
                default: {
                    list5.add(e);
                    continue;
                }
            }
        }
        synchronized (this.systemSession) {
            this.executeMeta(list);
            int size = list2.size();
            if (size > 0) {
                int n = 0;
                while (true) {
                    DbException ex = null;
                    for (int i = 0; i < size; ++i) {
                        final MetaRecord element = list2.get(i);
                        try {
                            element.prepareAndExecute(this, this.systemSession, this.eventListener);
                        }
                        catch (final DbException ex2) {
                            if (ex == null) {
                                ex = ex2;
                            }
                            list2.set(n++, element);
                        }
                    }
                    if (ex == null) {
                        break;
                    }
                    if (size == n) {
                        throw ex;
                    }
                    size = n;
                }
            }
            this.executeMeta(list3);
            final int size2 = list4.size();
            if (size2 > 0) {
                final ArrayList list6 = new ArrayList<Prepared>(size2);
                for (int j = 0; j < size2; ++j) {
                    final Prepared prepare = list4.get(j).prepare(this, this.systemSession, this.eventListener);
                    if (prepare != null) {
                        list6.add(prepare);
                    }
                }
                list6.sort(MetaRecord.CONSTRAINTS_COMPARATOR);
                for (final Prepared prepared : list6) {
                    MetaRecord.execute(this, prepared, this.eventListener, prepared.getSQL());
                }
            }
            this.executeMeta(list5);
        }
    }
    
    private void executeMeta(final ArrayList<MetaRecord> list) {
        if (!list.isEmpty()) {
            list.sort(null);
            final Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                ((MetaRecord)iterator.next()).prepareAndExecute(this, this.systemSession, this.eventListener);
            }
        }
    }
    
    private void startServer(final String s) {
        try {
            (this.server = Server.createTcpServer("-tcpPort", Integer.toString(this.autoServerPort), "-tcpAllowOthers", "-tcpDaemon", "-key", s, this.databaseName)).start();
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
        final String localAddress = NetUtils.getLocalAddress();
        this.lock.setProperty("server", localAddress + ":" + this.server.getPort());
        this.lock.setProperty("hostName", NetUtils.getHostName(localAddress));
        this.lock.save();
    }
    
    private void stopServer() {
        if (this.server != null) {
            final Server server = this.server;
            this.server = null;
            server.stop();
        }
    }
    
    private void recompileInvalidViews() {
        boolean b;
        do {
            b = false;
            final Iterator<Schema> iterator = this.schemas.values().iterator();
            while (iterator.hasNext()) {
                for (final Table table : iterator.next().getAllTablesAndViews(null)) {
                    if (table instanceof TableView) {
                        final TableView tableView = (TableView)table;
                        if (!tableView.isInvalid()) {
                            continue;
                        }
                        tableView.recompile(this.systemSession, true, false);
                        if (tableView.isInvalid()) {
                            continue;
                        }
                        b = true;
                    }
                }
            }
        } while (b);
        TableView.clearIndexCaches(this);
    }
    
    private void addMeta(final SessionLocal sessionLocal, final DbObject dbObject) {
        assert Thread.holdsLock(this);
        final int id = dbObject.getId();
        if (id > 0 && !dbObject.isTemporary() && !this.isReadOnly()) {
            final Row templateRow = this.meta.getTemplateRow();
            MetaRecord.populateRowFromDBObject(dbObject, templateRow);
            assert this.objectIds.get(id);
            if (SysProperties.CHECK) {
                this.verifyMetaLocked(sessionLocal);
            }
            final Cursor find = this.metaIdIndex.find(sessionLocal, templateRow, templateRow);
            if (!find.next()) {
                this.meta.addRow(sessionLocal, templateRow);
            }
            else {
                assert this.starting;
                final Row value = find.get();
                final MetaRecord metaRecord = new MetaRecord(value);
                assert metaRecord.getId() == dbObject.getId();
                assert metaRecord.getObjectType() == dbObject.getType();
                if (!metaRecord.getSQL().equals(dbObject.getCreateSQLForMeta())) {
                    this.meta.updateRow(sessionLocal, value, templateRow);
                }
            }
        }
    }
    
    public void verifyMetaLocked(final SessionLocal sessionLocal) {
        if (this.lockMode != 0 && this.meta != null && !this.meta.isLockedExclusivelyBy(sessionLocal)) {
            throw DbException.getInternalError();
        }
    }
    
    public boolean lockMeta(final SessionLocal sessionLocal) {
        if (this.meta == null) {
            return true;
        }
        if (Database.ASSERT) {
            this.lockMetaAssertion(sessionLocal);
        }
        return this.meta.lock(sessionLocal, 2);
    }
    
    private void lockMetaAssertion(final SessionLocal sessionLocal) {
        if (Database.META_LOCK_DEBUGGING_DB.get() != null && Database.META_LOCK_DEBUGGING_DB.get() != this) {
            final SessionLocal obj = Database.META_LOCK_DEBUGGING.get();
            if (obj == null) {
                Database.META_LOCK_DEBUGGING.set(sessionLocal);
                Database.META_LOCK_DEBUGGING_DB.set(this);
                Database.META_LOCK_DEBUGGING_STACK.set(new Throwable("Last meta lock granted in this stack trace, this is debug information for following IllegalStateException"));
            }
            else if (obj != sessionLocal) {
                Database.META_LOCK_DEBUGGING_STACK.get().printStackTrace();
                throw new IllegalStateException("meta currently locked by " + obj + ", sessionid=" + obj.getId() + " and trying to be locked by different session, " + sessionLocal + ", sessionid=" + sessionLocal.getId() + " on same thread");
            }
        }
    }
    
    public void unlockMeta(final SessionLocal sessionLocal) {
        if (this.meta != null) {
            unlockMetaDebug(sessionLocal);
            this.meta.unlock(sessionLocal);
            sessionLocal.unlock(this.meta);
        }
    }
    
    static void unlockMetaDebug(final SessionLocal sessionLocal) {
        if (Database.ASSERT && Database.META_LOCK_DEBUGGING.get() == sessionLocal) {
            Database.META_LOCK_DEBUGGING.set(null);
            Database.META_LOCK_DEBUGGING_DB.set(null);
            Database.META_LOCK_DEBUGGING_STACK.set(null);
        }
    }
    
    public void removeMeta(final SessionLocal sessionLocal, final int n) {
        if (n > 0 && !this.starting) {
            final SearchRow row = this.meta.getRowFactory().createRow();
            row.setValue(0, ValueInteger.get(n));
            final boolean lockMeta = this.lockMeta(sessionLocal);
            try {
                final Cursor find = this.metaIdIndex.find(sessionLocal, row, row);
                if (find.next()) {
                    this.meta.removeRow(sessionLocal, find.get());
                    if (SysProperties.CHECK) {
                        this.checkMetaFree(sessionLocal, n);
                    }
                }
            }
            finally {
                if (!lockMeta) {
                    this.unlockMeta(sessionLocal);
                }
            }
            sessionLocal.scheduleDatabaseObjectIdForRelease(n);
        }
    }
    
    public void releaseDatabaseObjectIds(final BitSet set) {
        synchronized (this.objectIds) {
            this.objectIds.andNot(set);
        }
    }
    
    private Map<String, DbObject> getMap(final int i) {
        Object o = null;
        switch (i) {
            case 2:
            case 7: {
                o = this.usersAndRoles;
                break;
            }
            case 6: {
                o = this.settings;
                break;
            }
            case 8: {
                o = this.rights;
                break;
            }
            case 10: {
                o = this.schemas;
                break;
            }
            case 13: {
                o = this.comments;
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + i);
            }
        }
        return (Map<String, DbObject>)o;
    }
    
    public void addSchemaObject(final SessionLocal sessionLocal, final SchemaObject schemaObject) {
        if (schemaObject.getId() > 0 && !this.starting) {
            this.checkWritingAllowed();
        }
        this.lockMeta(sessionLocal);
        synchronized (this) {
            schemaObject.getSchema().add(schemaObject);
            this.addMeta(sessionLocal, schemaObject);
        }
    }
    
    public synchronized void addDatabaseObject(final SessionLocal sessionLocal, final DbObject dbObject) {
        if (dbObject.getId() > 0 && !this.starting) {
            this.checkWritingAllowed();
        }
        final Map<String, DbObject> map = this.getMap(dbObject.getType());
        if (dbObject.getType() == 2) {
            final User user = (User)dbObject;
            if (user.isAdmin() && this.systemUser.getName().equals("DBA")) {
                this.systemUser.rename(user.getName());
            }
        }
        final String name = dbObject.getName();
        if (SysProperties.CHECK && map.get(name) != null) {
            throw DbException.getInternalError("object already exists");
        }
        this.lockMeta(sessionLocal);
        this.addMeta(sessionLocal, dbObject);
        map.put(name, dbObject);
    }
    
    public Comment findComment(final DbObject dbObject) {
        if (dbObject.getType() == 13) {
            return null;
        }
        return this.comments.get(Comment.getKey(dbObject));
    }
    
    public Role findRole(final String s) {
        final RightOwner userOrRole = this.findUserOrRole(s);
        return (userOrRole instanceof Role) ? ((Role)userOrRole) : null;
    }
    
    public Schema findSchema(final String key) {
        if (key == null) {
            return null;
        }
        return this.schemas.get(key);
    }
    
    public Setting findSetting(final String key) {
        return this.settings.get(key);
    }
    
    public User findUser(final String s) {
        final RightOwner userOrRole = this.findUserOrRole(s);
        return (userOrRole instanceof User) ? ((User)userOrRole) : null;
    }
    
    public User getUser(final String s) {
        final User user = this.findUser(s);
        if (user == null) {
            throw DbException.get(90032, s);
        }
        return user;
    }
    
    public RightOwner findUserOrRole(final String s) {
        return this.usersAndRoles.get(StringUtils.toUpperEnglish(s));
    }
    
    synchronized SessionLocal createSession(final User user, final NetworkConnectionInfo networkConnectionInfo) {
        if (this.closing) {
            return null;
        }
        if (this.exclusiveSession.get() != null) {
            throw DbException.get(90135);
        }
        final SessionLocal session = this.createSession(user);
        session.setNetworkConnectionInfo(networkConnectionInfo);
        this.userSessions.add(session);
        this.trace.info("connecting session #{0} to {1}", session.getId(), this.databaseName);
        if (this.delayedCloser != null) {
            this.delayedCloser.reset();
            this.delayedCloser = null;
        }
        return session;
    }
    
    private SessionLocal createSession(final User user) {
        return new SessionLocal(this, user, ++this.nextSessionId);
    }
    
    public synchronized void removeSession(final SessionLocal expectedValue) {
        if (expectedValue != null) {
            this.exclusiveSession.compareAndSet(expectedValue, null);
            if (this.userSessions.remove(expectedValue)) {
                this.trace.info("disconnecting session #{0}", expectedValue.getId());
            }
        }
        if (this.isUserSession(expectedValue)) {
            if (this.userSessions.isEmpty()) {
                if (this.closeDelay == 0) {
                    this.close(false);
                }
                else {
                    if (this.closeDelay < 0) {
                        return;
                    }
                    this.delayedCloser = new DelayedDatabaseCloser(this, this.closeDelay * 1000);
                }
            }
            if (expectedValue != null) {
                this.trace.info("disconnected session #{0}", expectedValue.getId());
            }
        }
    }
    
    boolean isUserSession(final SessionLocal sessionLocal) {
        return sessionLocal != this.systemSession && sessionLocal != this.lobSession;
    }
    
    private synchronized void closeAllSessionsExcept(final SessionLocal sessionLocal) {
        final SessionLocal[] array2;
        final SessionLocal[] array = array2 = this.userSessions.toArray(Database.EMPTY_SESSION_ARRAY);
        for (final SessionLocal sessionLocal2 : array2) {
            if (sessionLocal2 != sessionLocal) {
                sessionLocal2.suspend();
            }
        }
        final int n = 2 * this.getLockTimeout();
        final long currentTimeMillis = System.currentTimeMillis();
        final long timeoutMillis = Math.max(n / 20, 1);
        for (int j = 0; j == 0; j = 0) {
            try {
                this.wait(timeoutMillis);
            }
            catch (final InterruptedException ex) {}
            if (System.currentTimeMillis() - currentTimeMillis > n) {
                for (final SessionLocal sessionLocal3 : array) {
                    if (sessionLocal3 != sessionLocal && !sessionLocal3.isClosed()) {
                        try {
                            sessionLocal3.close();
                        }
                        catch (final Throwable t) {
                            this.trace.error(t, "disconnecting session #{0}", sessionLocal3.getId());
                        }
                    }
                }
                break;
            }
            j = 1;
            for (final SessionLocal sessionLocal4 : array) {
                if (sessionLocal4 != sessionLocal && !sessionLocal4.isClosed()) {
                    break;
                }
            }
        }
    }
    
    void close(final boolean b) {
        final DbException exception = this.backgroundException.getAndSet(null);
        try {
            this.closeImpl(b);
        }
        catch (final Throwable t) {
            if (exception != null) {
                t.addSuppressed(exception);
            }
            throw t;
        }
        if (exception != null) {
            throw DbException.get(exception.getErrorCode(), exception, exception.getMessage());
        }
    }
    
    private void closeImpl(final boolean b) {
        synchronized (this) {
            if (this.closing || (!b && !this.userSessions.isEmpty())) {
                return;
            }
            this.closing = true;
            this.stopServer();
            if (!this.userSessions.isEmpty()) {
                assert b;
                this.trace.info("closing {0} from shutdown hook", this.databaseName);
                this.closeAllSessionsExcept(null);
            }
            this.trace.info("closing {0}", this.databaseName);
            if (this.eventListener != null) {
                this.closing = false;
                final DatabaseEventListener eventListener = this.eventListener;
                this.eventListener = null;
                eventListener.closingDatabase();
                this.closing = true;
                if (!this.userSessions.isEmpty()) {
                    this.trace.info("event listener {0} left connection open", eventListener.getClass().getName());
                    this.closeAllSessionsExcept(null);
                }
            }
        }
        try {
            try {
                if (this.systemSession != null) {
                    if (this.powerOffCount != -1) {
                        final Iterator<Schema> iterator = this.schemas.values().iterator();
                        while (iterator.hasNext()) {
                            for (final Table table : iterator.next().getAllTablesAndViews(null)) {
                                if (table.isGlobalTemporary()) {
                                    this.removeSchemaObject(this.systemSession, table);
                                }
                                else {
                                    table.close(this.systemSession);
                                }
                            }
                        }
                        final Iterator<Schema> iterator3 = this.schemas.values().iterator();
                        while (iterator3.hasNext()) {
                            final Iterator<Sequence> iterator4 = iterator3.next().getAllSequences().iterator();
                            while (iterator4.hasNext()) {
                                iterator4.next().close();
                            }
                        }
                    }
                    final Iterator<Schema> iterator5 = this.schemas.values().iterator();
                    while (iterator5.hasNext()) {
                        for (final TriggerObject triggerObject : iterator5.next().getAllTriggers()) {
                            try {
                                triggerObject.close();
                            }
                            catch (final SQLException ex) {
                                this.trace.error(ex, "close");
                            }
                        }
                    }
                    if (this.powerOffCount != -1) {
                        this.meta.close(this.systemSession);
                        this.systemSession.commit(true);
                    }
                    if (this.lobSession != null) {
                        this.lobSession.close();
                        this.lobSession = null;
                    }
                    this.systemSession.close();
                    this.systemSession = null;
                }
                this.tempFileDeleter.deleteAll();
                this.closeOpenFilesAndUnlock();
            }
            catch (final DbException | MVStoreException ex2) {
                this.trace.error((Throwable)ex2, "close");
            }
            this.trace.info("closed");
            this.traceSystem.close();
            OnExitDatabaseCloser.unregister(this);
            if (this.deleteFilesOnDisconnect && this.persistent) {
                this.deleteFilesOnDisconnect = false;
                try {
                    DeleteDbFiles.execute(FileUtils.getParent(this.databaseName), FileUtils.getName(this.databaseName), true);
                }
                catch (final Exception ex3) {}
            }
        }
        finally {
            Engine.close(this.databaseName);
        }
    }
    
    private synchronized void closeOpenFilesAndUnlock() {
        try {
            this.lobStorage.close();
            if (!this.store.getMvStore().isClosed()) {
                if (this.compactMode == 81) {
                    this.store.closeImmediately();
                }
                else {
                    this.store.close((this.compactMode == 82 || this.compactMode == 84 || this.dbSettings.defragAlways) ? -1 : this.dbSettings.maxCompactTime);
                }
            }
            if (this.persistent && (this.lock != null || this.fileLockMethod == FileLockMethod.NO || this.fileLockMethod == FileLockMethod.FS)) {
                this.deleteOldTempFiles();
            }
        }
        finally {
            if (this.lock != null) {
                this.lock.unlock();
                this.lock = null;
            }
        }
    }
    
    private synchronized void closeFiles() {
        try {
            this.store.closeImmediately();
        }
        catch (final DbException ex) {
            this.trace.error(ex, "close");
        }
    }
    
    private void checkMetaFree(final SessionLocal sessionLocal, final int n) {
        final SearchRow row = this.meta.getRowFactory().createRow();
        row.setValue(0, ValueInteger.get(n));
        if (this.metaIdIndex.find(sessionLocal, row, row).next()) {
            throw DbException.getInternalError();
        }
    }
    
    public int allocateObjectId() {
        final int nextClearBit;
        synchronized (this.objectIds) {
            nextClearBit = this.objectIds.nextClearBit(0);
            this.objectIds.set(nextClearBit);
        }
        return nextClearBit;
    }
    
    public User getSystemUser() {
        return this.systemUser;
    }
    
    public Schema getMainSchema() {
        return this.mainSchema;
    }
    
    public ArrayList<Comment> getAllComments() {
        return new ArrayList<Comment>(this.comments.values());
    }
    
    public int getAllowLiterals() {
        if (this.starting) {
            return 2;
        }
        return this.allowLiterals;
    }
    
    public ArrayList<Right> getAllRights() {
        return new ArrayList<Right>(this.rights.values());
    }
    
    public ArrayList<Table> getAllTablesAndViews() {
        final ArrayList list = new ArrayList();
        final Iterator<Schema> iterator = this.schemas.values().iterator();
        while (iterator.hasNext()) {
            list.addAll(iterator.next().getAllTablesAndViews(null));
        }
        return list;
    }
    
    public ArrayList<TableSynonym> getAllSynonyms() {
        final ArrayList list = new ArrayList();
        final Iterator<Schema> iterator = this.schemas.values().iterator();
        while (iterator.hasNext()) {
            list.addAll(iterator.next().getAllSynonyms());
        }
        return list;
    }
    
    public Collection<Schema> getAllSchemas() {
        return this.schemas.values();
    }
    
    public Collection<Schema> getAllSchemasNoMeta() {
        return this.schemas.values();
    }
    
    public Collection<Setting> getAllSettings() {
        return this.settings.values();
    }
    
    public Collection<RightOwner> getAllUsersAndRoles() {
        return this.usersAndRoles.values();
    }
    
    public String getCacheType() {
        return this.cacheType;
    }
    
    public String getCluster() {
        return this.cluster;
    }
    
    @Override
    public CompareMode getCompareMode() {
        return this.compareMode;
    }
    
    @Override
    public String getDatabasePath() {
        if (this.persistent) {
            return FileUtils.toRealPath(this.databaseName);
        }
        return null;
    }
    
    public String getShortName() {
        return this.databaseShortName;
    }
    
    public String getName() {
        return this.databaseName;
    }
    
    public SessionLocal[] getSessions(final boolean b) {
        final ArrayList list;
        synchronized (this) {
            list = new ArrayList((Collection<? extends E>)this.userSessions);
        }
        if (b) {
            final SessionLocal systemSession = this.systemSession;
            if (systemSession != null) {
                list.add(systemSession);
            }
            final SessionLocal lobSession = this.lobSession;
            if (lobSession != null) {
                list.add(lobSession);
            }
        }
        return list.toArray(new SessionLocal[0]);
    }
    
    public void updateMeta(final SessionLocal sessionLocal, final DbObject dbObject) {
        final int id = dbObject.getId();
        if (id > 0) {
            if (!this.starting && !dbObject.isTemporary()) {
                final Row templateRow = this.meta.getTemplateRow();
                MetaRecord.populateRowFromDBObject(dbObject, templateRow);
                final Row row = this.metaIdIndex.getRow(sessionLocal, id);
                if (row != null) {
                    this.meta.updateRow(sessionLocal, row, templateRow);
                }
            }
            synchronized (this.objectIds) {
                this.objectIds.set(id);
            }
        }
    }
    
    public synchronized void renameSchemaObject(final SessionLocal sessionLocal, final SchemaObject schemaObject, final String s) {
        this.checkWritingAllowed();
        schemaObject.getSchema().rename(schemaObject, s);
        this.updateMetaAndFirstLevelChildren(sessionLocal, schemaObject);
    }
    
    private synchronized void updateMetaAndFirstLevelChildren(final SessionLocal sessionLocal, final DbObject dbObject) {
        final ArrayList<DbObject> children = dbObject.getChildren();
        final Comment comment = this.findComment(dbObject);
        if (comment != null) {
            throw DbException.getInternalError(comment.toString());
        }
        this.updateMeta(sessionLocal, dbObject);
        if (children != null) {
            for (final DbObject dbObject2 : children) {
                if (dbObject2.getCreateSQL() != null) {
                    this.updateMeta(sessionLocal, dbObject2);
                }
            }
        }
    }
    
    public synchronized void renameDatabaseObject(final SessionLocal sessionLocal, final DbObject dbObject, final String s) {
        this.checkWritingAllowed();
        final Map<String, DbObject> map = this.getMap(dbObject.getType());
        if (SysProperties.CHECK) {
            if (!map.containsKey(dbObject.getName())) {
                throw DbException.getInternalError("not found: " + dbObject.getName());
            }
            if (dbObject.getName().equals(s) || map.containsKey(s)) {
                throw DbException.getInternalError("object already exists: " + s);
            }
        }
        dbObject.checkRename();
        map.remove(dbObject.getName());
        dbObject.rename(s);
        map.put(s, dbObject);
        this.updateMetaAndFirstLevelChildren(sessionLocal, dbObject);
    }
    
    private void deleteOldTempFiles() {
        for (final String s : FileUtils.newDirectoryStream(FileUtils.getParent(this.databaseName))) {
            if (s.endsWith(".temp.db") && s.startsWith(this.databaseName)) {
                FileUtils.tryDelete(s);
            }
        }
    }
    
    public Schema getSchema(final String s) {
        final Schema schema = this.findSchema(s);
        if (schema == null) {
            throw DbException.get(90079, s);
        }
        return schema;
    }
    
    public synchronized void removeDatabaseObject(final SessionLocal sessionLocal, final DbObject dbObject) {
        this.checkWritingAllowed();
        final String name = dbObject.getName();
        final Map<String, DbObject> map = this.getMap(dbObject.getType());
        if (SysProperties.CHECK && !map.containsKey(name)) {
            throw DbException.getInternalError("not found: " + name);
        }
        final Comment comment = this.findComment(dbObject);
        this.lockMeta(sessionLocal);
        if (comment != null) {
            this.removeDatabaseObject(sessionLocal, comment);
        }
        final int id = dbObject.getId();
        dbObject.removeChildrenAndResources(sessionLocal);
        map.remove(name);
        this.removeMeta(sessionLocal, id);
    }
    
    public Table getDependentTable(final SchemaObject o, final Table table) {
        switch (o.getType()) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 8:
            case 13: {
                return null;
            }
            default: {
                final HashSet set = new HashSet();
                final Iterator<Schema> iterator = this.schemas.values().iterator();
                while (iterator.hasNext()) {
                    for (final Table table2 : iterator.next().getAllTablesAndViews(null)) {
                        if (table != table2) {
                            if (TableType.VIEW == table2.getTableType()) {
                                continue;
                            }
                            set.clear();
                            table2.addDependencies(set);
                            if (set.contains(o)) {
                                return table2;
                            }
                            continue;
                        }
                    }
                }
                return null;
            }
        }
    }
    
    public void removeSchemaObject(final SessionLocal sessionLocal, final SchemaObject schemaObject) {
        final int type = schemaObject.getType();
        if (type == 0) {
            final Table table = (Table)schemaObject;
            if (table.isTemporary() && !table.isGlobalTemporary()) {
                sessionLocal.removeLocalTempTable(table);
                return;
            }
        }
        else if (type == 1) {
            final Index index = (Index)schemaObject;
            final Table table2 = index.getTable();
            if (table2.isTemporary() && !table2.isGlobalTemporary()) {
                sessionLocal.removeLocalTempTableIndex(index);
                return;
            }
        }
        else if (type == 5) {
            final Constraint constraint = (Constraint)schemaObject;
            if (constraint.getConstraintType() != Constraint.Type.DOMAIN) {
                final Table table3 = constraint.getTable();
                if (table3.isTemporary() && !table3.isGlobalTemporary()) {
                    sessionLocal.removeLocalTempTableConstraint(constraint);
                    return;
                }
            }
        }
        this.checkWritingAllowed();
        this.lockMeta(sessionLocal);
        synchronized (this) {
            final Comment comment = this.findComment(schemaObject);
            if (comment != null) {
                this.removeDatabaseObject(sessionLocal, comment);
            }
            schemaObject.getSchema().remove(schemaObject);
            final int id = schemaObject.getId();
            if (!this.starting) {
                final Table dependentTable = this.getDependentTable(schemaObject, null);
                if (dependentTable != null) {
                    schemaObject.getSchema().add(schemaObject);
                    throw DbException.get(90107, schemaObject.getTraceSQL(), dependentTable.getTraceSQL());
                }
                schemaObject.removeChildrenAndResources(sessionLocal);
            }
            this.removeMeta(sessionLocal, id);
        }
    }
    
    public boolean isPersistent() {
        return this.persistent;
    }
    
    public TraceSystem getTraceSystem() {
        return this.traceSystem;
    }
    
    public synchronized void setCacheSize(int min) {
        if (this.starting) {
            min = Math.min(min, MathUtils.convertLongToInt(Utils.getMemoryMax()) / 2);
        }
        this.store.setCacheSize(Math.max(1, min));
    }
    
    public synchronized void setMasterUser(final User user) {
        this.lockMeta(this.systemSession);
        this.addDatabaseObject(this.systemSession, user);
        this.systemSession.commit(true);
    }
    
    public Role getPublicRole() {
        return this.publicRole;
    }
    
    public synchronized String getTempTableName(String substring, final SessionLocal sessionLocal) {
        final int endIndex = 227;
        if (substring.length() > endIndex) {
            substring = substring.substring(0, endIndex);
        }
        String string;
        do {
            string = substring + "_COPY_" + sessionLocal.getId() + '_' + this.nextTempTableId++;
        } while (this.mainSchema.findTableOrView(sessionLocal, string) != null);
        return string;
    }
    
    public void setCompareMode(final CompareMode compareMode) {
        this.compareMode = compareMode;
    }
    
    public void setCluster(final String cluster) {
        this.cluster = cluster;
    }
    
    @Override
    public void checkWritingAllowed() {
        if (this.readOnly) {
            throw DbException.get(90097);
        }
    }
    
    public boolean isReadOnly() {
        return this.readOnly;
    }
    
    public void setWriteDelay(final int n) {
        this.store.getMvStore().setAutoCommitDelay((n < 0) ? 0 : n);
    }
    
    public int getRetentionTime() {
        return this.store.getMvStore().getRetentionTime();
    }
    
    public void setRetentionTime(final int retentionTime) {
        this.store.getMvStore().setRetentionTime(retentionTime);
    }
    
    public void setAllowBuiltinAliasOverride(final boolean allowBuiltinAliasOverride) {
        this.allowBuiltinAliasOverride = allowBuiltinAliasOverride;
    }
    
    public boolean isAllowBuiltinAliasOverride() {
        return this.allowBuiltinAliasOverride;
    }
    
    public ArrayList<InDoubtTransaction> getInDoubtTransactions() {
        return this.store.getInDoubtTransactions();
    }
    
    synchronized void prepareCommit(final SessionLocal sessionLocal, final String s) {
        if (!this.readOnly) {
            this.store.prepareCommit(sessionLocal, s);
        }
    }
    
    void throwLastBackgroundException() {
        if (!this.store.getMvStore().isBackgroundThread()) {
            final DbException ex = this.backgroundException.getAndSet(null);
            if (ex != null) {
                throw DbException.get(ex.getErrorCode(), ex, ex.getMessage());
            }
        }
    }
    
    public void setBackgroundException(final DbException newValue) {
        if (this.backgroundException.compareAndSet(null, newValue)) {
            final TraceSystem traceSystem = this.getTraceSystem();
            if (traceSystem != null) {
                traceSystem.getTrace(2).error(newValue, "flush");
            }
        }
    }
    
    public Throwable getBackgroundException() {
        final MVStoreException panicException = this.store.getMvStore().getPanicException();
        if (panicException != null) {
            return panicException;
        }
        return this.backgroundException.getAndSet(null);
    }
    
    public synchronized void flush() {
        if (!this.readOnly) {
            try {
                this.store.flush();
            }
            catch (final RuntimeException ex) {
                this.backgroundException.compareAndSet(null, DbException.convert(ex));
                throw ex;
            }
        }
    }
    
    public void setEventListener(final DatabaseEventListener eventListener) {
        this.eventListener = eventListener;
    }
    
    public void setEventListenerClass(final String s) {
        if (s == null || s.isEmpty()) {
            this.eventListener = null;
        }
        else {
            try {
                this.eventListener = JdbcUtils.loadUserClass(s).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                String str = this.databaseURL;
                if (this.cipher != null) {
                    str = str + ";CIPHER=" + this.cipher;
                }
                this.eventListener.init(str);
            }
            catch (final Throwable t) {
                throw DbException.get(90099, t, s, t.toString());
            }
        }
    }
    
    public void setProgress(final int n, final String s, final long n2, final long n3) {
        if (this.eventListener != null) {
            try {
                this.eventListener.setProgress(n, s, n2, n3);
            }
            catch (final Exception ex) {}
        }
    }
    
    public void exceptionThrown(final SQLException ex, final String s) {
        if (this.eventListener != null) {
            try {
                this.eventListener.exceptionThrown(ex, s);
            }
            catch (final Exception ex2) {}
        }
    }
    
    public synchronized void sync() {
        if (this.readOnly) {
            return;
        }
        this.store.sync();
    }
    
    public int getMaxMemoryRows() {
        return this.maxMemoryRows;
    }
    
    public void setMaxMemoryRows(final int maxMemoryRows) {
        this.maxMemoryRows = maxMemoryRows;
    }
    
    public void setLockMode(int n) {
        switch (n) {
            case 0:
            case 3: {
                break;
            }
            case 1:
            case 2: {
                n = 3;
                break;
            }
            default: {
                throw DbException.getInvalidValueException("lock mode", n);
            }
        }
        this.lockMode = n;
    }
    
    public int getLockMode() {
        return this.lockMode;
    }
    
    public void setCloseDelay(final int closeDelay) {
        this.closeDelay = closeDelay;
    }
    
    public SessionLocal getSystemSession() {
        return this.systemSession;
    }
    
    public boolean isClosing() {
        return this.closing;
    }
    
    public void setMaxLengthInplaceLob(final int maxLengthInplaceLob) {
        this.maxLengthInplaceLob = maxLengthInplaceLob;
    }
    
    @Override
    public int getMaxLengthInplaceLob() {
        return this.maxLengthInplaceLob;
    }
    
    public void setIgnoreCase(final boolean ignoreCase) {
        this.ignoreCase = ignoreCase;
    }
    
    public boolean getIgnoreCase() {
        return !this.starting && this.ignoreCase;
    }
    
    public void setIgnoreCatalogs(final boolean ignoreCatalogs) {
        this.ignoreCatalogs = ignoreCatalogs;
    }
    
    public boolean getIgnoreCatalogs() {
        return this.ignoreCatalogs;
    }
    
    public synchronized void setDeleteFilesOnDisconnect(final boolean deleteFilesOnDisconnect) {
        this.deleteFilesOnDisconnect = deleteFilesOnDisconnect;
    }
    
    public void setAllowLiterals(final int allowLiterals) {
        this.allowLiterals = allowLiterals;
    }
    
    public boolean getOptimizeReuseResults() {
        return this.optimizeReuseResults;
    }
    
    public void setOptimizeReuseResults(final boolean optimizeReuseResults) {
        this.optimizeReuseResults = optimizeReuseResults;
    }
    
    @Override
    public Object getLobSyncObject() {
        return this.lobSyncObject;
    }
    
    public int getSessionCount() {
        return this.userSessions.size();
    }
    
    public void setReferentialIntegrity(final boolean referentialIntegrity) {
        this.referentialIntegrity = referentialIntegrity;
    }
    
    public boolean getReferentialIntegrity() {
        return this.referentialIntegrity;
    }
    
    public void setQueryStatistics(final boolean queryStatistics) {
        this.queryStatistics = queryStatistics;
        synchronized (this) {
            if (!queryStatistics) {
                this.queryStatisticsData = null;
            }
        }
    }
    
    public boolean getQueryStatistics() {
        return this.queryStatistics;
    }
    
    public void setQueryStatisticsMaxEntries(final int queryStatisticsMaxEntries) {
        this.queryStatisticsMaxEntries = queryStatisticsMaxEntries;
        if (this.queryStatisticsData != null) {
            synchronized (this) {
                if (this.queryStatisticsData != null) {
                    this.queryStatisticsData.setMaxQueryEntries(this.queryStatisticsMaxEntries);
                }
            }
        }
    }
    
    public QueryStatisticsData getQueryStatisticsData() {
        if (!this.queryStatistics) {
            return null;
        }
        if (this.queryStatisticsData == null) {
            synchronized (this) {
                if (this.queryStatisticsData == null) {
                    this.queryStatisticsData = new QueryStatisticsData(this.queryStatisticsMaxEntries);
                }
            }
        }
        return this.queryStatisticsData;
    }
    
    public boolean isStarting() {
        return this.starting;
    }
    
    void opened() {
        if (this.eventListener != null) {
            this.eventListener.opened();
        }
    }
    
    public void setMode(final Mode mode) {
        this.mode = mode;
        this.getNextRemoteSettingsId();
    }
    
    @Override
    public Mode getMode() {
        return this.mode;
    }
    
    public void setDefaultNullOrdering(final DefaultNullOrdering defaultNullOrdering) {
        this.defaultNullOrdering = defaultNullOrdering;
    }
    
    public DefaultNullOrdering getDefaultNullOrdering() {
        return this.defaultNullOrdering;
    }
    
    public void setMaxOperationMemory(final int maxOperationMemory) {
        this.maxOperationMemory = maxOperationMemory;
    }
    
    public int getMaxOperationMemory() {
        return this.maxOperationMemory;
    }
    
    public SessionLocal getExclusiveSession() {
        return this.exclusiveSession.get();
    }
    
    public boolean setExclusiveSession(final SessionLocal newValue, final boolean b) {
        if (this.exclusiveSession.get() != newValue && !this.exclusiveSession.compareAndSet(null, newValue)) {
            return false;
        }
        if (b) {
            this.closeAllSessionsExcept(newValue);
        }
        return true;
    }
    
    public boolean unsetExclusiveSession(final SessionLocal expectedValue) {
        return this.exclusiveSession.get() == null || this.exclusiveSession.compareAndSet(expectedValue, null);
    }
    
    @Override
    public SmallLRUCache<String, String[]> getLobFileListCache() {
        if (this.lobFileListCache == null) {
            this.lobFileListCache = SmallLRUCache.newInstance(128);
        }
        return this.lobFileListCache;
    }
    
    public boolean isSysTableLocked() {
        return this.meta == null || this.meta.isLockedExclusively();
    }
    
    public boolean isSysTableLockedBy(final SessionLocal sessionLocal) {
        return this.meta == null || this.meta.isLockedExclusivelyBy(sessionLocal);
    }
    
    public TableLinkConnection getLinkConnection(final String s, final String s2, final String s3, final String s4) {
        if (this.linkConnections == null) {
            this.linkConnections = new HashMap<TableLinkConnection, TableLinkConnection>();
        }
        return TableLinkConnection.open(this.linkConnections, s, s2, s3, s4, this.dbSettings.shareLinkedConnections);
    }
    
    @Override
    public String toString() {
        return this.databaseShortName + ":" + super.toString();
    }
    
    public void shutdownImmediately() {
        this.closing = true;
        this.setPowerOffCount(1);
        try {
            this.checkPowerOff();
        }
        catch (final DbException ex) {}
        this.closeFiles();
        this.powerOffCount = 0;
    }
    
    @Override
    public TempFileDeleter getTempFileDeleter() {
        return this.tempFileDeleter;
    }
    
    public Table getFirstUserTable() {
        for (final Schema schema : this.schemas.values()) {
            for (final Table table : schema.getAllTablesAndViews(null)) {
                if (table.getCreateSQL() != null) {
                    if (table.isHidden()) {
                        continue;
                    }
                    if (schema.getId() == -1 && table.getName().equalsIgnoreCase("LOB_BLOCKS")) {
                        continue;
                    }
                    return table;
                }
            }
        }
        return null;
    }
    
    public void checkpoint() {
        if (this.persistent) {
            this.store.flush();
        }
        this.getTempFileDeleter().deleteUnused();
    }
    
    public void setReadOnly(final boolean readOnly) {
        this.readOnly = readOnly;
    }
    
    public void setCompactMode(final int compactMode) {
        this.compactMode = compactMode;
    }
    
    public SourceCompiler getCompiler() {
        if (this.compiler == null) {
            this.compiler = new SourceCompiler();
        }
        return this.compiler;
    }
    
    @Override
    public LobStorageInterface getLobStorage() {
        return this.lobStorage;
    }
    
    public SessionLocal getLobSession() {
        return this.lobSession;
    }
    
    public int getDefaultTableType() {
        return this.defaultTableType;
    }
    
    public void setDefaultTableType(final int defaultTableType) {
        this.defaultTableType = defaultTableType;
    }
    
    public DbSettings getSettings() {
        return this.dbSettings;
    }
    
    public <V> HashMap<String, V> newStringMap() {
        return (HashMap<String, V>)(this.dbSettings.caseInsensitiveIdentifiers ? new CaseInsensitiveMap() : new HashMap<String, V>());
    }
    
    public <V> HashMap<String, V> newStringMap(final int initialCapacity) {
        return (HashMap<String, V>)(this.dbSettings.caseInsensitiveIdentifiers ? new CaseInsensitiveMap(initialCapacity) : new HashMap<String, V>(initialCapacity));
    }
    
    public <V> ConcurrentHashMap<String, V> newConcurrentStringMap() {
        return (ConcurrentHashMap<String, V>)(this.dbSettings.caseInsensitiveIdentifiers ? new CaseInsensitiveConcurrentMap() : new ConcurrentHashMap<String, V>());
    }
    
    public boolean equalsIdentifiers(final String s, final String s2) {
        return s.equals(s2) || (this.dbSettings.caseInsensitiveIdentifiers && s.equalsIgnoreCase(s2));
    }
    
    public String sysIdentifier(final String s) {
        assert isUpperSysIdentifier(s);
        return this.dbSettings.databaseToLower ? StringUtils.toLowerEnglish(s) : s;
    }
    
    private static boolean isUpperSysIdentifier(final String s) {
        int length = s.length();
        if (length == 0) {
            return false;
        }
        final char char1 = s.charAt(0);
        if (char1 < 'A' || char1 > 'Z') {
            return false;
        }
        --length;
        for (int i = 1; i < length; ++i) {
            final char char2 = s.charAt(i);
            if ((char2 < 'A' || char2 > 'Z') && char2 != '_') {
                return false;
            }
        }
        if (length > 0) {
            final char char3 = s.charAt(length);
            if (char3 < 'A' || char3 > 'Z') {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int readLob(final long n, final byte[] array, final long n2, final byte[] array2, final int n3, final int n4) {
        throw DbException.getInternalError();
    }
    
    public int getPageSize() {
        return this.pageSize;
    }
    
    @Override
    public JavaObjectSerializer getJavaObjectSerializer() {
        this.initJavaObjectSerializer();
        return this.javaObjectSerializer;
    }
    
    private void initJavaObjectSerializer() {
        if (this.javaObjectSerializerInitialized) {
            return;
        }
        synchronized (this) {
            if (this.javaObjectSerializerInitialized) {
                return;
            }
            final String javaObjectSerializerName = this.javaObjectSerializerName;
            if (javaObjectSerializerName != null) {
                final String trim = javaObjectSerializerName.trim();
                if (!trim.isEmpty() && !trim.equals("null")) {
                    try {
                        this.javaObjectSerializer = JdbcUtils.loadUserClass(trim).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                    }
                    catch (final Exception ex) {
                        throw DbException.convert(ex);
                    }
                }
            }
            this.javaObjectSerializerInitialized = true;
        }
    }
    
    public void setJavaObjectSerializerName(final String javaObjectSerializerName) {
        synchronized (this) {
            this.javaObjectSerializerInitialized = false;
            this.javaObjectSerializerName = javaObjectSerializerName;
            this.getNextRemoteSettingsId();
        }
    }
    
    public TableEngine getTableEngine(final String s) {
        assert Thread.holdsLock(this);
        TableEngine value = this.tableEngines.get(s);
        if (value == null) {
            try {
                value = JdbcUtils.loadUserClass(s).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final Exception ex) {
                throw DbException.convert(ex);
            }
            this.tableEngines.put(s, value);
        }
        return value;
    }
    
    public Authenticator getAuthenticator() {
        return this.authenticator;
    }
    
    public void setAuthenticator(final Authenticator authenticator) {
        if (authenticator != null) {
            authenticator.init(this);
        }
        this.authenticator = authenticator;
    }
    
    @Override
    public ValueTimestampTimeZone currentTimestamp() {
        final Session threadLocalSession = SessionLocal.getThreadLocalSession();
        if (threadLocalSession != null) {
            return threadLocalSession.currentTimestamp();
        }
        throw DbException.getUnsupportedException("Unsafe comparison or cast");
    }
    
    @Override
    public TimeZoneProvider currentTimeZone() {
        final Session threadLocalSession = SessionLocal.getThreadLocalSession();
        if (threadLocalSession != null) {
            return threadLocalSession.currentTimeZone();
        }
        throw DbException.getUnsupportedException("Unsafe comparison or cast");
    }
    
    @Override
    public boolean zeroBasedEnums() {
        return this.dbSettings.zeroBasedEnums;
    }
    
    static {
        EMPTY_SESSION_ARRAY = new SessionLocal[0];
        boolean assert1 = false;
        assert assert1 = true;
        if (ASSERT = assert1) {
            META_LOCK_DEBUGGING = new ThreadLocal<SessionLocal>();
            META_LOCK_DEBUGGING_DB = new ThreadLocal<Database>();
            META_LOCK_DEBUGGING_STACK = new ThreadLocal<Throwable>();
        }
        else {
            META_LOCK_DEBUGGING = null;
            META_LOCK_DEBUGGING_DB = null;
            META_LOCK_DEBUGGING_STACK = null;
        }
    }
}
