// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStoreException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import ru.elementcraft.commons.__libraries__.h2.mvstore.Cursor;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.h2.mvstore.RootReference;
import ru.elementcraft.commons.__libraries__.h2.engine.IsolationLevel;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import java.util.AbstractMap;

public final class TransactionMap<K, V> extends AbstractMap<K, V>
{
    public final MVMap<K, VersionedValue<V>> map;
    private final Transaction transaction;
    private Snapshot<K, VersionedValue<V>> snapshot;
    private Snapshot<K, VersionedValue<V>> statementSnapshot;
    private boolean hasChanges;
    private final TxDecisionMaker<K, V> txDecisionMaker;
    private final TxDecisionMaker<K, V> ifAbsentDecisionMaker;
    private final TxDecisionMaker<K, V> lockDecisionMaker;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    TransactionMap(final Transaction transaction, final MVMap<K, VersionedValue<V>> map) {
        this.transaction = transaction;
        this.map = map;
        this.txDecisionMaker = new TxDecisionMaker<K, V>(map.getId(), transaction);
        this.ifAbsentDecisionMaker = new TxDecisionMaker.PutIfAbsentDecisionMaker<K, V>(map.getId(), transaction, this::getFromSnapshot);
        this.lockDecisionMaker = (transaction.allowNonRepeatableRead() ? new TxDecisionMaker.LockDecisionMaker<K, V>(map.getId(), transaction) : new TxDecisionMaker.RepeatableReadLockDecisionMaker<K, V>(map.getId(), transaction, (DataType<VersionedValue<V>>)map.getValueType(), this::getFromSnapshot));
    }
    
    public TransactionMap<K, V> getInstance(final Transaction transaction) {
        return transaction.openMapX(this.map);
    }
    
    @Override
    public int size() {
        final long sizeAsLong = this.sizeAsLong();
        return (sizeAsLong > 2147483647L) ? Integer.MAX_VALUE : ((int)sizeAsLong);
    }
    
    public long sizeAsLongMax() {
        return this.map.sizeAsLong();
    }
    
    public long sizeAsLong() {
        final IsolationLevel isolationLevel = this.transaction.getIsolationLevel();
        if (!isolationLevel.allowNonRepeatableRead() && this.hasChanges) {
            return this.sizeAsLongRepeatableReadWithChanges();
        }
        Snapshot<K, VersionedValue<V>> snapshot;
        RootReference<Long, Record<?, ?>>[] undoLogRootReferences;
        do {
            snapshot = this.getSnapshot();
            undoLogRootReferences = this.getTransaction().getUndoLogRootReferences();
        } while (!snapshot.equals(this.getSnapshot()));
        final RootReference<K, V> root = (RootReference<K, V>)snapshot.root;
        final long totalCount = root.getTotalCount();
        final long n = (undoLogRootReferences == null) ? totalCount : TransactionStore.calculateUndoLogsTotalSize(undoLogRootReferences);
        if (n == 0L) {
            return totalCount;
        }
        return this.adjustSize(undoLogRootReferences, (RootReference<K, VersionedValue<V>>)root, (isolationLevel == IsolationLevel.READ_UNCOMMITTED) ? null : snapshot.committingTransactions, totalCount, n);
    }
    
    private long adjustSize(final RootReference<Long, Record<?, ?>>[] array, final RootReference<K, VersionedValue<V>> rootReference, final BitSet set, long n, final long n2) {
        if (2L * n2 > n) {
            final Cursor<K, VersionedValue<V>> cursor = this.map.cursor(rootReference, null, null, false);
            while (cursor.hasNext()) {
                cursor.next();
                final VersionedValue versionedValue = cursor.getValue();
                assert versionedValue != null;
                final long operationId = versionedValue.getOperationId();
                if (operationId == 0L || !this.isIrrelevant(operationId, versionedValue, set)) {
                    continue;
                }
                --n;
            }
        }
        else {
            assert array != null;
            for (final RootReference<Long, Record<?, ?>> rootReference2 : array) {
                if (rootReference2 != null) {
                    final Cursor<Long, Record<?, ?>> cursor2 = rootReference2.root.map.cursor(rootReference2, null, null, false);
                    while (cursor2.hasNext()) {
                        cursor2.next();
                        final Record record = cursor2.getValue();
                        if (record.mapId == this.map.getId()) {
                            final VersionedValue<V> versionedValue2 = this.map.get(rootReference.root, (K)record.key);
                            if (versionedValue2 == null) {
                                continue;
                            }
                            final long longValue = cursor2.getKey();
                            assert longValue != 0L;
                            if (versionedValue2.getOperationId() != longValue || !this.isIrrelevant(longValue, versionedValue2, set)) {
                                continue;
                            }
                            --n;
                        }
                    }
                }
            }
        }
        return n;
    }
    
