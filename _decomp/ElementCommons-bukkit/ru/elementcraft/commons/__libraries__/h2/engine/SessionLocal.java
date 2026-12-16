// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.jdbc.meta.DatabaseMetaLocal;
import ru.elementcraft.commons.__libraries__.h2.jdbc.meta.DatabaseMeta;
import ru.elementcraft.commons.__libraries__.h2.api.JavaObjectSerializer;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobData;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataDatabase;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataInMemory;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.MVIndex;
import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.Store;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import ru.elementcraft.commons.__libraries__.h2.store.InDoubtTransaction;
import ru.elementcraft.commons.__libraries__.h2.message.TraceSystem;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.Analyze;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.MVTable;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.Transaction;
import java.util.LinkedList;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.h2.index.QueryExpressionIndex;
import ru.elementcraft.commons.__libraries__.h2.util.SmallLRUCache;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.command.Command;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import java.util.WeakHashMap;
import java.util.HashMap;
import java.util.Random;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.TransactionStore;

public final class SessionLocal extends Session implements TransactionStore.RollbackListener
{
    private static final String SYSTEM_IDENTIFIER_PREFIX = "_";
    private static int nextSerialId;
    private static final ThreadLocal<Session> THREAD_LOCAL_SESSION;
    private final int serialId;
    private final Database database;
    private final User user;
    private final int id;
    private NetworkConnectionInfo networkConnectionInfo;
    private final ArrayList<Table> locks;
    private boolean autoCommit;
    private Random random;
    private int lockTimeout;
    private HashMap<SequenceAndPrepared, RowNumberAndValue> nextValueFor;
    private WeakHashMap<Sequence, Value> currentValueFor;
    private Value lastIdentity;
    private HashMap<String, Savepoint> savepoints;
    private HashMap<String, Table> localTempTables;
    private HashMap<String, Index> localTempTableIndexes;
    private HashMap<String, Constraint> localTempTableConstraints;
    private int throttleMs;
    private long lastThrottleNs;
    private Command currentCommand;
    private boolean allowLiterals;
    private String currentSchemaName;
    private String[] schemaSearchPath;
    private Trace trace;
    private HashMap<String, ValueLob> removeLobMap;
    private int systemIdentifier;
    private HashMap<String, Procedure> procedures;
    private boolean autoCommitAtTransactionEnd;
    private String currentTransactionName;
    private volatile long cancelAtNs;
    private final ValueTimestampTimeZone sessionStart;
    private Instant commandStartOrEnd;
    private ValueTimestampTimeZone currentTimestamp;
    private HashMap<String, Value> variables;
    private int queryTimeout;
    private boolean commitOrRollbackDisabled;
    private Table waitForLock;
    private Thread waitForLockThread;
    private int modificationId;
    private int objectId;
    private final int queryCacheSize;
    private SmallLRUCache<String, Command> queryCache;
    private long modificationMetaID;
    private int createViewLevel;
    private volatile SmallLRUCache<Object, QueryExpressionIndex> viewIndexCache;
    private HashMap<Object, QueryExpressionIndex> derivedTableIndexCache;
    private boolean lazyQueryExecution;
    private BitSet nonKeywords;
    private TimeZoneProvider timeZone;
    private HashSet<Table> tablesToAnalyze;
    private LinkedList<TimeoutValue> temporaryResultLobs;
    private ArrayList<ValueLob> temporaryLobs;
    private Transaction transaction;
    private final AtomicReference<State> state;
    private long startStatement;
    private IsolationLevel isolationLevel;
    private long snapshotDataModificationId;
    private BitSet idsToRelease;
    private boolean truncateLargeLength;
    private boolean variableBinary;
    private boolean oldInformationSchema;
    private boolean quirksMode;
    
    static Session getThreadLocalSession() {
        final Session session = SessionLocal.THREAD_LOCAL_SESSION.get();
        if (session == null) {
            SessionLocal.THREAD_LOCAL_SESSION.remove();
        }
        return session;
    }
    
    public SessionLocal(final Database database, final User user, final int id) {
        this.serialId = SessionLocal.nextSerialId++;
        this.locks = Utils.newSmallArrayList();
        this.autoCommit = true;
        this.lastIdentity = ValueNull.INSTANCE;
        this.modificationMetaID = -1L;
        this.state = new AtomicReference<State>(State.INIT);
        this.startStatement = -1L;
        this.isolationLevel = IsolationLevel.READ_COMMITTED;
        this.database = database;
        this.queryTimeout = database.getSettings().maxQueryTimeout;
        this.queryCacheSize = database.getSettings().queryCacheSize;
        this.user = user;
        this.id = id;
        this.lockTimeout = database.getLockTimeout();
        final Schema mainSchema = database.getMainSchema();
        this.currentSchemaName = ((mainSchema != null) ? mainSchema.getName() : database.sysIdentifier("PUBLIC"));
        this.timeZone = DateTimeUtils.getTimeZone();
        final TimeZoneProvider timeZone = this.timeZone;
        final Instant now = Instant.now();
        this.commandStartOrEnd = now;
        this.sessionStart = DateTimeUtils.currentTimestamp(timeZone, now);
    }
    
    public void setLazyQueryExecution(final boolean lazyQueryExecution) {
        this.lazyQueryExecution = lazyQueryExecution;
    }
    
    public boolean isLazyQueryExecution() {
        return this.lazyQueryExecution;
    }
    
    public void setParsingCreateView(final boolean b) {
        this.createViewLevel += (b ? 1 : -1);
    }
    
    public boolean isParsingCreateView() {
        return this.createViewLevel != 0;
    }
    
    @Override
    public ArrayList<String> getClusterServers() {
        return new ArrayList<String>();
    }
    
