// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import java.util.Iterator;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.engine.IsolationLevel;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.mvstore.RootReference;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import java.util.concurrent.atomic.AtomicLong;

public final class Transaction
{
    public static final int STATUS_CLOSED = 0;
    public static final int STATUS_OPEN = 1;
    public static final int STATUS_PREPARED = 2;
    public static final int STATUS_COMMITTED = 3;
    private static final int STATUS_ROLLING_BACK = 4;
    private static final int STATUS_ROLLED_BACK = 5;
    private static final String[] STATUS_NAMES;
    static final int LOG_ID_BITS = 40;
    private static final int LOG_ID_BITS1 = 41;
    private static final long LOG_ID_LIMIT = 1099511627776L;
    private static final long LOG_ID_MASK = 2199023255551L;
    private static final int STATUS_BITS = 4;
    private static final int STATUS_MASK = 15;
    final TransactionStore store;
    final TransactionStore.RollbackListener listener;
    final int transactionId;
    final long sequenceNum;
    private final AtomicLong statusAndLogId;
    private MVStore.TxCounter txCounter;
    private String name;
    boolean wasStored;
    int timeoutMillis;
    private final int ownerId;
    private volatile Transaction blockingTransaction;
    private String blockingMapName;
    private Object blockingKey;
    private volatile boolean notificationRequested;
    private RootReference<Long, Record<?, ?>>[] undoLogRootReferences;
    private final Map<Integer, TransactionMap<?, ?>> transactionMaps;
    final IsolationLevel isolationLevel;
    
    Transaction(final TransactionStore store, final int transactionId, final long sequenceNum, final int n, final String name, final long n2, final int timeoutMillis, final int ownerId, final IsolationLevel isolationLevel, final TransactionStore.RollbackListener listener) {
        this.transactionMaps = new HashMap<Integer, TransactionMap<?, ?>>();
        this.store = store;
        this.transactionId = transactionId;
        this.sequenceNum = sequenceNum;
        this.statusAndLogId = new AtomicLong(composeState(n, n2, false));
        this.name = name;
        this.setTimeoutMillis(timeoutMillis);
        this.ownerId = ownerId;
        this.isolationLevel = isolationLevel;
        this.listener = listener;
    }
    
    public int getId() {
        return this.transactionId;
    }
    
    public long getSequenceNum() {
        return this.sequenceNum;
    }
    
    public int getStatus() {
        return getStatus(this.statusAndLogId.get());
    }
    
    RootReference<Long, Record<?, ?>>[] getUndoLogRootReferences() {
        return this.undoLogRootReferences;
    }
    
    private long setStatus(final int n) {
        while (true) {
            final long value = this.statusAndLogId.get();
            final long logId = getLogId(value);
            final int status = getStatus(value);
            int n2 = 0;
            switch (n) {
                case 4: {
                    n2 = ((status == 1) ? 1 : 0);
                    break;
                }
                case 2: {
                    n2 = ((status == 1) ? 1 : 0);
                    break;
                }
                case 3: {
                    n2 = ((status == 1 || status == 2 || status == 3) ? 1 : 0);
                    break;
                }
                case 5: {
                    n2 = ((status == 1 || status == 2 || status == 4) ? 1 : 0);
                    break;
                }
                case 0: {
                    n2 = ((status == 3 || status == 5) ? 1 : 0);
                    break;
                }
                default: {
                    n2 = 0;
                    break;
                }
            }
            if (n2 == 0) {
                throw DataUtils.newMVStoreException(103, "Transaction was illegally transitioned from {0} to {1}", getStatusName(status), getStatusName(n));
            }
            if (this.statusAndLogId.compareAndSet(value, composeState(n, logId, hasRollback(value)))) {
                return value;
            }
        }
    }
    
    public boolean hasChanges() {
        return hasChanges(this.statusAndLogId.get());
    }
    