    private boolean isIrrelevant(final long n, final VersionedValue<?> versionedValue, final BitSet set) {
        Object currentValue;
        if (set == null) {
            currentValue = versionedValue.getCurrentValue();
        }
        else {
            final int transactionId = TransactionStore.getTransactionId(n);
            currentValue = ((transactionId == this.transaction.transactionId || set.get(transactionId)) ? versionedValue.getCurrentValue() : versionedValue.getCommittedValue());
        }
        return currentValue == null;
    }
    
    private long sizeAsLongRepeatableReadWithChanges() {
        long n = 0L;
        while (new RepeatableIterator(this, null, null, false, false).fetchNext() != null) {
            ++n;
        }
        return n;
    }
    
    @Override
    public V remove(final Object o) {
        return this.set(o, (V)null);
    }
    
    @Override
    public V put(final K k, final V v) {
        DataUtils.checkArgument(v != null, "The value may not be null", new Object[0]);
        return this.set(k, v);
    }
    
    @Override
    public V putIfAbsent(final K k, final V v) {
        DataUtils.checkArgument(v != null, "The value may not be null", new Object[0]);
        this.ifAbsentDecisionMaker.initialize(k, v);
        Object o = this.set((Object)k, (TxDecisionMaker<K, Object>)this.ifAbsentDecisionMaker);
        if (this.ifAbsentDecisionMaker.getDecision() == MVMap.Decision.ABORT) {
            o = this.ifAbsentDecisionMaker.getLastValue();
        }
        return (V)o;
    }
    
    public void append(final K k, final V v) {
        this.map.append(k, VersionedValueUncommitted.getInstance(this.transaction.log(new Record<Object, Object>(this.map.getId(), k, null)), v, (V)null));
        this.hasChanges = true;
    }
    
    public V lock(final K k) {
        this.lockDecisionMaker.initialize(k, null);
        return this.set(k, this.lockDecisionMaker);
    }
    
    public V putCommitted(final K k, final V v) {
        DataUtils.checkArgument(v != null, "The value may not be null", new Object[0]);
        final VersionedValue<V> versionedValue = this.map.put(k, VersionedValueCommitted.getInstance(v));
        return (versionedValue == null) ? null : versionedValue.getCurrentValue();
    }
    
    private V set(final K k, final V v) {
        this.txDecisionMaker.initialize(k, v);
        return this.set(k, this.txDecisionMaker);
    }
    
    private V set(final Object o, final TxDecisionMaker<K, V> txDecisionMaker) {
        String name = null;
        while (TransactionMap.$assertionsDisabled || this.transaction.getBlockerId() == 0) {
            final VersionedValue<V> versionedValue = this.map.operate((K)o, null, (MVMap.DecisionMaker<? super VersionedValue<V>>)txDecisionMaker);
            final MVMap.Decision decision = txDecisionMaker.getDecision();
            assert decision != null;
            assert decision != MVMap.Decision.REPEAT;
            final Transaction blockingTransaction = txDecisionMaker.getBlockingTransaction();
            if (decision != MVMap.Decision.ABORT || blockingTransaction == null) {
                this.hasChanges |= (decision != MVMap.Decision.ABORT);
                return (versionedValue == null) ? null : versionedValue.getCurrentValue();
            }
            txDecisionMaker.reset();
            if (name == null) {
                name = this.map.getName();
            }
            if (!this.transaction.waitFor(blockingTransaction, name, o)) {
                throw DataUtils.newMVStoreException(101, "Map entry <{0}> with key <{1}> and value {2} is locked by tx {3} and can not be updated by tx {4} within allocated time interval {5} ms.", name, o, versionedValue, blockingTransaction.transactionId, this.transaction.transactionId, this.transaction.timeoutMillis);
            }
        }
        throw new AssertionError();
    }
    