    public boolean setCommitOrRollbackDisabled(final boolean commitOrRollbackDisabled) {
        final boolean commitOrRollbackDisabled2 = this.commitOrRollbackDisabled;
        this.commitOrRollbackDisabled = commitOrRollbackDisabled;
        return commitOrRollbackDisabled2;
    }
    
    private void initVariables() {
        if (this.variables == null) {
            this.variables = this.database.newStringMap();
        }
    }
    
    public void setVariable(final String s, Value copy) {
        this.initVariables();
        ++this.modificationId;
        Value value;
        if (copy == ValueNull.INSTANCE) {
            value = this.variables.remove(s);
        }
        else {
            if (copy instanceof ValueLob) {
                copy = ((ValueLob)copy).copy(this.database, -1);
            }
            value = this.variables.put(s, copy);
        }
        if (value instanceof ValueLob) {
            ((ValueLob)value).remove();
        }
    }
    
    public Value getVariable(final String key) {
        this.initVariables();
        final Value value = this.variables.get(key);
        return (value == null) ? ValueNull.INSTANCE : value;
    }
    
    public String[] getVariableNames() {
        if (this.variables == null) {
            return new String[0];
        }
        return this.variables.keySet().toArray(new String[0]);
    }
    
    public Table findLocalTempTable(final String key) {
        if (this.localTempTables == null) {
            return null;
        }
        return this.localTempTables.get(key);
    }
    
    public List<Table> getLocalTempTables() {
        if (this.localTempTables == null) {
            return Collections.emptyList();
        }
        return new ArrayList<Table>(this.localTempTables.values());
    }
    
    public void addLocalTempTable(final Table value) {
        if (this.localTempTables == null) {
            this.localTempTables = this.database.newStringMap();
        }
        if (this.localTempTables.putIfAbsent(value.getName(), value) != null) {
            final StringBuilder sb = new StringBuilder();
            value.getSQL(sb, 3).append(" AS ");
            Parser.quoteIdentifier(value.getName(), 3);
            throw DbException.get(42101, sb.toString());
        }
        ++this.modificationId;
    }
    
    public void removeLocalTempTable(final Table table) {
        ++this.modificationId;
        if (this.localTempTables != null) {
            this.localTempTables.remove(table.getName());
        }
        synchronized (this.database) {
            table.removeChildrenAndResources(this);
        }
    }
    
    public Index findLocalTempTableIndex(final String key) {
        if (this.localTempTableIndexes == null) {
            return null;
        }
        return this.localTempTableIndexes.get(key);
    }
    
    public HashMap<String, Index> getLocalTempTableIndexes() {
        if (this.localTempTableIndexes == null) {
            return new HashMap<String, Index>();
        }
        return this.localTempTableIndexes;
    }
    
    public void addLocalTempTableIndex(final Index value) {
        if (this.localTempTableIndexes == null) {
            this.localTempTableIndexes = this.database.newStringMap();
        }
        if (this.localTempTableIndexes.putIfAbsent(value.getName(), value) != null) {
            throw DbException.get(42111, value.getTraceSQL());
        }
    }
    
    public void removeLocalTempTableIndex(final Index index) {
        if (this.localTempTableIndexes != null) {
            this.localTempTableIndexes.remove(index.getName());
            synchronized (this.database) {
                index.removeChildrenAndResources(this);
            }
        }
    }
    
    public Constraint findLocalTempTableConstraint(final String key) {
        if (this.localTempTableConstraints == null) {
            return null;
        }
        return this.localTempTableConstraints.get(key);
    }
    
    public HashMap<String, Constraint> getLocalTempTableConstraints() {
        if (this.localTempTableConstraints == null) {
            return new HashMap<String, Constraint>();
        }
        return this.localTempTableConstraints;
    }
    
    public void addLocalTempTableConstraint(final Constraint value) {
        if (this.localTempTableConstraints == null) {
            this.localTempTableConstraints = this.database.newStringMap();
        }
        if (this.localTempTableConstraints.putIfAbsent(value.getName(), value) != null) {
            throw DbException.get(90045, value.getTraceSQL());
        }
    }
    
    void removeLocalTempTableConstraint(final Constraint constraint) {
        if (this.localTempTableConstraints != null) {
            this.localTempTableConstraints.remove(constraint.getName());
            synchronized (this.database) {
                constraint.removeChildrenAndResources(this);
            }
        }
    }
    
    @Override
    public boolean getAutoCommit() {
        return this.autoCommit;
    }
    
    public User getUser() {
        return this.user;
    }
    
    @Override
    public void setAutoCommit(final boolean autoCommit) {
        this.autoCommit = autoCommit;
    }
    
    public int getLockTimeout() {
        return this.lockTimeout;
    }
    
    public void setLockTimeout(final int n) {
        this.lockTimeout = n;
        if (this.hasTransaction()) {
            this.transaction.setTimeoutMillis(n);
        }
    }
    
    @Override
    public synchronized CommandInterface prepareCommand(final String s, final int n) {
        return this.prepareLocal(s);
    }
    
    public Prepared prepare(final String s) {
        return this.prepare(s, false, false);
    }
    
    public Prepared prepare(final String s, final boolean rightsChecked, final boolean literalsChecked) {
        final Parser parser = new Parser(this);
        parser.setRightsChecked(rightsChecked);
        parser.setLiteralsChecked(literalsChecked);
        return parser.prepare(s);
    }
    
    public Query prepareQueryExpression(final String s) {
        final Parser parser = new Parser(this);
        parser.setRightsChecked(true);
        parser.setLiteralsChecked(true);
        return parser.prepareQueryExpression(s);
    }
    