    public void setName(final String name) {
        this.checkNotClosed();
        this.name = name;
        this.store.storeTransaction(this);
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getBlockerId() {
        final Transaction blockingTransaction = this.blockingTransaction;
        return (blockingTransaction == null) ? 0 : blockingTransaction.ownerId;
    }
    
    public long setSavepoint() {
        return this.getLogId();
    }
    
    public boolean hasStatementDependencies() {
        return !this.transactionMaps.isEmpty();
    }
    
    public IsolationLevel getIsolationLevel() {
        return this.isolationLevel;
    }
    
    boolean isReadCommitted() {
        return this.isolationLevel == IsolationLevel.READ_COMMITTED;
    }
    
    public boolean allowNonRepeatableRead() {
        return this.isolationLevel.allowNonRepeatableRead();
    }
    
    public void markStatementStart(final HashSet<MVMap<Object, VersionedValue<Object>>> set) {
        this.markStatementEnd();
        if (this.txCounter == null && this.store.store.isVersioningRequired()) {
            this.txCounter = this.store.store.registerVersionUsage();
        }
        if (set != null && !set.isEmpty()) {
            BitSet set2;
            do {
                set2 = this.store.committingTransactions.get();
                for (final MVMap mvMap : set) {
                    this.openMapX((MVMap<Object, VersionedValue<Object>>)mvMap).setStatementSnapshot(new Snapshot<Object, VersionedValue<Object>>(mvMap.flushAndGetRoot(), set2));
                }
                if (this.isReadCommitted()) {
                    this.undoLogRootReferences = this.store.collectUndoLogRootReferences();
                }
            } while (set2 != this.store.committingTransactions.get());
            final Iterator iterator2 = set.iterator();
            while (iterator2.hasNext()) {
                this.openMapX((MVMap<Object, VersionedValue<Object>>)iterator2.next()).promoteSnapshot();
            }
        }
    }
    
    public void markStatementEnd() {
        if (this.allowNonRepeatableRead()) {
            this.releaseSnapshot();
        }
        final Iterator<TransactionMap<?, ?>> iterator = this.transactionMaps.values().iterator();
        while (iterator.hasNext()) {
            iterator.next().setStatementSnapshot(null);
        }
    }
    
    private void markTransactionEnd() {
        if (!this.allowNonRepeatableRead()) {
            this.releaseSnapshot();
        }
    }
    
    private void releaseSnapshot() {
        this.transactionMaps.clear();
        this.undoLogRootReferences = null;
        final MVStore.TxCounter txCounter = this.txCounter;
        if (txCounter != null) {
            this.txCounter = null;
            this.store.store.deregisterVersionUsage(txCounter);
        }
    }
    
    long log(final Record<?, ?> record) {
        final long andIncrement = this.statusAndLogId.getAndIncrement();
        final long logId = getLogId(andIncrement);
        if (logId >= 1099511627776L) {
            throw DataUtils.newMVStoreException(104, "Transaction {0} has too many changes", this.transactionId);
        }
        this.checkOpen(getStatus(andIncrement));
        return this.store.addUndoLogRecord(this.transactionId, logId, record);
    }
    
    void logUndo() {
        final long decrementAndGet = this.statusAndLogId.decrementAndGet();
        if (getLogId(decrementAndGet) >= 1099511627776L) {
            throw DataUtils.newMVStoreException(100, "Transaction {0} has internal error", this.transactionId);
        }
        this.checkOpen(getStatus(decrementAndGet));
        this.store.removeUndoLogRecord(this.transactionId);
    }
    
    public <K, V> TransactionMap<K, V> openMap(final String s) {
        return this.openMap(s, (DataType<K>)null, (DataType<V>)null);
    }
    
    public <K, V> TransactionMap<K, V> openMap(final String s, final DataType<K> dataType, final DataType<V> dataType2) {
        return this.openMapX(this.store.openVersionedMap(s, dataType, dataType2));
    }
    
    public <K, V> TransactionMap<K, V> openMapX(final MVMap<K, VersionedValue<V>> mvMap) {
        this.checkNotClosed();
        final int id = mvMap.getId();
        TransactionMap transactionMap = this.transactionMaps.get(id);
        if (transactionMap == null) {
            transactionMap = new TransactionMap(this, mvMap);
            this.transactionMaps.put(id, transactionMap);
        }
        return transactionMap;
    }
    
    public void prepare() {
        this.setStatus(2);
        this.store.storeTransaction(this);
    }
    
    public void commit() {
        assert this.store.openTransactions.get().get(this.transactionId);
        this.markTransactionEnd();
        Throwable t = null;
        boolean hasChanges = false;
        int status = 1;
        try {
            final long setStatus = this.setStatus(3);
            hasChanges = hasChanges(setStatus);
            status = getStatus(setStatus);
            if (hasChanges) {
                this.store.commit(this, status == 3);
            }
        }
        catch (final Throwable t2) {
            t = t2;
            throw t2;
        }
        finally {
            if (isActive(status)) {
                try {
                    this.store.endTransaction(this, hasChanges);
                }
                catch (final Throwable exception) {
                    if (t == null) {
                        throw exception;
                    }
                    t.addSuppressed(exception);
                }
            }
        }
    }
    
    public void rollbackToSavepoint(final long n) {
        final long setStatus = this.setStatus(4);
        final long logId = getLogId(setStatus);
        boolean compareAndSet = false;
        try {
            this.store.rollbackTo(this, logId, n);
        }
        finally {
            this.notifyAllWaitingTransactions();
            final long composeState = composeState(4, logId, hasRollback(setStatus));
            final long composeState2 = composeState(1, n, true);
            do {
                compareAndSet = this.statusAndLogId.compareAndSet(composeState, composeState2);
            } while (!compareAndSet && this.statusAndLogId.get() == composeState);
        }
        if (!compareAndSet) {
            throw DataUtils.newMVStoreException(103, "Transaction {0} concurrently modified while rollback to savepoint was in progress", this.transactionId);
        }
    }
    
    public void rollback() {
        this.markTransactionEnd();
        Throwable t = null;
        int n = 1;
        try {
            final long setStatus = this.setStatus(5);
            n = getStatus(setStatus);
            final long logId = getLogId(setStatus);
            if (logId > 0L) {
                this.store.rollbackTo(this, logId, 0L);
            }
        }
        catch (final Throwable t2) {
            n = this.getStatus();
            if (isActive(n)) {
                t = t2;
                throw t2;
            }
            try {
                if (isActive(n)) {
                    this.store.endTransaction(this, true);
                }
            }
            catch (final Throwable exception) {
                if (t == null) {
                    throw exception;
                }
                t.addSuppressed(exception);
            }
        }
        finally {
            try {
                if (isActive(n)) {
                    this.store.endTransaction(this, true);
                }
            }
            catch (final Throwable exception2) {
                if (t == null) {
                    throw exception2;
                }
                t.addSuppressed(exception2);
            }
        }
    }
    
    private static boolean isActive(final int n) {
        return n != 0 && n != 3 && n != 5;
    }
    
    public Iterator<TransactionStore.Change> getChanges(final long n) {
        return this.store.getChanges(this, this.getLogId(), n);
    }
    
    public void setTimeoutMillis(final int n) {
        this.timeoutMillis = ((n > 0) ? n : this.store.timeoutMillis);
    }
    
    private long getLogId() {
        return getLogId(this.statusAndLogId.get());
    }
    
    private void checkOpen(final int n) {
        if (n != 1) {
            throw DataUtils.newMVStoreException(103, "Transaction {0} has status {1}, not OPEN", this.transactionId, getStatusName(n));
        }
    }
    
    private void checkNotClosed() {
        if (this.getStatus() == 0) {
            throw DataUtils.newMVStoreException(4, "Transaction {0} is closed", this.transactionId);
        }
    }
    
    void closeIt() {
        this.transactionMaps.clear();
        final long setStatus = this.setStatus(0);
        this.store.store.deregisterVersionUsage(this.txCounter);
        if (hasChanges(setStatus) || hasRollback(setStatus)) {
            this.notifyAllWaitingTransactions();
        }
    }
    
    private void notifyAllWaitingTransactions() {
        if (this.notificationRequested) {
            synchronized (this) {
                this.notifyAll();
            }
        }
    }
    
    public boolean waitFor(final Transaction blockingTransaction, final String blockingMapName, final Object blockingKey) {
        this.blockingTransaction = blockingTransaction;
        this.blockingMapName = blockingMapName;
        this.blockingKey = blockingKey;
        if (this.isDeadlocked(blockingTransaction)) {
            this.tryThrowDeadLockException(false);
        }
        final boolean waitForThisToEnd = blockingTransaction.waitForThisToEnd(this.timeoutMillis, this);
        this.blockingMapName = null;
        this.blockingKey = null;
        this.blockingTransaction = null;
        return waitForThisToEnd;
    }
    
    private boolean isDeadlocked(final Transaction transaction) {
        Transaction transaction2 = transaction;
        int maxTransactionId = this.store.getMaxTransactionId();
        Transaction blockingTransaction;
        for (Transaction transaction3 = transaction; (blockingTransaction = transaction3.blockingTransaction) != null && transaction3.getStatus() == 1 && maxTransactionId > 0; transaction3 = blockingTransaction, --maxTransactionId) {
            if (blockingTransaction.sequenceNum > transaction2.sequenceNum) {
                transaction2 = blockingTransaction;
            }
            if (blockingTransaction == this) {
                if (transaction2 == this) {
                    return true;
                }
                final Transaction blockingTransaction2 = transaction2.blockingTransaction;
                if (blockingTransaction2 != null) {
                    transaction2.setStatus(4);
                    blockingTransaction2.notifyAllWaitingTransactions();
                    return false;
                }
            }
        }
        return false;
    }
    
    private void tryThrowDeadLockException(boolean b) {
        final BitSet set = new BitSet();
        final StringBuilder sb = new StringBuilder(String.format("Transaction %d has been chosen as a deadlock victim. Details:%n", this.transactionId));
        Transaction blockingTransaction;
        for (Transaction transaction = this; !set.get(transaction.transactionId) && (blockingTransaction = transaction.blockingTransaction) != null; transaction = blockingTransaction) {
            set.set(transaction.transactionId);
            sb.append(String.format("Transaction %d attempts to update map <%s> entry with key <%s> modified by transaction %s%n", transaction.transactionId, transaction.blockingMapName, transaction.blockingKey, transaction.blockingTransaction));
            if (blockingTransaction == this) {
                b = true;
            }
        }
        if (b) {
            throw DataUtils.newMVStoreException(105, "{0}", sb.toString());
        }
    }
    
    private synchronized boolean waitForThisToEnd(final int n, final Transaction transaction) {
        final long n2 = System.currentTimeMillis() + n;
        this.notificationRequested = true;
        long value;
        int status;
        while ((status = getStatus(value = this.statusAndLogId.get())) != 0 && status != 5 && !hasRollback(value)) {
            if (transaction.getStatus() != 1) {
                transaction.tryThrowDeadLockException(true);
            }
            final long timeoutMillis = n2 - System.currentTimeMillis();
            if (timeoutMillis <= 0L) {
                return false;
            }
            try {
                this.wait(timeoutMillis);
            }
            catch (final InterruptedException ex) {
                return false;
            }
        }
        return true;
    }
    
    public <K, V> void removeMap(final TransactionMap<K, V> transactionMap) {
        this.store.removeMap(transactionMap);
    }
    
    @Override
    public String toString() {
        return this.transactionId + "(" + this.sequenceNum + ") " + this.stateToString();
    }
    
    private String stateToString() {
        return stateToString(this.statusAndLogId.get());
    }
    
    private static String stateToString(final long n) {
        return getStatusName(getStatus(n)) + (hasRollback(n) ? "<" : "") + " " + getLogId(n);
    }
    
    private static int getStatus(final long n) {
        return (int)(n >>> 41) & 0xF;
    }
    
    private static long getLogId(final long n) {
        return n & 0x1FFFFFFFFFFL;
    }
    
    private static boolean hasRollback(final long n) {
        return (n & 0x200000000000L) != 0x0L;
    }
    
    private static boolean hasChanges(final long n) {
        return getLogId(n) != 0L;
    }
    
    private static long composeState(int detailMessage, final long detailMessage2, final boolean b) {
        assert detailMessage2 < 1099511627776L : detailMessage2;
        assert (detailMessage & 0xFFFFFFF0) == 0x0 : detailMessage;
        if (b) {
            detailMessage |= 0x10;
        }
        return (long)detailMessage << 41 | detailMessage2;
    }
    
    private static String getStatusName(final int i) {
        return (i >= 0 && i < Transaction.STATUS_NAMES.length) ? Transaction.STATUS_NAMES[i] : ("UNKNOWN_STATUS_" + i);
    }
    
    static {
        STATUS_NAMES = new String[] { "CLOSED", "OPEN", "PREPARED", "COMMITTED", "ROLLING_BACK", "ROLLED_BACK" };
    }
}