    public boolean tryRemove(final K k) {
        return this.trySet(k, null);
    }
    
    public boolean tryPut(final K k, final V v) {
        DataUtils.checkArgument(v != null, "The value may not be null", new Object[0]);
        return this.trySet(k, v);
    }
    
    public boolean trySet(final K k, final V v) {
        try {
            this.set(k, v);
            return true;
        }
        catch (final MVStoreException ex) {
            return false;
        }
    }
    
    @Override
    public V get(final Object o) {
        return this.getImmediate(o);
    }
    
    public V getFromSnapshot(final K k) {
        switch (this.transaction.isolationLevel) {
            case READ_UNCOMMITTED: {
                final VersionedValue<V> versionedValue = this.map.get(this.getStatementSnapshot().root.root, k);
                if (versionedValue != null) {
                    return versionedValue.getCurrentValue();
                }
                return null;
            }
            case REPEATABLE_READ:
            case SNAPSHOT:
            case SERIALIZABLE: {
                if (!this.transaction.hasChanges()) {
                    break;
                }
                final VersionedValue<V> versionedValue2 = this.map.get(this.getStatementSnapshot().root.root, k);
                if (versionedValue2 == null) {
                    break;
                }
                final long operationId = versionedValue2.getOperationId();
                if (operationId != 0L && this.transaction.transactionId == TransactionStore.getTransactionId(operationId)) {
                    return versionedValue2.getCurrentValue();
                }
                break;
            }
        }
        final Snapshot<K, VersionedValue<V>> snapshot = this.getSnapshot();
        return this.getFromSnapshot((RootReference<K, VersionedValue<V>>)snapshot.root, snapshot.committingTransactions, (K)k);
    }
    
    private V getFromSnapshot(final RootReference<K, VersionedValue<V>> rootReference, final BitSet set, final K k) {
        final VersionedValue<V> versionedValue = this.map.get(rootReference.root, k);
        if (versionedValue == null) {
            return null;
        }
        final long operationId = versionedValue.getOperationId();
        if (operationId != 0L) {
            final int transactionId = TransactionStore.getTransactionId(operationId);
            if (transactionId != this.transaction.transactionId && !set.get(transactionId)) {
                return versionedValue.getCommittedValue();
            }
        }
        return versionedValue.getCurrentValue();
    }
    
    public V getImmediate(final K k) {
        return this.useSnapshot((rootReference2, set2) -> this.getFromSnapshot(rootReference2, set2, o));
    }
    
    Snapshot<K, VersionedValue<V>> getSnapshot() {
        return (this.snapshot == null) ? this.createSnapshot() : this.snapshot;
    }
    
    Snapshot<K, VersionedValue<V>> getStatementSnapshot() {
        return (this.statementSnapshot == null) ? this.createSnapshot() : this.statementSnapshot;
    }
    
    void setStatementSnapshot(final Snapshot<K, VersionedValue<V>> statementSnapshot) {
        this.statementSnapshot = statementSnapshot;
    }
    
    void promoteSnapshot() {
        if (this.snapshot == null) {
            this.snapshot = this.statementSnapshot;
        }
    }
    
    Snapshot<K, VersionedValue<V>> createSnapshot() {
        return this.useSnapshot(Snapshot::new);
    }
    
     <R> R useSnapshot(final BiFunction<RootReference<K, VersionedValue<V>>, BitSet, R> biFunction) {
        final AtomicReference<BitSet> committingTransactions = this.transaction.store.committingTransactions;
        BitSet set = committingTransactions.get();
        BitSet set2;
        RootReference<K, VersionedValue<V>> root;
        do {
            set2 = set;
            root = this.map.getRoot();
            set = committingTransactions.get();
        } while (set != set2);
        return biFunction.apply(root, set);
    }
    
    @Override
    public boolean containsKey(final Object o) {
        return this.getImmediate(o) != null;
    }
    