    public Command prepareLocal(final String s) {
        if (this.isClosed()) {
            throw DbException.get(90067, "session closed");
        }
        if (this.queryCacheSize > 0) {
            if (this.queryCache == null) {
                this.queryCache = SmallLRUCache.newInstance(this.queryCacheSize);
                this.modificationMetaID = this.database.getModificationMetaId();
            }
            else {
                final long modificationMetaId = this.database.getModificationMetaId();
                if (modificationMetaId != this.modificationMetaID) {
                    this.queryCache.clear();
                    this.modificationMetaID = modificationMetaId;
                }
                final Command prepareCommand = this.queryCache.get(s);
                if (prepareCommand != null && prepareCommand.canReuse()) {
                    prepareCommand.reuse();
                    return prepareCommand;
                }
            }
        }
        final Parser parser = new Parser(this);
        Command prepareCommand;
        try {
            prepareCommand = parser.prepareCommand(s);
        }
        finally {
            this.derivedTableIndexCache = null;
        }
        if (this.queryCache != null && prepareCommand.isCacheable()) {
            this.queryCache.put(s, prepareCommand);
        }
        return prepareCommand;
    }
    
    void scheduleDatabaseObjectIdForRelease(final int bitIndex) {
        if (this.idsToRelease == null) {
            this.idsToRelease = new BitSet();
        }
        this.idsToRelease.set(bitIndex);
    }
    
    public Database getDatabase() {
        return this.database;
    }
    
    public void commit(final boolean b) {
        this.beforeCommitOrRollback();
        if (this.hasTransaction()) {
            try {
                this.markUsedTablesAsUpdated();
                this.transaction.commit();
                this.removeTemporaryLobs(true);
                this.endTransaction();
            }
            finally {
                this.transaction = null;
            }
            if (!b) {
                this.cleanTempTables(false);
                if (this.autoCommitAtTransactionEnd) {
                    this.autoCommit = true;
                    this.autoCommitAtTransactionEnd = false;
                }
            }
            this.analyzeTables();
        }
    }
    
    private void markUsedTablesAsUpdated() {
        if (!this.locks.isEmpty()) {
            for (final Table table : this.locks) {
                if (table instanceof MVTable) {
                    ((MVTable)table).commit();
                }
            }
        }
    }
    
    private void analyzeTables() {
        if (this.tablesToAnalyze != null && Thread.holdsLock(this)) {
            final HashSet<Table> tablesToAnalyze = this.tablesToAnalyze;
            this.tablesToAnalyze = null;
            final int n = this.getDatabase().getSettings().analyzeSample / 10;
            final Iterator<Table> iterator = tablesToAnalyze.iterator();
            while (iterator.hasNext()) {
                Analyze.analyzeTable(this, iterator.next(), n, false);
            }
            this.database.unlockMeta(this);
            this.commit(true);
        }
    }
    
    private void removeTemporaryLobs(final boolean b) {
        if (this.temporaryLobs != null) {
            for (final ValueLob valueLob : this.temporaryLobs) {
                if (!valueLob.isLinkedToTable()) {
                    valueLob.remove();
                }
            }
            this.temporaryLobs.clear();
        }
        if (this.temporaryResultLobs != null && !this.temporaryResultLobs.isEmpty()) {
            final long n = System.nanoTime() - this.database.getSettings().lobTimeout * 1000000L;
            while (!this.temporaryResultLobs.isEmpty()) {
                final TimeoutValue timeoutValue = this.temporaryResultLobs.getFirst();
                if (b && timeoutValue.created - n >= 0L) {
                    break;
                }
                final ValueLob value = this.temporaryResultLobs.removeFirst().value;
                if (value.isLinkedToTable()) {
                    continue;
                }
                value.remove();
            }
        }
    }
    
    private void beforeCommitOrRollback() {
        if (this.commitOrRollbackDisabled && !this.locks.isEmpty()) {
            throw DbException.get(90058);
        }
        this.currentTransactionName = null;
        this.currentTimestamp = null;
        this.database.throwLastBackgroundException();
    }
    
    private void endTransaction() {
        if (this.removeLobMap != null && !this.removeLobMap.isEmpty()) {
            final Iterator<ValueLob> iterator = this.removeLobMap.values().iterator();
            while (iterator.hasNext()) {
                iterator.next().remove();
            }
            this.removeLobMap = null;
        }
        this.unlockAll();
        if (this.idsToRelease != null) {
            this.database.releaseDatabaseObjectIds(this.idsToRelease);
            this.idsToRelease = null;
        }
        if (this.hasTransaction() && !this.transaction.allowNonRepeatableRead()) {
            this.snapshotDataModificationId = this.database.getNextModificationDataId();
        }
    }
    
    public long getSnapshotDataModificationId() {
        return this.snapshotDataModificationId;
    }
    
    public void rollback() {
        this.beforeCommitOrRollback();
        if (this.hasTransaction()) {
            this.rollbackTo(null);
        }
        this.idsToRelease = null;
        this.cleanTempTables(false);
        if (this.autoCommitAtTransactionEnd) {
            this.autoCommit = true;
            this.autoCommitAtTransactionEnd = false;
        }
        this.endTransaction();
    }
    
    public void rollbackTo(final Savepoint savepoint) {
        final int n = (savepoint == null) ? 0 : savepoint.logIndex;
        if (this.hasTransaction()) {
            this.markUsedTablesAsUpdated();
            if (savepoint == null) {
                this.transaction.rollback();
                this.transaction = null;
            }
            else {
                this.transaction.rollbackToSavepoint(savepoint.transactionSavepoint);
            }
        }
        if (this.savepoints != null) {
            for (final String s : this.savepoints.keySet().toArray(new String[0])) {
                if (this.savepoints.get(s).logIndex > n) {
                    this.savepoints.remove(s);
                }
            }
        }
        if (this.queryCache != null) {
            this.queryCache.clear();
        }
    }
    
