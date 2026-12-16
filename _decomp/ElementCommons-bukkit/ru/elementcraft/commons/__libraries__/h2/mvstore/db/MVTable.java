// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import ru.elementcraft.commons.__libraries__.h2.mode.DefaultNullOrdering;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.table.TableType;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.constraint.ConstraintReferential;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStoreException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.Transaction;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.index.IndexType;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateTableData;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.TransactionStore;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.util.DebuggingThreadLocal;
import ru.elementcraft.commons.__libraries__.h2.table.TableBase;

public class MVTable extends TableBase
{
    public static final DebuggingThreadLocal<String> WAITING_FOR_LOCK;
    public static final DebuggingThreadLocal<ArrayList<String>> EXCLUSIVE_LOCKS;
    public static final DebuggingThreadLocal<ArrayList<String>> SHARED_LOCKS;
    private static final String NO_EXTRA_INFO = "";
    private final boolean containsLargeObject;
    private volatile SessionLocal lockExclusiveSession;
    private final ConcurrentHashMap<SessionLocal, SessionLocal> lockSharedSessions;
    private Column rowIdColumn;
    private final MVPrimaryIndex primaryIndex;
    private final ArrayList<Index> indexes;
    private final AtomicLong lastModificationId;
    private final ArrayDeque<SessionLocal> waitingSessions;
    private final Trace traceLock;
    private final AtomicInteger changesUntilAnalyze;
    private int nextAnalyze;
    private final Store store;
    private final TransactionStore transactionStore;
    
    public MVTable(final CreateTableData createTableData, final Store store) {
        super(createTableData);
        this.lockSharedSessions = new ConcurrentHashMap<SessionLocal, SessionLocal>();
        this.indexes = Utils.newSmallArrayList();
        this.lastModificationId = new AtomicLong();
        this.waitingSessions = new ArrayDeque<SessionLocal>();
        this.isHidden = createTableData.isHidden;
        boolean containsLargeObject = false;
        final Column[] columns = this.getColumns();
        for (int length = columns.length, i = 0; i < length; ++i) {
            if (DataType.isLargeObject(columns[i].getType().getValueType())) {
                containsLargeObject = true;
                break;
            }
        }
        this.containsLargeObject = containsLargeObject;
        this.nextAnalyze = this.database.getSettings().analyzeAuto;
        this.changesUntilAnalyze = ((this.nextAnalyze <= 0) ? null : new AtomicInteger(this.nextAnalyze));
        this.store = store;
        this.transactionStore = store.getTransactionStore();
        this.traceLock = this.database.getTrace(7);
        this.primaryIndex = new MVPrimaryIndex(this.database, this, this.getId(), IndexColumn.wrap(this.getColumns()), IndexType.createScan(true));
        this.indexes.add(this.primaryIndex);
    }
    
    public String getMapName() {
        return this.primaryIndex.getMapName();
    }
    
    @Override
    public boolean lock(final SessionLocal sessionLocal, final int n) {
        if (this.database.getLockMode() == 0) {
            sessionLocal.registerTableAsUpdated(this);
            return false;
        }
        if (n == 0 && this.lockExclusiveSession == null) {
            return false;
        }
        if (this.lockExclusiveSession == sessionLocal) {
            return true;
        }
        if (n != 2 && this.lockSharedSessions.containsKey(sessionLocal)) {
            return true;
        }
        synchronized (this) {
            if (n != 2 && this.lockSharedSessions.containsKey(sessionLocal)) {
                return true;
            }
            sessionLocal.setWaitForLock(this, Thread.currentThread());
            if (SysProperties.THREAD_DEADLOCK_DETECTOR) {
                MVTable.WAITING_FOR_LOCK.set(this.getName());
            }
            this.waitingSessions.addLast(sessionLocal);
            try {
                this.doLock1(sessionLocal, n);
            }
            finally {
                sessionLocal.setWaitForLock(null, null);
                if (SysProperties.THREAD_DEADLOCK_DETECTOR) {
                    MVTable.WAITING_FOR_LOCK.remove();
                }
                this.waitingSessions.remove(sessionLocal);
            }
        }
        return false;
    }
    