    public boolean isDeletedByCurrentTransaction(final K k) {
        final VersionedValue versionedValue = this.map.get(k);
        if (versionedValue != null) {
            final long operationId = versionedValue.getOperationId();
            return operationId != 0L && TransactionStore.getTransactionId(operationId) == this.transaction.transactionId && versionedValue.getCurrentValue() == null;
        }
        return false;
    }
    
    public boolean isSameTransaction(final K k) {
        final VersionedValue versionedValue = this.map.get(k);
        return versionedValue != null && TransactionStore.getTransactionId(versionedValue.getOperationId()) == this.transaction.transactionId;
    }
    
    public boolean isClosed() {
        return this.map.isClosed();
    }
    
    @Override
    public void clear() {
        this.map.clear();
        this.hasChanges = true;
    }
    
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        return new AbstractSet<Map.Entry<K, V>>() {
            @Override
            public Iterator<Map.Entry<K, V>> iterator() {
                return TransactionMap.this.entryIterator(null, null);
            }
            
            @Override
            public int size() {
                return TransactionMap.this.size();
            }
            
            @Override
            public boolean contains(final Object o) {
                return TransactionMap.this.containsKey(o);
            }
        };
    }
    
    public Map.Entry<K, V> firstEntry() {
        return this.chooseIterator((K)null, (K)null, false, true).fetchNext();
    }
    
    public K firstKey() {
        return this.chooseIterator((K)null, (K)null, false, false).fetchNext();
    }
    
    public Map.Entry<K, V> lastEntry() {
        return this.chooseIterator((K)null, (K)null, true, true).fetchNext();
    }
    
    public K lastKey() {
        return this.chooseIterator((K)null, (K)null, true, false).fetchNext();
    }
    
    public Map.Entry<K, V> higherEntry(final K k) {
        return this.higherLowerEntry(k, false);
    }
    
    public K higherKey(final K k) {
        return this.higherLowerKey(k, false);
    }
    
    public Map.Entry<K, V> ceilingEntry(final K k) {
        return this.chooseIterator(k, (K)null, false, true).fetchNext();
    }
    
    public K ceilingKey(final K k) {
        return this.chooseIterator(k, (K)null, false, false).fetchNext();
    }
    
    public Map.Entry<K, V> floorEntry(final K k) {
        return this.chooseIterator(k, (K)null, true, true).fetchNext();
    }
    
    public K floorKey(final K k) {
        return this.chooseIterator(k, (K)null, true, false).fetchNext();
    }
    
    public Map.Entry<K, V> lowerEntry(final K k) {
        return this.higherLowerEntry(k, true);
    }
    
    public K lowerKey(final K k) {
        return this.higherLowerKey(k, true);
    }
    
    private Map.Entry<K, V> higherLowerEntry(final K k, final boolean b) {
        final TMIterator<K, V, Object> chooseIterator = this.chooseIterator(k, (K)null, b, true);
        Map.Entry entry = chooseIterator.fetchNext();
        if (entry != null && this.map.getKeyType().compare(k, (K)entry.getKey()) == 0) {
            entry = chooseIterator.fetchNext();
        }
        return entry;
    }
    
    private K higherLowerKey(final K k, final boolean b) {
        final TMIterator<K, V, Object> chooseIterator = this.chooseIterator(k, (K)null, b, false);
        K i = chooseIterator.fetchNext();
        if (i != null && this.map.getKeyType().compare(k, i) == 0) {
            i = chooseIterator.fetchNext();
        }
        return i;
    }
    
    public Iterator<K> keyIterator(final K k) {
        return (Iterator<K>)this.chooseIterator(k, (K)null, false, false);
    }
    
    public TMIterator<K, V, K> keyIterator(final K k, final boolean b) {
        return this.chooseIterator(k, (K)null, b, false);
    }
    
    public TMIterator<K, V, K> keyIterator(final K k, final K i) {
        return this.chooseIterator(k, i, false, false);
    }
    
    public TMIterator<K, V, K> keyIteratorUncommitted(final K k, final K i) {
        return new ValidationIterator<K, V, K>(this, k, i);
    }
    
    public TMIterator<K, V, Map.Entry<K, V>> entryIterator(final K k, final K i) {
        return this.chooseIterator(k, i, false, true);
    }
    
    private <X> TMIterator<K, V, X> chooseIterator(final K k, final K i, final boolean b, final boolean b2) {
        switch (this.transaction.isolationLevel) {
            case READ_UNCOMMITTED: {
                return new UncommittedIterator<K, V, X>(this, k, i, b, b2);
            }
            case REPEATABLE_READ:
            case SNAPSHOT:
            case SERIALIZABLE: {
                if (this.hasChanges) {
                    return new RepeatableIterator<K, V, X>(this, k, i, b, b2);
                }
                break;
            }
        }
        return new CommittedIterator<K, V, X>(this, k, i, b, b2);
    }
    
    public Transaction getTransaction() {
        return this.transaction;
    }
    
    public DataType<K> getKeyType() {
        return this.map.getKeyType();
    }
    
    private static class UncommittedIterator<K, V, X> extends TMIterator<K, V, X>
    {
        UncommittedIterator(final TransactionMap<K, V> transactionMap, final K k, final K i, final boolean b, final boolean b2) {
            super(transactionMap, k, i, transactionMap.createSnapshot(), b, b2);
        }
        
        UncommittedIterator(final TransactionMap<K, V> transactionMap, final K k, final K i, final Snapshot<K, VersionedValue<V>> snapshot, final boolean b, final boolean b2) {
            super(transactionMap, k, i, snapshot, b, b2);
        }
        
        @Override
        public final X fetchNext() {
            while (this.cursor.hasNext()) {
                final K next = this.cursor.next();
                final VersionedValue versionedValue = this.cursor.getValue();
                if (versionedValue != null) {
                    final Object currentValue = versionedValue.getCurrentValue();
                    if (currentValue != null || this.shouldIgnoreRemoval(versionedValue)) {
                        return (X)this.toElement(next, currentValue);
                    }
                    continue;
                }
            }
            return null;
        }
        
        boolean shouldIgnoreRemoval(final VersionedValue<?> versionedValue) {
            return false;
        }
    }
    
    private static final class ValidationIterator<K, V, X> extends UncommittedIterator<K, V, X>
    {
        ValidationIterator(final TransactionMap<K, V> transactionMap, final K k, final K i) {
            super(transactionMap, k, i, transactionMap.createSnapshot(), false, false);
        }
        
        @Override
        boolean shouldIgnoreRemoval(final VersionedValue<?> versionedValue) {
            assert versionedValue.getCurrentValue() == null;
            final long operationId = versionedValue.getOperationId();
            if (operationId != 0L) {
                final int transactionId = TransactionStore.getTransactionId(operationId);
                return this.transactionId != transactionId && !this.committingTransactions.get(transactionId);
            }
            return false;
        }
    }
    
    private static final class CommittedIterator<K, V, X> extends TMIterator<K, V, X>
    {
        CommittedIterator(final TransactionMap<K, V> transactionMap, final K k, final K i, final boolean b, final boolean b2) {
            super(transactionMap, k, i, transactionMap.getSnapshot(), b, b2);
        }
        
        @Override
        public X fetchNext() {
            while (this.cursor.hasNext()) {
                final K next = this.cursor.next();
                final VersionedValue versionedValue = this.cursor.getValue();
                if (versionedValue != null) {
                    final long operationId = versionedValue.getOperationId();
                    if (operationId != 0L) {
                        final int transactionId = TransactionStore.getTransactionId(operationId);
                        if (transactionId != this.transactionId && !this.committingTransactions.get(transactionId)) {
                            final Object committedValue = versionedValue.getCommittedValue();
                            if (committedValue == null) {
                                continue;
                            }
                            return (X)this.toElement(next, committedValue);
                        }
                    }
                    final Object currentValue = versionedValue.getCurrentValue();
                    if (currentValue != null) {
                        return (X)this.toElement(next, currentValue);
                    }
                    continue;
                }
            }
            return null;
        }
    }
    
    private static final class RepeatableIterator<K, V, X> extends TMIterator<K, V, X>
    {
        private final DataType<K> keyType;
        private K snapshotKey;
        private Object snapshotValue;
        private final Cursor<K, VersionedValue<V>> uncommittedCursor;
        private K uncommittedKey;
        private V uncommittedValue;
        
        RepeatableIterator(final TransactionMap<K, V> transactionMap, final K k, final K i, final boolean b, final boolean b2) {
            super(transactionMap, k, i, transactionMap.getSnapshot(), b, b2);
            this.keyType = transactionMap.map.getKeyType();
            this.uncommittedCursor = transactionMap.map.cursor(transactionMap.getStatementSnapshot().root, k, i, b);
        }
        
        @Override
        public X fetchNext() {
            X x = null;
            do {
                if (this.snapshotKey == null) {
                    this.fetchSnapshot();
                }
                if (this.uncommittedKey == null) {
                    this.fetchUncommitted();
                }
                if (this.snapshotKey == null && this.uncommittedKey == null) {
                    break;
                }
                final int n = (this.snapshotKey == null) ? 1 : ((this.uncommittedKey == null) ? -1 : this.keyType.compare(this.snapshotKey, this.uncommittedKey));
                if (n < 0) {
                    x = this.toElement(this.snapshotKey, this.snapshotValue);
                    this.snapshotKey = null;
                    break;
                }
                if (this.uncommittedValue != null) {
                    x = this.toElement(this.uncommittedKey, this.uncommittedValue);
                }
                if (n == 0) {
                    this.snapshotKey = null;
                }
                this.uncommittedKey = null;
            } while (x == null);
            return x;
        }
        
        private void fetchSnapshot() {
            while (this.cursor.hasNext()) {
                final K next = this.cursor.next();
                final VersionedValue versionedValue = this.cursor.getValue();
                if (versionedValue != null) {
                    Object snapshotValue = versionedValue.getCommittedValue();
                    final long operationId = versionedValue.getOperationId();
                    if (operationId != 0L) {
                        final int transactionId = TransactionStore.getTransactionId(operationId);
                        if (transactionId == this.transactionId || this.committingTransactions.get(transactionId)) {
                            snapshotValue = versionedValue.getCurrentValue();
                        }
                    }
                    if (snapshotValue != null) {
                        this.snapshotKey = next;
                        this.snapshotValue = snapshotValue;
                        return;
                    }
                    continue;
                }
            }
        }
        
        private void fetchUncommitted() {
            while (this.uncommittedCursor.hasNext()) {
                final K next = this.uncommittedCursor.next();
                final VersionedValue versionedValue = this.uncommittedCursor.getValue();
                if (versionedValue != null) {
                    final long operationId = versionedValue.getOperationId();
                    if (operationId != 0L && this.transactionId == TransactionStore.getTransactionId(operationId)) {
                        this.uncommittedKey = next;
                        this.uncommittedValue = (V)versionedValue.getCurrentValue();
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    public abstract static class TMIterator<K, V, X> implements Iterator<X>
    {
        final int transactionId;
        final BitSet committingTransactions;
        protected final Cursor<K, VersionedValue<V>> cursor;
        private final boolean forEntries;
        X current;
        
        TMIterator(final TransactionMap<K, V> transactionMap, final K k, final K i, final Snapshot<K, VersionedValue<V>> snapshot, final boolean b, final boolean forEntries) {
            this.transactionId = transactionMap.getTransaction().transactionId;
            this.forEntries = forEntries;
            this.cursor = (Cursor<K, VersionedValue<V>>)transactionMap.map.cursor((RootReference<K, VersionedValue<V>>)snapshot.root, (K)k, (K)i, b);
            this.committingTransactions = snapshot.committingTransactions;
        }
        
        final X toElement(final K key, final Object value) {
            return (X)(this.forEntries ? new SimpleImmutableEntry((K)key, (V)value) : key);
        }
        
        public abstract X fetchNext();
        
        @Override
        public final boolean hasNext() {
            return this.current != null || (this.current = this.fetchNext()) != null;
        }
        
        @Override
        public final X next() {
            X x = this.current;
            if (x == null) {
                if ((x = this.fetchNext()) == null) {
                    throw new NoSuchElementException();
                }
            }
            else {
                this.current = null;
            }
            return x;
        }
    }
}