    @Override
    public boolean hasPendingTransaction() {
        return this.hasTransaction() && this.transaction.hasChanges() && this.transaction.getStatus() != 2;
    }
    
    public Savepoint setSavepoint() {
        final Savepoint savepoint = new Savepoint();
        savepoint.transactionSavepoint = this.getStatementSavepoint();
        return savepoint;
    }
    
    public int getId() {
        return this.id;
    }
    
    @Override
    public void cancel() {
        this.cancelAtNs = Utils.currentNanoTime();
    }
    
    void suspend() {
        this.cancel();
        if (this.transitionToState(State.SUSPENDED, false) == State.SLEEP) {
            this.close();
        }
    }
    
    @Override
    public void close() {
        if (this.state.getAndSet(State.CLOSED) != State.CLOSED) {
            try {
                this.database.throwLastBackgroundException();
                this.database.checkPowerOff();
                if (this.hasPreparedTransaction()) {
                    if (this.currentTransactionName != null) {
                        this.removeLobMap = null;
                    }
                    this.endTransaction();
                }
                else {
                    this.rollback();
                    this.removeTemporaryLobs(false);
                    this.cleanTempTables(true);
                    this.commit(true);
                }
                this.database.unlockMeta(this);
            }
            finally {
                this.database.removeSession(this);
            }
        }
    }
    
    public void registerTableAsLocked(final Table table) {
        if (SysProperties.CHECK && this.locks.contains(table)) {
            throw DbException.getInternalError(table.toString());
        }
        this.locks.add(table);
    }
    
    public void registerTableAsUpdated(final Table table) {
        if (!this.locks.contains(table)) {
            this.locks.add(table);
        }
    }
    
    void unlock(final Table o) {
        this.locks.remove(o);
    }
    
    private boolean hasTransaction() {
        return this.transaction != null;
    }
    
    private void unlockAll() {
        if (!this.locks.isEmpty()) {
            for (final Table table : this.locks.toArray(new Table[0])) {
                if (table != null) {
                    table.unlock(this);
                }
            }
            this.locks.clear();
        }
        Database.unlockMetaDebug(this);
        this.savepoints = null;
        this.sessionStateChanged = true;
    }
    
    private void cleanTempTables(final boolean b) {
        if (this.localTempTables != null && !this.localTempTables.isEmpty()) {
            final Iterator<Table> iterator = this.localTempTables.values().iterator();
            while (iterator.hasNext()) {
                final Table table = iterator.next();
                if (b || table.getOnCommitDrop()) {
                    ++this.modificationId;
                    table.setModified();
                    iterator.remove();
                    this.database.lockMeta(this);
                    table.removeChildrenAndResources(this);
                    if (!b) {
                        continue;
                    }
                    this.database.throwLastBackgroundException();
                }
                else {
                    if (!table.getOnCommitTruncate()) {
                        continue;
                    }
                    table.truncate(this);
                }
            }
        }
    }
    
    public Random getRandom() {
        if (this.random == null) {
            this.random = new Random();
        }
        return this.random;
    }
    
    @Override
    public Trace getTrace() {
        if (this.trace != null && !this.isClosed()) {
            return this.trace;
        }
        final String string = "jdbc[" + this.id + "]";
        if (this.isClosed()) {
            return new TraceSystem(null).getTrace(string);
        }
        return this.trace = this.database.getTraceSystem().getTrace(string);
    }
    
    public Value getNextValueFor(final Sequence key, final Prepared prepared) {
        final Mode mode = this.database.getMode();
        Value value;
        if (mode.nextValueReturnsDifferentValues || prepared == null) {
            value = key.getNext(this);
        }
        else {
            if (this.nextValueFor == null) {
                this.nextValueFor = new HashMap<SequenceAndPrepared, RowNumberAndValue>();
            }
            final SequenceAndPrepared sequenceAndPrepared = new SequenceAndPrepared(key, prepared);
            final RowNumberAndValue rowNumberAndValue = this.nextValueFor.get(sequenceAndPrepared);
            final long currentRowNumber = prepared.getCurrentRowNumber();
            if (rowNumberAndValue != null) {
                if (rowNumberAndValue.rowNumber == currentRowNumber) {
                    value = rowNumberAndValue.nextValue;
                }
                else {
                    value = (rowNumberAndValue.nextValue = key.getNext(this));
                    rowNumberAndValue.rowNumber = currentRowNumber;
                }
            }
            else {
                value = key.getNext(this);
                this.nextValueFor.put(sequenceAndPrepared, new RowNumberAndValue(currentRowNumber, value));
            }
        }
        WeakHashMap<Sequence, Value> currentValueFor = this.currentValueFor;
        if (currentValueFor == null) {
            currentValueFor = (this.currentValueFor = new WeakHashMap<Sequence, Value>());
        }
        currentValueFor.put(key, value);
        if (mode.takeGeneratedSequenceValue) {
            this.lastIdentity = value;
        }
        return value;
    }
    
    public Value getCurrentValueFor(final Sequence key) {
        final WeakHashMap<Sequence, Value> currentValueFor = this.currentValueFor;
        if (currentValueFor != null) {
            final Value value = currentValueFor.get(key);
            if (value != null) {
                return value;
            }
        }
        throw DbException.get(90148, key.getTraceSQL());
    }
    
    public void setLastIdentity(final Value lastIdentity) {
        this.lastIdentity = lastIdentity;
    }
    
    public Value getLastIdentity() {
        return this.lastIdentity;
    }
    
    public boolean containsUncommitted() {
        return this.transaction != null && this.transaction.hasChanges();
    }
    