    private void doLock1(final SessionLocal sessionLocal, final int n) {
        this.traceLock(sessionLocal, n, TraceLockEvent.TRACE_LOCK_REQUESTING_FOR, "");
        long nanoTimePlusMillis = 0L;
        int n2 = 0;
        while (this.waitingSessions.getFirst() != sessionLocal || this.lockExclusiveSession != null || !this.doLock2(sessionLocal, n)) {
            if (n2 != 0) {
                final ArrayList<SessionLocal> checkDeadlock = this.checkDeadlock(sessionLocal, null, null);
                if (checkDeadlock != null) {
                    throw DbException.get(40001, getDeadlockDetails(checkDeadlock, n));
                }
            }
            else {
                n2 = 1;
            }
            final long nanoTime = System.nanoTime();
            if (nanoTimePlusMillis == 0L) {
                nanoTimePlusMillis = Utils.nanoTimePlusMillis(nanoTime, sessionLocal.getLockTimeout());
            }
            else if (nanoTime - nanoTimePlusMillis >= 0L) {
                this.traceLock(sessionLocal, n, TraceLockEvent.TRACE_LOCK_TIMEOUT_AFTER, Integer.toString(sessionLocal.getLockTimeout()));
                throw DbException.get(50200, this.getName());
            }
            try {
                this.traceLock(sessionLocal, n, TraceLockEvent.TRACE_LOCK_WAITING_FOR, "");
                long min = Math.min(100L, (nanoTimePlusMillis - nanoTime) / 1000000L);
                if (min == 0L) {
                    min = 1L;
                }
                this.wait(min);
            }
            catch (final InterruptedException ex) {}
        }
    }
    
    private boolean doLock2(final SessionLocal sessionLocal, final int n) {
        switch (n) {
            case 2: {
                final int size = this.lockSharedSessions.size();
                if (size == 0) {
                    this.traceLock(sessionLocal, n, TraceLockEvent.TRACE_LOCK_ADDED_FOR, "");
                    sessionLocal.registerTableAsLocked(this);
                }
                else {
                    if (size != 1 || !this.lockSharedSessions.containsKey(sessionLocal)) {
                        return false;
                    }
                    this.traceLock(sessionLocal, n, TraceLockEvent.TRACE_LOCK_ADD_UPGRADED_FOR, "");
                }
                this.lockExclusiveSession = sessionLocal;
                if (SysProperties.THREAD_DEADLOCK_DETECTOR) {
                    this.addLockToDebugList(MVTable.EXCLUSIVE_LOCKS);
                    break;
                }
                break;
            }
            case 1: {
                if (this.lockSharedSessions.putIfAbsent(sessionLocal, sessionLocal) != null) {
                    break;
                }
                this.traceLock(sessionLocal, n, TraceLockEvent.TRACE_LOCK_OK, "");
                sessionLocal.registerTableAsLocked(this);
                if (SysProperties.THREAD_DEADLOCK_DETECTOR) {
                    this.addLockToDebugList(MVTable.SHARED_LOCKS);
                    break;
                }
                break;
            }
        }
        return true;
    }
    
    private void addLockToDebugList(final DebuggingThreadLocal<ArrayList<String>> debuggingThreadLocal) {
        ArrayList list = debuggingThreadLocal.get();
        if (list == null) {
            list = new ArrayList();
            debuggingThreadLocal.set(list);
        }
        list.add(this.getName());
    }
    
    private void traceLock(final SessionLocal sessionLocal, final int n, final TraceLockEvent traceLockEvent, final String s) {
        if (this.traceLock.isDebugEnabled()) {
            this.traceLock.debug("{0} {1} {2} {3} {4}", sessionLocal.getId(), lockTypeToString(n), traceLockEvent.getEventText(), this.getName(), s);
        }
    }
    