    public void addSavepoint(final String key) {
        if (this.savepoints == null) {
            this.savepoints = this.database.newStringMap();
        }
        this.savepoints.put(key, this.setSavepoint());
    }
    
    public void rollbackToSavepoint(final String key) {
        this.beforeCommitOrRollback();
        final Savepoint savepoint;
        if (this.savepoints == null || (savepoint = this.savepoints.get(key)) == null) {
            throw DbException.get(90063, key);
        }
        this.rollbackTo(savepoint);
    }
    
    public void prepareCommit(final String currentTransactionName) {
        if (this.hasPendingTransaction()) {
            this.database.prepareCommit(this, currentTransactionName);
        }
        this.currentTransactionName = currentTransactionName;
    }
    
    public boolean hasPreparedTransaction() {
        return this.currentTransactionName != null;
    }
    
    public void setPreparedTransaction(final String s, final boolean b) {
        if (this.hasPreparedTransaction() && this.currentTransactionName.equals(s)) {
            if (b) {
                this.commit(false);
            }
            else {
                this.rollback();
            }
        }
        else {
            final ArrayList<InDoubtTransaction> inDoubtTransactions = this.database.getInDoubtTransactions();
            final int state = b ? 1 : 2;
            boolean b2 = false;
            for (final InDoubtTransaction inDoubtTransaction : inDoubtTransactions) {
                if (inDoubtTransaction.getTransactionName().equals(s)) {
                    inDoubtTransaction.setState(state);
                    b2 = true;
                    break;
                }
            }
            if (!b2) {
                throw DbException.get(90129, s);
            }
        }
    }
    
    @Override
    public boolean isClosed() {
        return this.state.get() == State.CLOSED;
    }
    
    public boolean isOpen() {
        final State state = this.state.get();
        this.checkSuspended(state);
        return state != State.CLOSED;
    }
    
    public void setThrottle(final int throttleMs) {
        this.throttleMs = throttleMs;
    }
    
    public void throttle() {
        if (this.throttleMs == 0) {
            return;
        }
        final long nanoTime = System.nanoTime();
        if (this.lastThrottleNs != 0L && nanoTime - this.lastThrottleNs < 50000000L) {
            return;
        }
        this.lastThrottleNs = Utils.nanoTimePlusMillis(nanoTime, this.throttleMs);
        final State transitionToState = this.transitionToState(State.THROTTLED, false);
        try {
            Thread.sleep(this.throttleMs);
        }
        catch (final InterruptedException ex) {}
        finally {
            this.transitionToState(transitionToState, false);
        }
    }
    
    private void setCurrentCommand(final Command currentCommand) {
        this.transitionToState((currentCommand == null) ? State.SLEEP : State.RUNNING, true);
        if (this.isOpen()) {
            this.currentCommand = currentCommand;
            this.commandStartOrEnd = Instant.now();
            if (currentCommand != null) {
                if (this.queryTimeout > 0) {
                    this.cancelAtNs = Utils.currentNanoTimePlusMillis(this.queryTimeout);
                }
            }
            else {
                if (this.currentTimestamp != null && !this.database.getMode().dateTimeValueWithinTransaction) {
                    this.currentTimestamp = null;
                }
                if (this.nextValueFor != null) {
                    this.nextValueFor.clear();
                }
            }
        }
    }
    
    private State transitionToState(final State newValue, final boolean b) {
        State expectedValue;
        while ((expectedValue = this.state.get()) != State.CLOSED && (!b || this.checkSuspended(expectedValue)) && !this.state.compareAndSet(expectedValue, newValue)) {}
        return expectedValue;
    }
    
    private boolean checkSuspended(final State state) {
        if (state == State.SUSPENDED) {
            this.close();
            throw DbException.get(90135);
        }
        return true;
    }
    
    public void checkCanceled() {
        this.throttle();
        final long cancelAtNs = this.cancelAtNs;
        if (cancelAtNs == 0L) {
            return;
        }
        if (System.nanoTime() - cancelAtNs >= 0L) {
            this.cancelAtNs = 0L;
            throw DbException.get(57014);
        }
    }
    
    public long getCancel() {
        return this.cancelAtNs;
    }
    
    public Command getCurrentCommand() {
        return this.currentCommand;
    }
    
    public ValueTimestampTimeZone getCommandStartOrEnd() {
        return DateTimeUtils.currentTimestamp(this.timeZone, this.commandStartOrEnd);
    }
    
    public boolean getAllowLiterals() {
        return this.allowLiterals;
    }
    
    public void setAllowLiterals(final boolean allowLiterals) {
        this.allowLiterals = allowLiterals;
    }
    
    public void setCurrentSchema(final Schema schema) {
        ++this.modificationId;
        if (this.queryCache != null) {
            this.queryCache.clear();
        }
        this.currentSchemaName = schema.getName();
    }
    
    @Override
    public String getCurrentSchemaName() {
        return this.currentSchemaName;
    }
    
    @Override
    public void setCurrentSchemaName(final String s) {
        this.setCurrentSchema(this.database.getSchema(s));
    }
    
    public JdbcConnection createConnection(final boolean b) {
        String s;
        if (b) {
            s = "jdbc:columnlist:connection";
        }
        else {
            s = "jdbc:default:connection";
        }
        return new JdbcConnection(this, this.getUser().getName(), s);
    }
    
    @Override
    public DataHandler getDataHandler() {
        return this.database;
    }
    
    public void removeAtCommit(final ValueLob value) {
        if (value.isLinkedToTable()) {
            if (this.removeLobMap == null) {
                this.removeLobMap = new HashMap<String, ValueLob>();
            }
            this.removeLobMap.put(value.toString(), value);
        }
    }
    