    @Override
    public void unlock(final SessionLocal sessionLocal) {
        if (this.database != null) {
            int n;
            if (this.lockExclusiveSession == sessionLocal) {
                n = 2;
                this.lockSharedSessions.remove(sessionLocal);
                this.lockExclusiveSession = null;
                if (SysProperties.THREAD_DEADLOCK_DETECTOR) {
                    final ArrayList list = MVTable.EXCLUSIVE_LOCKS.get();
                    if (list != null) {
                        list.remove(this.getName());
                    }
                }
            }
            else {
                n = ((this.lockSharedSessions.remove(sessionLocal) != null) ? 1 : 0);
                if (SysProperties.THREAD_DEADLOCK_DETECTOR) {
                    final ArrayList list2 = MVTable.SHARED_LOCKS.get();
                    if (list2 != null) {
                        list2.remove(this.getName());
                    }
                }
            }
            this.traceLock(sessionLocal, n, TraceLockEvent.TRACE_LOCK_UNLOCK, "");
            if (n != 0 && !this.waitingSessions.isEmpty()) {
                synchronized (this) {
                    this.notifyAll();
                }
            }
        }
    }
    
    @Override
    public void close(final SessionLocal sessionLocal) {
    }
    
    @Override
    public Row getRow(final SessionLocal sessionLocal, final long n) {
        return this.primaryIndex.getRow(sessionLocal, n);
    }
    
    @Override
    public Index addIndex(final SessionLocal sessionLocal, final String s, final int i, IndexColumn[] prepareColumns, final int n, final IndexType indexType, final boolean b, final String comment) {
        prepareColumns = prepareColumns(this.database, prepareColumns, indexType);
        final boolean b2 = this.isTemporary() && !this.isGlobalTemporary();
        if (!b2) {
            this.database.lockMeta(sessionLocal);
        }
        int mainIndexColumn = (this.primaryIndex.getMainIndexColumn() != -1) ? -1 : TableBase.getMainIndexColumn(indexType, prepareColumns);
        if (this.database.isStarting()) {
            if (this.transactionStore.hasMap("index." + i)) {
                mainIndexColumn = -1;
            }
        }
        else if (this.primaryIndex.getRowCountMax() != 0L) {
            mainIndexColumn = -1;
        }
        Index e;
        if (mainIndexColumn != -1) {
            this.primaryIndex.setMainIndexColumn(mainIndexColumn);
            e = new MVDelegateIndex(this, i, s, this.primaryIndex, indexType);
        }
        else if (indexType.isSpatial()) {
            e = new MVSpatialIndex(sessionLocal.getDatabase(), this, i, s, prepareColumns, n, indexType);
        }
        else {
            e = new MVSecondaryIndex(sessionLocal.getDatabase(), this, i, s, prepareColumns, n, indexType);
        }
        if (e.needRebuild()) {
            this.rebuildIndex(sessionLocal, (MVIndex<?, ?>)e, s);
        }
        e.setTemporary(this.isTemporary());
        if (e.getCreateSQL() != null) {
            e.setComment(comment);
            if (b2) {
                sessionLocal.addLocalTempTableIndex(e);
            }
            else {
                this.database.addSchemaObject(sessionLocal, e);
            }
        }
        this.indexes.add(e);
        this.setModified();
        return e;
    }
    
    private void rebuildIndex(final SessionLocal sessionLocal, final MVIndex<?, ?> mvIndex, final String s) {
        try {
            if (!sessionLocal.getDatabase().isPersistent() || mvIndex instanceof MVSpatialIndex) {
                this.rebuildIndexBuffered(sessionLocal, mvIndex);
            }
            else {
                this.rebuildIndexBlockMerge(sessionLocal, mvIndex);
            }
        }
        catch (final DbException ex) {
            this.getSchema().freeUniqueName(s);
            try {
                mvIndex.remove(sessionLocal);
            }
            catch (final DbException ex2) {
                this.trace.error(ex2, "could not remove index");
                throw ex2;
            }
            throw ex;
        }
    }
    
    private void rebuildIndexBlockMerge(final SessionLocal sessionLocal, final MVIndex<?, ?> mvIndex) {
        final Index scanIndex = this.getScanIndex(sessionLocal);
        final long rowCount;
        long lng = rowCount = scanIndex.getRowCount(sessionLocal);
        final Cursor find = scanIndex.find(sessionLocal, null, null);
        long n = 0L;
        final Store store = sessionLocal.getDatabase().getStore();
        final int initialCapacity = this.database.getMaxMemoryRows() / 2;
        final ArrayList list = new ArrayList<Row>(initialCapacity);
        final String string = this.getName() + ':' + mvIndex.getName();
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        while (find.next()) {
            list.add(find.get());
            this.database.setProgress(1, string, n++, rowCount);
            if (list.size() >= initialCapacity) {
                sortRows((ArrayList<? extends SearchRow>)list, mvIndex);
                final String nextTemporaryMapName = store.nextTemporaryMapName();
                mvIndex.addRowsToBuffer((List)list, nextTemporaryMapName);
                smallArrayList.add(nextTemporaryMapName);
                list.clear();
            }
            --lng;
        }
        sortRows((ArrayList<? extends SearchRow>)list, mvIndex);
        if (!smallArrayList.isEmpty()) {
            final String nextTemporaryMapName2 = store.nextTemporaryMapName();
            mvIndex.addRowsToBuffer((List)list, nextTemporaryMapName2);
            smallArrayList.add(nextTemporaryMapName2);
            list.clear();
            mvIndex.addBufferedRows((List)smallArrayList);
        }
        else {
            addRowsToIndex(sessionLocal, (ArrayList<Row>)list, mvIndex);
        }
        if (lng != 0L) {
            throw DbException.getInternalError("rowcount remaining=" + lng + ' ' + this.getName());
        }
    }
    
    private void rebuildIndexBuffered(final SessionLocal sessionLocal, final Index index) {
        final Index scanIndex = this.getScanIndex(sessionLocal);
        final long rowCount;
        long lng = rowCount = scanIndex.getRowCount(sessionLocal);
        final Cursor find = scanIndex.find(sessionLocal, null, null);
        long n = 0L;
        final int initialCapacity = (int)Math.min(rowCount, this.database.getMaxMemoryRows());
        final ArrayList list = new ArrayList<Row>(initialCapacity);
        final String string = this.getName() + ':' + index.getName();
        while (find.next()) {
            list.add(find.get());
            this.database.setProgress(1, string, n++, rowCount);
            if (list.size() >= initialCapacity) {
                addRowsToIndex(sessionLocal, (ArrayList<Row>)list, index);
            }
            --lng;
        }
        addRowsToIndex(sessionLocal, (ArrayList<Row>)list, index);
        if (lng != 0L) {
            throw DbException.getInternalError("rowcount remaining=" + lng + ' ' + this.getName());
        }
    }
    
    @Override
    public void removeRow(final SessionLocal sessionLocal, final Row row) {
        this.syncLastModificationIdWithDatabase();
        final Transaction transaction = sessionLocal.getTransaction();
        final long setSavepoint = transaction.setSavepoint();
        try {
            for (int i = this.indexes.size() - 1; i >= 0; --i) {
                this.indexes.get(i).remove(sessionLocal, row);
            }
        }
        catch (final Throwable t) {
            try {
                transaction.rollbackToSavepoint(setSavepoint);
            }
            catch (final Throwable exception) {
                t.addSuppressed(exception);
            }
            throw DbException.convert(t);
        }
        this.analyzeIfRequired(sessionLocal);
    }
    
    @Override
    public long truncate(final SessionLocal sessionLocal) {
        this.syncLastModificationIdWithDatabase();
        final long rowCountApproximation = this.getRowCountApproximation(sessionLocal);
        for (int i = this.indexes.size() - 1; i >= 0; --i) {
            this.indexes.get(i).truncate(sessionLocal);
        }
        if (this.changesUntilAnalyze != null) {
            this.changesUntilAnalyze.set(this.nextAnalyze);
        }
        return rowCountApproximation;
    }
    