    public void removeAtCommitStop(final ValueLob valueLob) {
        if (valueLob.isLinkedToTable() && this.removeLobMap != null) {
            this.removeLobMap.remove(valueLob.toString());
        }
    }
    
    public String getNextSystemIdentifier(final String s) {
        String string;
        do {
            string = "_" + this.systemIdentifier++;
        } while (s.contains(string));
        return string;
    }
    
    public void addProcedure(final Procedure value) {
        if (this.procedures == null) {
            this.procedures = this.database.newStringMap();
        }
        this.procedures.put(value.getName(), value);
    }
    
    public void removeProcedure(final String key) {
        if (this.procedures != null) {
            this.procedures.remove(key);
        }
    }
    
    public Procedure getProcedure(final String key) {
        if (this.procedures == null) {
            return null;
        }
        return this.procedures.get(key);
    }
    
    public void setSchemaSearchPath(final String[] schemaSearchPath) {
        ++this.modificationId;
        this.schemaSearchPath = schemaSearchPath;
    }
    
    public String[] getSchemaSearchPath() {
        return this.schemaSearchPath;
    }
    
    @Override
    public int hashCode() {
        return this.serialId;
    }
    
    @Override
    public String toString() {
        return "#" + this.serialId + " (user: " + ((this.user == null) ? "<null>" : this.user.getName()) + ", " + this.state.get() + ")";
    }
    
    public void begin() {
        this.autoCommitAtTransactionEnd = true;
        this.autoCommit = false;
    }
    
    public ValueTimestampTimeZone getSessionStart() {
        return this.sessionStart;
    }
    
    public Set<Table> getLocks() {
        if (this.database.getLockMode() == 0 || this.locks.isEmpty()) {
            return Collections.emptySet();
        }
        final Object[] array = this.locks.toArray();
        switch (array.length) {
            case 1: {
                final Object o = array[0];
                if (o != null) {
                    return Collections.singleton(o);
                }
                return Collections.emptySet();
            }
            case 0: {
                return Collections.emptySet();
            }
            default: {
                final HashSet set = new HashSet();
                for (final Object o2 : array) {
                    if (o2 != null) {
                        set.add(o2);
                    }
                }
                return set;
            }
        }
    }
    
    public void waitIfExclusiveModeEnabled() {
        this.transitionToState(State.RUNNING, true);
        if (this.database.getLobSession() == this) {
            return;
        }
        while (this.isOpen()) {
            final SessionLocal exclusiveSession = this.database.getExclusiveSession();
            if (exclusiveSession == null) {
                break;
            }
            if (exclusiveSession == this) {
                break;
            }
            if (Thread.holdsLock(exclusiveSession)) {
                break;
            }
            try {
                Thread.sleep(100L);
            }
            catch (final InterruptedException ex) {}
        }
    }
    
    public Map<Object, QueryExpressionIndex> getViewIndexCache(final boolean b) {
        if (b) {
            if (this.derivedTableIndexCache == null) {
                this.derivedTableIndexCache = new HashMap<Object, QueryExpressionIndex>();
            }
            return this.derivedTableIndexCache;
        }
        SmallLRUCache<Object, QueryExpressionIndex> viewIndexCache = this.viewIndexCache;
        if (viewIndexCache == null) {
            viewIndexCache = (this.viewIndexCache = SmallLRUCache.newInstance(64));
        }
        return viewIndexCache;
    }
    
    public void setQueryTimeout(int queryTimeout) {
        final int maxQueryTimeout = this.database.getSettings().maxQueryTimeout;
        if (maxQueryTimeout != 0 && (maxQueryTimeout < queryTimeout || queryTimeout == 0)) {
            queryTimeout = maxQueryTimeout;
        }
        this.queryTimeout = queryTimeout;
        this.cancelAtNs = 0L;
    }
    
    public int getQueryTimeout() {
        return this.queryTimeout;
    }
    
    public void setWaitForLock(final Table waitForLock, final Thread waitForLockThread) {
        this.waitForLock = waitForLock;
        this.waitForLockThread = waitForLockThread;
    }
    
    public Table getWaitForLock() {
        return this.waitForLock;
    }
    
    public Thread getWaitForLockThread() {
        return this.waitForLockThread;
    }
    
    public int getModificationId() {
        return this.modificationId;
    }
    
    public Value getTransactionId() {
        if (this.transaction == null || !this.transaction.hasChanges()) {
            return ValueNull.INSTANCE;
        }
        return ValueVarchar.get(Long.toString(this.transaction.getSequenceNum()));
    }
    
    public int nextObjectId() {
        return this.objectId++;
    }
    
    public Transaction getTransaction() {
        if (this.transaction == null) {
            final Store store = this.database.getStore();
            if (store.getMvStore().isClosed()) {
                final Throwable backgroundException = this.database.getBackgroundException();
                this.database.shutdownImmediately();
                throw DbException.get(90098, backgroundException, new String[0]);
            }
            this.transaction = store.getTransactionStore().begin(this, this.lockTimeout, this.id, this.isolationLevel);
            this.startStatement = -1L;
        }
        return this.transaction;
    }
    
    private long getStatementSavepoint() {
        if (this.startStatement == -1L) {
            this.startStatement = this.getTransaction().setSavepoint();
        }
        return this.startStatement;
    }
    