    @Override
    public void addRow(final SessionLocal sessionLocal, final Row row) {
        this.syncLastModificationIdWithDatabase();
        final Transaction transaction = sessionLocal.getTransaction();
        final long setSavepoint = transaction.setSavepoint();
        try {
            final Iterator<Index> iterator = this.indexes.iterator();
            while (iterator.hasNext()) {
                iterator.next().add(sessionLocal, row);
            }
        }
        catch (final Throwable t) {
            try {
                transaction.rollbackToSavepoint(setSavepoint);
            }
            catch (final Throwable exception) {
                t.addSuppressed(exception);
            }
            throw DbException.convert(t);
        }
        this.analyzeIfRequired(sessionLocal);
    }
    
    @Override
    public void updateRow(final SessionLocal sessionLocal, final Row row, final Row row2) {
        row2.setKey(row.getKey());
        this.syncLastModificationIdWithDatabase();
        final Transaction transaction = sessionLocal.getTransaction();
        final long setSavepoint = transaction.setSavepoint();
        try {
            final Iterator<Index> iterator = this.indexes.iterator();
            while (iterator.hasNext()) {
                iterator.next().update(sessionLocal, row, row2);
            }
        }
        catch (final Throwable t) {
            try {
                transaction.rollbackToSavepoint(setSavepoint);
            }
            catch (final Throwable exception) {
                t.addSuppressed(exception);
            }
            throw DbException.convert(t);
        }
        this.analyzeIfRequired(sessionLocal);
    }
    
    @Override
    public Row lockRow(final SessionLocal sessionLocal, final Row row) {
        final Row lockRow = this.primaryIndex.lockRow(sessionLocal, row);
        if (lockRow == null || !row.hasSharedData(lockRow)) {
            this.syncLastModificationIdWithDatabase();
        }
        return lockRow;
    }
    
    private void analyzeIfRequired(final SessionLocal sessionLocal) {
        if (this.changesUntilAnalyze != null && this.changesUntilAnalyze.decrementAndGet() == 0) {
            if (this.nextAnalyze <= 1073741823) {
                this.nextAnalyze *= 2;
            }
            this.changesUntilAnalyze.set(this.nextAnalyze);
            sessionLocal.markTableForAnalyze(this);
        }
    }
    
    @Override
    public Index getScanIndex(final SessionLocal sessionLocal) {
        return this.primaryIndex;
    }
    
    @Override
    public ArrayList<Index> getIndexes() {
        return this.indexes;
    }
    
    @Override
    public long getMaxDataModificationId() {
        return this.lastModificationId.get();
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        if (this.containsLargeObject) {
            this.truncate(sessionLocal);
            this.database.getLobStorage().removeAllForTable(this.getId());
            this.database.lockMeta(sessionLocal);
        }
        this.database.getStore().removeTable(this);
        super.removeChildrenAndResources(sessionLocal);
        while (this.indexes.size() > 1) {
            final Index o = this.indexes.get(1);
            o.remove(sessionLocal);
            if (o.getName() != null) {
                this.database.removeSchemaObject(sessionLocal, o);
            }
            this.indexes.remove(o);
        }
        this.primaryIndex.remove(sessionLocal);
        this.indexes.clear();
        this.close(sessionLocal);
        this.invalidate();
    }
    
    @Override
    public long getRowCount(final SessionLocal sessionLocal) {
        return this.primaryIndex.getRowCount(sessionLocal);
    }
    
    @Override
    public long getRowCountApproximation(final SessionLocal sessionLocal) {
        return this.primaryIndex.getRowCountApproximation(sessionLocal);
    }
    
    @Override
    public long getDiskSpaceUsed() {
        return this.primaryIndex.getDiskSpaceUsed();
    }
    
    Transaction getTransactionBegin() {
        return this.transactionStore.begin();
    }
    
    @Override
    public boolean isRowLockable() {
        return true;
    }
    
    public void commit() {
        if (this.database != null) {
            this.syncLastModificationIdWithDatabase();
        }
    }
    
    private void syncLastModificationIdWithDatabase() {
        final long nextModificationDataId = this.database.getNextModificationDataId();
        long value;
        do {
            value = this.lastModificationId.get();
        } while (nextModificationDataId > value && !this.lastModificationId.compareAndSet(value, nextModificationDataId));
    }
    
    DbException convertException(final MVStoreException ex) {
        final int errorCode = ex.getErrorCode();
        if (errorCode == 101) {
            throw DbException.get(90131, ex, this.getName());
        }
        if (errorCode == 105) {
            throw DbException.get(40001, ex, this.getName());
        }
        return this.store.convertMVStoreException(ex);
    }
    
    @Override
    public int getMainIndexColumn() {
        return this.primaryIndex.getMainIndexColumn();
    }
    
    private static void addRowsToIndex(final SessionLocal sessionLocal, final ArrayList<Row> list, final Index index) {
        sortRows(list, index);
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            index.add(sessionLocal, (Row)iterator.next());
        }
        list.clear();
    }
    
    private static String getDeadlockDetails(final ArrayList<SessionLocal> list, final int n) {
        final StringBuilder sb = new StringBuilder();
        for (final SessionLocal obj : list) {
            sb.append("\nSession ").append(obj).append(" on thread ").append(obj.getWaitForLockThread().getName()).append(" is waiting to lock ").append(obj.getWaitForLock().toString()).append(" (").append(lockTypeToString(n)).append(") while locking ");
            int n2 = 0;
            for (final Table table : obj.getLocks()) {
                if (n2 != 0) {
                    sb.append(", ");
                }
                n2 = 1;
                sb.append(table.toString());
                if (table instanceof MVTable) {
                    if (((MVTable)table).lockExclusiveSession == obj) {
                        sb.append(" (exclusive)");
                    }
                    else {
                        sb.append(" (shared)");
                    }
                }
            }
            sb.append('.');
        }
        return sb.toString();
    }
    
    private static String lockTypeToString(final int n) {
        return (n == 0) ? "shared read" : ((n == 1) ? "shared write" : "exclusive");
    }
    
    private static void sortRows(final ArrayList<? extends SearchRow> list, final Index index) {
        list.sort(index::compareRows);
    }
    
    @Override
    public boolean canDrop() {
        return true;
    }
    
    @Override
    public boolean canGetRowCount(final SessionLocal sessionLocal) {
        return true;
    }
    
    @Override
    public boolean canTruncate() {
        if (this.getCheckForeignKeyConstraints() && this.database.getReferentialIntegrity()) {
            final ArrayList<Constraint> constraints = this.getConstraints();
            if (constraints != null) {
                for (final Constraint constraint : constraints) {
                    if (constraint.getConstraintType() != Constraint.Type.REFERENTIAL) {
                        continue;
                    }
                    if (((ConstraintReferential)constraint).getRefTable() == this) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public ArrayList<SessionLocal> checkDeadlock(final SessionLocal sessionLocal, SessionLocal sessionLocal2, Set<SessionLocal> set) {
        synchronized (this.getClass()) {
            if (sessionLocal2 == null) {
                sessionLocal2 = sessionLocal;
                set = new HashSet<SessionLocal>();
            }
            else {
                if (sessionLocal2 == sessionLocal) {
                    return new ArrayList<SessionLocal>(0);
                }
                if (set.contains(sessionLocal)) {
                    return null;
                }
            }
            set.add(sessionLocal);
            ArrayList<SessionLocal> list = null;
            for (final SessionLocal sessionLocal3 : this.lockSharedSessions.keySet()) {
                if (sessionLocal3 == sessionLocal) {
                    continue;
                }
                final Table waitForLock = sessionLocal3.getWaitForLock();
                if (waitForLock == null) {
                    continue;
                }
                list = waitForLock.checkDeadlock(sessionLocal3, sessionLocal2, set);
                if (list != null) {
                    list.add(sessionLocal);
                    break;
                }
            }
            final SessionLocal lockExclusiveSession = this.lockExclusiveSession;
            if (list == null && lockExclusiveSession != null) {
                final Table waitForLock2 = lockExclusiveSession.getWaitForLock();
                if (waitForLock2 != null) {
                    list = waitForLock2.checkDeadlock(lockExclusiveSession, sessionLocal2, set);
                    if (list != null) {
                        list.add(sessionLocal);
                    }
                }
            }
            return list;
        }
    }
    
    @Override
    public void checkSupportAlter() {
    }
    
    public boolean getContainsLargeObject() {
        return this.containsLargeObject;
    }
    
    @Override
    public Column getRowIdColumn() {
        if (this.rowIdColumn == null) {
            (this.rowIdColumn = new Column("_ROWID_", TypeInfo.TYPE_BIGINT, this, -1)).setRowId(true);
            this.rowIdColumn.setNullable(false);
        }
        return this.rowIdColumn;
    }
    
    @Override
    public TableType getTableType() {
        return TableType.TABLE;
    }
    
    @Override
    public boolean isDeterministic() {
        return true;
    }
    
    @Override
    public boolean isLockedExclusively() {
        return this.lockExclusiveSession != null;
    }
    
    @Override
    public boolean isLockedExclusivelyBy(final SessionLocal sessionLocal) {
        return this.lockExclusiveSession == sessionLocal;
    }
    
    @Override
    protected void invalidate() {
        super.invalidate();
        this.lockExclusiveSession = null;
    }
    
    @Override
    public String toString() {
        return this.getTraceSQL();
    }
    
    private static IndexColumn[] prepareColumns(final Database database, IndexColumn[] array, final IndexType indexType) {
        if (indexType.isPrimaryKey()) {
            final IndexColumn[] array2 = array;
            for (int length = array2.length, i = 0; i < length; ++i) {
                final Column column = array2[i].column;
                if (column.isNullable()) {
                    throw DbException.get(90023, column.getName());
                }
            }
            final IndexColumn[] array3 = array;
            for (int length2 = array3.length, j = 0; j < length2; ++j) {
                array3[j].column.setPrimaryKey(true);
            }
        }
        else if (!indexType.isSpatial()) {
            int k;
            int length3;
            for (k = 0, length3 = array.length; k < length3 && (array[k].sortType & 0x6) != 0x0; ++k) {}
            if (k != length3) {
                array = array.clone();
                final DefaultNullOrdering defaultNullOrdering = database.getDefaultNullOrdering();
                while (k < length3) {
                    final IndexColumn indexColumn = array[k];
                    final int sortType = indexColumn.sortType;
                    final int addExplicitNullOrdering = defaultNullOrdering.addExplicitNullOrdering(sortType);
                    if (addExplicitNullOrdering != sortType) {
                        final IndexColumn indexColumn2 = new IndexColumn(indexColumn.columnName, addExplicitNullOrdering);
                        indexColumn2.column = indexColumn.column;
                        array[k] = indexColumn2;
                    }
                    ++k;
                }
            }
        }
        return array;
    }
    
    static {
        if (SysProperties.THREAD_DEADLOCK_DETECTOR) {
            WAITING_FOR_LOCK = new DebuggingThreadLocal<String>();
            EXCLUSIVE_LOCKS = new DebuggingThreadLocal<ArrayList<String>>();
            SHARED_LOCKS = new DebuggingThreadLocal<ArrayList<String>>();
        }
        else {
            WAITING_FOR_LOCK = null;
            EXCLUSIVE_LOCKS = null;
            SHARED_LOCKS = null;
        }
    }
    
    private enum TraceLockEvent
    {
        TRACE_LOCK_OK("ok"), 
        TRACE_LOCK_WAITING_FOR("waiting for"), 
        TRACE_LOCK_REQUESTING_FOR("requesting for"), 
        TRACE_LOCK_TIMEOUT_AFTER("timeout after "), 
        TRACE_LOCK_UNLOCK("unlock"), 
        TRACE_LOCK_ADDED_FOR("added for"), 
        TRACE_LOCK_ADD_UPGRADED_FOR("add (upgraded) for ");
        
        private final String eventText;
        
        private TraceLockEvent(final String eventText) {
            this.eventText = eventText;
        }
        
        public String getEventText() {
            return this.eventText;
        }
    }
}