    public void startStatementWithinTransaction(final Command currentCommand) {
        final Transaction transaction = this.getTransaction();
        if (transaction != null) {
            final HashSet set = new HashSet();
            if (currentCommand != null) {
                final Set<DbObject> dependencies = currentCommand.getDependencies();
                switch (transaction.getIsolationLevel()) {
                    case SNAPSHOT:
                    case SERIALIZABLE: {
                        if (!transaction.hasStatementDependencies()) {
                            final Iterator<Schema> iterator = this.database.getAllSchemasNoMeta().iterator();
                            while (iterator.hasNext()) {
                                for (final Table table : iterator.next().getAllTablesAndViews(null)) {
                                    if (table instanceof MVTable) {
                                        addTableToDependencies((MVTable)table, set);
                                    }
                                }
                            }
                            break;
                        }
                    }
                    case READ_COMMITTED:
                    case READ_UNCOMMITTED: {
                        for (final DbObject dbObject : dependencies) {
                            if (dbObject instanceof MVTable) {
                                addTableToDependencies((MVTable)dbObject, set);
                            }
                        }
                        break;
                    }
                    case REPEATABLE_READ: {
                        final HashSet set2 = new HashSet();
                        for (final DbObject dbObject2 : dependencies) {
                            if (dbObject2 instanceof MVTable) {
                                addTableToDependencies((MVTable)dbObject2, set, set2);
                            }
                        }
                        break;
                    }
                }
            }
            transaction.markStatementStart(set);
        }
        this.startStatement = -1L;
        if (currentCommand != null) {
            this.setCurrentCommand(currentCommand);
        }
    }
    
    private static void addTableToDependencies(final MVTable mvTable, final HashSet<MVMap<Object, VersionedValue<Object>>> set) {
        for (final Index index : mvTable.getIndexes()) {
            if (index instanceof MVIndex) {
                set.add(((MVIndex<Object, Object>)index).getMVMap());
            }
        }
    }
    
    private static void addTableToDependencies(final MVTable e, final HashSet<MVMap<Object, VersionedValue<Object>>> set, final HashSet<MVTable> set2) {
        if (!set2.add(e)) {
            return;
        }
        addTableToDependencies(e, set);
        final ArrayList<Constraint> constraints = e.getConstraints();
        if (constraints != null) {
            final Iterator<Constraint> iterator = constraints.iterator();
            while (iterator.hasNext()) {
                final Table table = iterator.next().getTable();
                if (table != e && table instanceof MVTable) {
                    addTableToDependencies((MVTable)table, set, set2);
                }
            }
        }
    }
    
    public void endStatement() {
        this.setCurrentCommand(null);
        if (this.hasTransaction()) {
            this.transaction.markStatementEnd();
        }
        this.startStatement = -1L;
    }
    
    public void clearViewIndexCache() {
        this.viewIndexCache = null;
    }
    
    @Override
    public ValueLob addTemporaryLob(final ValueLob e) {
        final LobData lobData = e.getLobData();
        if (lobData instanceof LobDataInMemory) {
            return e;
        }
        final int tableId = ((LobDataDatabase)lobData).getTableId();
        if (tableId == -3 || tableId == -2) {
            if (this.temporaryResultLobs == null) {
                this.temporaryResultLobs = new LinkedList<TimeoutValue>();
            }
            this.temporaryResultLobs.add(new TimeoutValue(e));
        }
        else {
            if (this.temporaryLobs == null) {
                this.temporaryLobs = new ArrayList<ValueLob>();
            }
            this.temporaryLobs.add(e);
        }
        return e;
    }
    
    @Override
    public boolean isRemote() {
        return false;
    }
    
    public void markTableForAnalyze(final Table e) {
        if (this.tablesToAnalyze == null) {
            this.tablesToAnalyze = new HashSet<Table>();
        }
        this.tablesToAnalyze.add(e);
    }
    
    public State getState() {
        return (this.getBlockingSessionId() != 0) ? State.BLOCKED : this.state.get();
    }
    
    public int getBlockingSessionId() {
        return (this.transaction == null) ? 0 : this.transaction.getBlockerId();
    }
    
    @Override
    public void onRollback(final MVMap<Object, VersionedValue<Object>> mvMap, final Object o, final VersionedValue<Object> versionedValue, final VersionedValue<Object> versionedValue2) {
        final MVTable table = this.database.getStore().getTable(mvMap.getName());
        if (table != null) {
            final Row row = (versionedValue == null) ? null : versionedValue.getCurrentValue();
            final Row row2 = (versionedValue2 == null) ? null : versionedValue2.getCurrentValue();
            table.fireAfterRow(this, row, row2, true);
            if (table.getContainsLargeObject()) {
                if (row != null) {
                    for (int i = 0; i < row.getColumnCount(); ++i) {
                        final Value value = row.getValue(i);
                        if (value instanceof ValueLob) {
                            this.removeAtCommit((ValueLob)value);
                        }
                    }
                }
                if (row2 != null) {
                    for (int j = 0; j < row2.getColumnCount(); ++j) {
                        final Value value2 = row2.getValue(j);
                        if (value2 instanceof ValueLob) {
                            this.removeAtCommitStop((ValueLob)value2);
                        }
                    }
                }
            }
        }
    }
    
    public NetworkConnectionInfo getNetworkConnectionInfo() {
        return this.networkConnectionInfo;
    }
    
    @Override
    public void setNetworkConnectionInfo(final NetworkConnectionInfo networkConnectionInfo) {
        this.networkConnectionInfo = networkConnectionInfo;
    }
    
    @Override
    public ValueTimestampTimeZone currentTimestamp() {
        ValueTimestampTimeZone currentTimestamp = this.currentTimestamp;
        if (currentTimestamp == null) {
            currentTimestamp = (this.currentTimestamp = DateTimeUtils.currentTimestamp(this.timeZone, this.commandStartOrEnd));
        }
        return currentTimestamp;
    }
    
    @Override
    public Mode getMode() {
        return this.database.getMode();
    }
    
    @Override
    public JavaObjectSerializer getJavaObjectSerializer() {
        return this.database.getJavaObjectSerializer();
    }
    
    @Override
    public IsolationLevel getIsolationLevel() {
        return this.isolationLevel;
    }
    
    @Override
    public void setIsolationLevel(final IsolationLevel isolationLevel) {
        this.commit(false);
        this.isolationLevel = isolationLevel;
    }
    
    public BitSet getNonKeywords() {
        return this.nonKeywords;
    }
    
    public void setNonKeywords(final BitSet nonKeywords) {
        this.nonKeywords = nonKeywords;
    }
    
    @Override
    public StaticSettings getStaticSettings() {
        StaticSettings staticSettings = this.staticSettings;
        if (staticSettings == null) {
            final DbSettings settings = this.database.getSettings();
            staticSettings = (this.staticSettings = new StaticSettings(settings.databaseToUpper, settings.databaseToLower, settings.caseInsensitiveIdentifiers));
        }
        return staticSettings;
    }
    
    @Override
    public DynamicSettings getDynamicSettings() {
        return new DynamicSettings(this.database.getMode(), this.timeZone);
    }
    
    @Override
    public TimeZoneProvider currentTimeZone() {
        return this.timeZone;
    }
    
    public void setTimeZone(final TimeZoneProvider timeZone) {
        if (!timeZone.equals(this.timeZone)) {
            this.timeZone = timeZone;
            final ValueTimestampTimeZone currentTimestamp = this.currentTimestamp;
            if (currentTimestamp != null) {
                final long dateValue = currentTimestamp.getDateValue();
                final long timeNanos = currentTimestamp.getTimeNanos();
                final int timeZoneOffsetSeconds = currentTimestamp.getTimeZoneOffsetSeconds();
                this.currentTimestamp = DateTimeUtils.timestampTimeZoneAtOffset(dateValue, timeNanos, timeZoneOffsetSeconds, timeZone.getTimeZoneOffsetUTC(DateTimeUtils.getEpochSeconds(dateValue, timeNanos, timeZoneOffsetSeconds)));
            }
            ++this.modificationId;
        }
    }
    
    public boolean areEqual(final Value value, final Value value2) {
        return value.compareTo(value2, this, this.database.getCompareMode()) == 0;
    }
    
    public int compare(final Value value, final Value value2) {
        return value.compareTo(value2, this, this.database.getCompareMode());
    }
    
    public int compareWithNull(final Value value, final Value value2, final boolean b) {
        return value.compareWithNull(value2, b, this, this.database.getCompareMode());
    }
    
    public int compareTypeSafe(final Value value, final Value value2) {
        return value.compareTypeSafe(value2, this.database.getCompareMode(), this);
    }
    
    public void setTruncateLargeLength(final boolean truncateLargeLength) {
        this.truncateLargeLength = truncateLargeLength;
    }
    
    public boolean isTruncateLargeLength() {
        return this.truncateLargeLength;
    }
    
    public void setVariableBinary(final boolean variableBinary) {
        this.variableBinary = variableBinary;
    }
    
    public boolean isVariableBinary() {
        return this.variableBinary;
    }
    
    public void setOldInformationSchema(final boolean oldInformationSchema) {
        this.oldInformationSchema = oldInformationSchema;
    }
    
    @Override
    public boolean isOldInformationSchema() {
        return this.oldInformationSchema;
    }
    
    @Override
    public DatabaseMeta getDatabaseMeta() {
        return new DatabaseMetaLocal(this);
    }
    
    @Override
    public boolean zeroBasedEnums() {
        return this.database.zeroBasedEnums();
    }
    
    public void setQuirksMode(final boolean quirksMode) {
        this.quirksMode = quirksMode;
    }
    
    public boolean isQuirksMode() {
        return this.quirksMode || this.database.isStarting();
    }
    
    @Override
    public Session setThreadLocalSession() {
        final Session session = SessionLocal.THREAD_LOCAL_SESSION.get();
        SessionLocal.THREAD_LOCAL_SESSION.set(this);
        return session;
    }
    
    @Override
    public void resetThreadLocalSession(final Session value) {
        if (value == null) {
            SessionLocal.THREAD_LOCAL_SESSION.remove();
        }
        else {
            SessionLocal.THREAD_LOCAL_SESSION.set(value);
        }
    }
    
    static {
        THREAD_LOCAL_SESSION = new ThreadLocal<Session>();
    }
    
    public enum State
    {
        INIT, 
        RUNNING, 
        BLOCKED, 
        SLEEP, 
        THROTTLED, 
        SUSPENDED, 
        CLOSED;
    }
    
    private static final class SequenceAndPrepared
    {
        private final Sequence sequence;
        private final Prepared prepared;
        
        SequenceAndPrepared(final Sequence sequence, final Prepared prepared) {
            this.sequence = sequence;
            this.prepared = prepared;
        }
        
        @Override
        public int hashCode() {
            return 31 * (31 + this.prepared.hashCode()) + this.sequence.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || o.getClass() != SequenceAndPrepared.class) {
                return false;
            }
            final SequenceAndPrepared sequenceAndPrepared = (SequenceAndPrepared)o;
            return this.sequence == sequenceAndPrepared.sequence && this.prepared == sequenceAndPrepared.prepared;
        }
    }
    
    private static final class RowNumberAndValue
    {
        long rowNumber;
        Value nextValue;
        
        RowNumberAndValue(final long rowNumber, final Value nextValue) {
            this.rowNumber = rowNumber;
            this.nextValue = nextValue;
        }
    }
    
    public static class Savepoint
    {
        int logIndex;
        long transactionSavepoint;
    }
    
    public static class TimeoutValue
    {
        final long created;
        final ValueLob value;
        
        TimeoutValue(final ValueLob value) {
            this.created = System.nanoTime();
            this.value = value;
        }
    }
}
