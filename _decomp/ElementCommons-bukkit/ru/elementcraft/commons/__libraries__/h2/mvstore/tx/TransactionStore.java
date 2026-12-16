// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import ru.elementcraft.commons.__libraries__.h2.mvstore.rtree.MVRTreeMap;
import ru.elementcraft.commons.__libraries__.h2.mvstore.rtree.SpatialDataType;
import java.util.Map;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.h2.mvstore.RootReference;
import java.util.concurrent.ConcurrentMap;
import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.Cursor;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.IsolationLevel;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.StringDataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.LongDataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.MetaType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.ObjectDataType;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;

public class TransactionStore
{
    final MVStore store;
    final int timeoutMillis;
    private final MVMap<Integer, Object[]> preparedTransactions;
    private final MVMap<String, DataType<?>> typeRegistry;
    final MVMap<Long, Record<?, ?>>[] undoLogs;
    private final MVMap.Builder<Long, Record<?, ?>> undoLogBuilder;
    private final DataType<?> dataType;
    final AtomicReference<VersionedBitSet> openTransactions;
    final AtomicReference<BitSet> committingTransactions;
    private boolean init;
    private int maxTransactionId;
    private final AtomicReferenceArray<Transaction> transactions;
    private static final String TYPE_REGISTRY_NAME = "_";
    public static final String UNDO_LOG_NAME_PREFIX = "undoLog";
    private static final char UNDO_LOG_COMMITTED = '-';
    private static final char UNDO_LOG_OPEN = '.';
    private static final int MAX_OPEN_TRANSACTIONS = 65535;
    private static final int LOG_ID_BITS = 40;
    private static final long LOG_ID_MASK = 1099511627775L;
    private static final RollbackListener ROLLBACK_LISTENER_NONE;
    
    private static String getUndoLogName(final int i) {
        return (i > 0) ? ("undoLog." + i) : "undoLog.";
    }
    
    public TransactionStore(final MVStore mvStore) {
        this(mvStore, new ObjectDataType());
    }
    
    public TransactionStore(final MVStore mvStore, final DataType<?> dataType) {
        this(mvStore, new MetaType<Object>(null, mvStore.backgroundExceptionHandler), dataType, 0);
    }
    
    public TransactionStore(final MVStore store, final MetaType<?> metaType, final DataType<?> dataType, final int timeoutMillis) {
        this.undoLogs = new MVMap[65535];
        this.openTransactions = new AtomicReference<VersionedBitSet>(new VersionedBitSet());
        this.committingTransactions = new AtomicReference<BitSet>(new BitSet());
        this.maxTransactionId = 65535;
        this.transactions = new AtomicReferenceArray<Transaction>(65536);
        this.store = store;
        this.dataType = dataType;
        this.timeoutMillis = timeoutMillis;
        this.typeRegistry = openTypeRegistry(store, metaType);
        this.preparedTransactions = store.openMap("openTransactions", (MVMap.MapBuilder<MVMap<Integer, Object[]>, Object, Object>)new MVMap.Builder());
        this.undoLogBuilder = this.createUndoLogBuilder();
    }
    
    MVMap.Builder<Long, Record<?, ?>> createUndoLogBuilder() {
        return new MVMap.Builder<Long, Record<?, ?>>().singleWriter().keyType(LongDataType.INSTANCE).valueType((DataType<? super Record<?, ?>>)new Record.Type(this));
    }
    
    private static MVMap<String, DataType<?>> openTypeRegistry(final MVStore mvStore, final MetaType<?> metaType) {
        return mvStore.openMap("_", (MVMap.MapBuilder<MVMap<String, DataType<?>>, Object, Object>)new MVMap.Builder().keyType((DataType)StringDataType.INSTANCE).valueType(metaType));
    }
    
    public void init() {
        this.init(TransactionStore.ROLLBACK_LISTENER_NONE);
    }
    
    public void init(final RollbackListener rollbackListener) {
        if (!this.init) {
            for (final String s : this.store.getMapNames()) {
                if (s.startsWith("undoLog")) {
                    if (s.length() > "undoLog".length()) {
                        boolean b = s.charAt("undoLog".length()) == '-';
                        if (this.store.hasData(s)) {
                            final int uInt31 = StringUtils.parseUInt31(s, "undoLog".length() + 1, s.length());
                            if (!this.openTransactions.get().get(uInt31)) {
                                final Object[] array = this.preparedTransactions.get(uInt31);
                                int intValue;
                                String s2;
                                if (array == null) {
                                    intValue = 1;
                                    s2 = null;
                                }
                                else {
                                    intValue = (int)array[0];
                                    s2 = (String)array[1];
                                }
                                final MVMap openMap = this.store.openMap(s, (MVMap.MapBuilder<MVMap, Object, Object>)this.undoLogBuilder);
                                this.undoLogs[uInt31] = openMap;
                                final Long n = (Long)openMap.lastKey();
                                assert n != null;
                                assert getTransactionId(n) == uInt31;
                                long n2 = getLogId(n) + 1L;
                                if (b) {
                                    this.store.renameMap(openMap, getUndoLogName(uInt31));
                                    this.markUndoLogAsCommitted(uInt31);
                                }
                                else {
                                    b = (n2 > 1099511627775L);
                                }
                                if (b) {
                                    intValue = 3;
                                    final Long n3 = (Long)openMap.lowerKey(n);
                                    assert getTransactionId(n3) == uInt31;
                                    n2 = ((n3 == null) ? 0L : (getLogId(n3) + 1L));
                                }
                                this.registerTransaction(uInt31, intValue, s2, n2, this.timeoutMillis, 0, IsolationLevel.READ_COMMITTED, rollbackListener);
                                continue;
                            }
                        }
                    }
                    if (this.store.isReadOnly()) {
                        continue;
                    }
                    this.store.removeMap(s);
                }
            }
            this.init = true;
        }
    }
    
    private void markUndoLogAsCommitted(final int n) {
        this.addUndoLogRecord(n, 1099511627775L, Record.COMMIT_MARKER);
    }
    
    public void endLeftoverTransactions() {
        for (final Transaction transaction : this.getOpenTransactions()) {
            final int status = transaction.getStatus();
            if (status == 3) {
                transaction.commit();
            }
            else {
                if (status == 2) {
                    continue;
                }
                transaction.rollback();
            }
        }
    }
    
    int getMaxTransactionId() {
        return this.maxTransactionId;
    }
    
    public void setMaxTransactionId(final int n) {
        DataUtils.checkArgument(n <= 65535, "Concurrent transactions limit is too high: {0}", n);
        this.maxTransactionId = n;
    }
    
    public boolean hasMap(final String s) {
        return this.store.hasMap(s);
    }
    
    static long getOperationId(final int i, final long l) {
        DataUtils.checkArgument(i >= 0 && i < 16777216, "Transaction id out of range: {0}", i);
        DataUtils.checkArgument(l >= 0L && l <= 1099511627775L, "Transaction log id out of range: {0}", l);
        return (long)i << 40 | l;
    }
    
    static int getTransactionId(final long n) {
        return (int)(n >>> 40);
    }
    
    static long getLogId(final long n) {
        return n & 0xFFFFFFFFFFL;
    }
    
    public List<Transaction> getOpenTransactions() {
        if (!this.init) {
            this.init();
        }
        final ArrayList list = new ArrayList();
        int nextSetBit = 0;
        while ((nextSetBit = this.openTransactions.get().nextSetBit(nextSetBit + 1)) > 0) {
            final Transaction transaction = this.getTransaction(nextSetBit);
            if (transaction != null && transaction.getStatus() != 0) {
                list.add(transaction);
            }
        }
        return list;
    }
    
    public synchronized void close() {
        this.store.commit();
    }
    
    public Transaction begin() {
        return this.begin(TransactionStore.ROLLBACK_LISTENER_NONE, this.timeoutMillis, 0, IsolationLevel.READ_COMMITTED);
    }
    
    public Transaction begin(final RollbackListener rollbackListener, final int n, final int n2, final IsolationLevel isolationLevel) {
        return this.registerTransaction(0, 1, null, 0L, n, n2, isolationLevel, rollbackListener);
    }
    
    private Transaction registerTransaction(final int n, final int n2, final String s, final long n3, final int n4, final int n5, final IsolationLevel isolationLevel, final RollbackListener rollbackListener) {
        VersionedBitSet expectedValue;
        VersionedBitSet clone;
        int nextClearBit;
        long version;
        do {
            expectedValue = this.openTransactions.get();
            if (n == 0) {
                nextClearBit = expectedValue.nextClearBit(1);
            }
            else {
                nextClearBit = n;
                assert !expectedValue.get(nextClearBit);
            }
            if (nextClearBit > this.maxTransactionId) {
                throw DataUtils.newMVStoreException(102, "There are {0} open transactions", nextClearBit - 1);
            }
            clone = expectedValue.clone();
            clone.set(nextClearBit);
            version = clone.getVersion() + 1L;
            clone.setVersion(version);
        } while (!this.openTransactions.compareAndSet(expectedValue, clone));
        final Transaction newValue = new Transaction(this, nextClearBit, version, n2, s, n3, n4, n5, isolationLevel, rollbackListener);
        assert this.transactions.get(nextClearBit) == null;
        this.transactions.set(nextClearBit, newValue);
        if (this.undoLogs[nextClearBit] == null) {
            this.undoLogs[nextClearBit] = this.store.openMap(getUndoLogName(nextClearBit), (MVMap.MapBuilder<MVMap<Long, Record<?, ?>>, Object, Object>)this.undoLogBuilder);
        }
        return newValue;
    }
    
    void storeTransaction(final Transaction transaction) {
        if (transaction.getStatus() == 2 || transaction.getName() != null) {
            this.preparedTransactions.put(transaction.getId(), new Object[] { transaction.getStatus(), transaction.getName() });
            transaction.wasStored = true;
        }
    }
    
    long addUndoLogRecord(final int i, final long n, final Record<?, ?> record) {
        final MVMap<Long, Record<?, ?>> mvMap = this.undoLogs[i];
        final long operationId = getOperationId(i, n);
        if (n == 0L && !mvMap.isEmpty()) {
            throw DataUtils.newMVStoreException(102, "An old transaction with the same id is still open: {0}", i);
        }
        mvMap.append(operationId, record);
        return operationId;
    }
    
    void removeUndoLogRecord(final int n) {
        this.undoLogs[n].trimLast();
    }
    
    void removeMap(final TransactionMap<?, ?> transactionMap) {
        this.store.removeMap(transactionMap.map);
    }
    
    void commit(final Transaction transaction, final boolean b) {
        if (!this.store.isClosed()) {
            final int transactionId = transaction.transactionId;
            final MVMap<Long, Record<?, ?>> mvMap = this.undoLogs[transactionId];
            Cursor<Long, Record<?, ?>> cursor;
            if (b) {
                this.removeUndoLogRecord(transactionId);
                cursor = mvMap.cursor(null);
            }
            else {
                cursor = mvMap.cursor(null);
                this.markUndoLogAsCommitted(transactionId);
            }
            this.flipCommittingTransactionsBit(transactionId, true);
            final CommitDecisionMaker commitDecisionMaker = new CommitDecisionMaker();
            try {
                while (cursor.hasNext()) {
                    final Long n = cursor.next();
                    final Record record = cursor.getValue();
                    final MVMap<Object, VersionedValue<Object>> openMap = this.openMap(record.mapId);
                    if (openMap != null && !openMap.isClosed()) {
                        final K key = record.key;
                        commitDecisionMaker.setUndoKey(n);
                        openMap.operate(key, (Object)null, (MVMap.DecisionMaker<? super Object>)commitDecisionMaker);
                    }
                }
            }
            finally {
                try {
                    mvMap.clear();
                }
                finally {
                    this.flipCommittingTransactionsBit(transactionId, false);
                }
            }
        }
    }
    
    private void flipCommittingTransactionsBit(final int n, final boolean value) {
        BitSet expectedValue;
        BitSet newValue;
        do {
            expectedValue = this.committingTransactions.get();
            assert expectedValue.get(n) != value : value ? "Double commit" : "Mysterious bit's disappearance";
            newValue = (BitSet)expectedValue.clone();
            newValue.set(n, value);
        } while (!this.committingTransactions.compareAndSet(expectedValue, newValue));
    }
    
     <K, V> MVMap<K, VersionedValue<V>> openVersionedMap(final String s, final DataType<K> dataType, final DataType<V> dataType2) {
        return (MVMap<K, VersionedValue<V>>)this.openMap(s, (DataType<Object>)dataType, (DataType<VersionedValue<V>>)((dataType2 == null) ? null : new VersionedValueType((DataType<Object>)dataType2)));
    }
    
    public <K, V> MVMap<K, V> openMap(final String s, final DataType<K> dataType, final DataType<V> dataType2) {
        return this.store.openMap(s, (MVMap.MapBuilder<MVMap<K, V>, Object, Object>)new TxMapBuilder(this.typeRegistry, this.dataType).keyType((DataType)dataType).valueType(dataType2));
    }
    
     <K, V> MVMap<K, VersionedValue<V>> openMap(final int n) {
        MVMap<Object, Object> mvMap = this.store.getMap(n);
        if (mvMap == null) {
            if (this.store.getMapName(n) == null) {
                return null;
            }
            mvMap = this.store.openMap(n, (MVMap.MapBuilder<MVMap<Object, Object>, Object, Object>)new TxMapBuilder(this.typeRegistry, this.dataType));
        }
        return (MVMap<K, VersionedValue<V>>)mvMap;
    }
    
     <K, V> MVMap<K, VersionedValue<V>> getMap(final int i) {
        ConcurrentMap<K, V> concurrentMap = (ConcurrentMap<K, V>)this.store.getMap(i);
        if (concurrentMap == null && !this.init) {
            concurrentMap = (ConcurrentMap<K, V>)this.openMap(i);
        }
        assert concurrentMap != null : "map with id " + i + " is missing" + (this.init ? "" : " during initialization");
        return (MVMap<K, VersionedValue<V>>)concurrentMap;
    }
    
    void endTransaction(final Transaction transaction, final boolean b) {
        transaction.closeIt();
        final int transactionId = transaction.transactionId;
        this.transactions.set(transactionId, null);
        VersionedBitSet expectedValue;
        VersionedBitSet clone;
        do {
            expectedValue = this.openTransactions.get();
            assert expectedValue.get(transactionId);
            clone = expectedValue.clone();
            clone.clear(transactionId);
        } while (!this.openTransactions.compareAndSet(expectedValue, clone));
        if (b) {
            final boolean wasStored = transaction.wasStored;
            if (wasStored && !this.preparedTransactions.isClosed()) {
                this.preparedTransactions.remove(transactionId);
            }
            if (this.store.isVersioningRequired()) {
                if (wasStored || this.store.getAutoCommitDelay() == 0) {
                    this.store.commit();
                }
                else if (this.isUndoEmpty() && this.store.getUnsavedMemory() * 4 > this.store.getAutoCommitMemory() * 3) {
                    this.store.tryCommit();
                }
            }
        }
    }
    
    RootReference<Long, Record<?, ?>>[] collectUndoLogRootReferences() {
        final BitSet set = this.openTransactions.get();
        final RootReference[] array = new RootReference[set.length()];
        for (int i = set.nextSetBit(0); i >= 0; i = set.nextSetBit(i + 1)) {
            final MVMap<Long, Record<?, ?>> mvMap = this.undoLogs[i];
            if (mvMap != null) {
                final RootReference<Long, Record<?, ?>> root = mvMap.getRoot();
                if (root.needFlush()) {
                    return null;
                }
                array[i] = root;
            }
        }
        return array;
    }
    
    static long calculateUndoLogsTotalSize(final RootReference<Long, Record<?, ?>>[] array) {
        long n = 0L;
        for (final RootReference<Long, Record<?, ?>> rootReference : array) {
            if (rootReference != null) {
                n += rootReference.getTotalCount();
            }
        }
        return n;
    }
    
    private boolean isUndoEmpty() {
        final BitSet set = this.openTransactions.get();
        for (int i = set.nextSetBit(0); i >= 0; i = set.nextSetBit(i + 1)) {
            final MVMap<Long, Record<?, ?>> mvMap = this.undoLogs[i];
            if (mvMap != null && !mvMap.isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    Transaction getTransaction(final int i) {
        return this.transactions.get(i);
    }
    
    void rollbackTo(final Transaction transaction, final long n, final long n2) {
        final int id = transaction.getId();
        final MVMap<Long, Record<?, ?>> mvMap = this.undoLogs[id];
        final RollbackDecisionMaker rollbackDecisionMaker = new RollbackDecisionMaker(this, id, n2, transaction.listener);
        for (long n3 = n - 1L; n3 >= n2; --n3) {
            mvMap.operate(getOperationId(id, n3), null, rollbackDecisionMaker);
            rollbackDecisionMaker.reset();
        }
    }
    
    Iterator<Change> getChanges(final Transaction transaction, final long n, final long n2) {
        return new Iterator<Change>() {
            private long logId = n - 1L;
            private Change current;
            final /* synthetic */ MVMap val$undoLog = TransactionStore.this.undoLogs[transaction.getId()];
            
            private void fetchNext() {
                final int id = transaction.getId();
                while (this.logId >= n2) {
                    final Long value = TransactionStore.getOperationId(id, this.logId);
                    final Record record = this.val$undoLog.get(value);
                    --this.logId;
                    if (record == null) {
                        final Long n = this.val$undoLog.floorKey(value);
                        if (n == null) {
                            break;
                        }
                        if (TransactionStore.getTransactionId(n) != id) {
                            break;
                        }
                        this.logId = TransactionStore.getLogId(n);
                    }
                    else {
                        final MVMap<Object, VersionedValue<Object>> openMap = TransactionStore.this.openMap(record.mapId);
                        if (openMap != null) {
                            final VersionedValue<V> oldValue = record.oldValue;
                            this.current = new Change(openMap.getName(), record.key, (oldValue == null) ? null : oldValue.getCurrentValue());
                            return;
                        }
                        continue;
                    }
                }
                this.current = null;
            }
            
            @Override
            public boolean hasNext() {
                if (this.current == null) {
                    this.fetchNext();
                }
                return this.current != null;
            }
            
            @Override
            public Change next() {
                if (!this.hasNext()) {
                    throw DataUtils.newUnsupportedOperationException("no data");
                }
                final Change current = this.current;
                this.current = null;
                return current;
            }
        };
    }
    
    static {
        ROLLBACK_LISTENER_NONE = ((p0, p1, p2, p3) -> {});
    }
    
    public static class Change
    {
        public final String mapName;
        public final Object key;
        public final Object value;
        
        public Change(final String mapName, final Object key, final Object value) {
            this.mapName = mapName;
            this.key = key;
            this.value = value;
        }
    }
    
    private static final class TxMapBuilder<K, V> extends MVMap.Builder<K, V>
    {
        private final MVMap<String, DataType<?>> typeRegistry;
        private final DataType defaultDataType;
        
        TxMapBuilder(final MVMap<String, DataType<?>> typeRegistry, final DataType<?> defaultDataType) {
            this.typeRegistry = typeRegistry;
            this.defaultDataType = defaultDataType;
        }
        
        private void registerDataType(final DataType<?> dataType) {
            if (this.typeRegistry.putIfAbsent(getDataTypeRegistrationKey(dataType), dataType) != null) {}
        }
        
        static String getDataTypeRegistrationKey(final DataType<?> o) {
            return Integer.toHexString(Objects.hashCode(o));
        }
        
        @Override
        public MVMap<K, V> create(final MVStore mvStore, final Map<String, Object> map) {
            final DataType<K> keyType = this.getKeyType();
            if (keyType == null) {
                final String s = map.remove("key");
                if (s != null) {
                    final DataType keyType2 = this.typeRegistry.get(s);
                    if (keyType2 == null) {
                        throw DataUtils.newMVStoreException(106, "Data type with hash {0} can not be found", s);
                    }
                    this.setKeyType(keyType2);
                }
            }
            else {
                this.registerDataType(keyType);
            }
            final DataType<V> valueType = this.getValueType();
            if (valueType == null) {
                final String s2 = (String)map.remove("val");
                if (s2 != null) {
                    final DataType valueType2 = this.typeRegistry.get(s2);
                    if (valueType2 == null) {
                        throw DataUtils.newMVStoreException(106, "Data type with hash {0} can not be found", s2);
                    }
                    this.setValueType(valueType2);
                }
            }
            else {
                this.registerDataType(valueType);
            }
            if (this.getKeyType() == null) {
                this.setKeyType(this.defaultDataType);
                this.registerDataType(this.getKeyType());
            }
            if (this.getValueType() == null) {
                this.setValueType((DataType<? super V>)new VersionedValueType(this.defaultDataType));
                this.registerDataType(this.getValueType());
            }
            map.put("store", mvStore);
            map.put("key", this.getKeyType());
            map.put("val", this.getValueType());
            return this.create(map);
        }
        
        @Override
        protected MVMap<K, V> create(final Map<String, Object> map) {
            if ("rtree".equals(map.get("type"))) {
                return (MVMap<K, V>)new MVRTreeMap(map, (SpatialDataType)this.getKeyType(), this.getValueType());
            }
            return new TMVMap<K, V>(map, (DataType<K>)this.getKeyType(), (DataType<V>)this.getValueType());
        }
        
        private static final class TMVMap<K, V> extends MVMap<K, V>
        {
            private final String type;
            
            TMVMap(final Map<String, Object> map, final DataType<K> dataType, final DataType<V> dataType2) {
                super(map, dataType, dataType2);
                this.type = map.get("type");
            }
            
            private TMVMap(final MVMap<K, V> mvMap) {
                super(mvMap);
                this.type = mvMap.getType();
            }
            
            @Override
            protected MVMap<K, V> cloneIt() {
                return new TMVMap((MVMap<Object, Object>)this);
            }
            
            @Override
            public String getType() {
                return this.type;
            }
            
            @Override
            protected String asString(final String s) {
                final StringBuilder sb = new StringBuilder();
                sb.append(super.asString(s));
                DataUtils.appendMap(sb, "key", TxMapBuilder.getDataTypeRegistrationKey(this.getKeyType()));
                DataUtils.appendMap(sb, "val", TxMapBuilder.getDataTypeRegistrationKey(this.getValueType()));
                return sb.toString();
            }
        }
    }
    
    public interface RollbackListener
    {
        void onRollback(final MVMap<Object, VersionedValue<Object>> p0, final Object p1, final VersionedValue<Object> p2, final VersionedValue<Object> p3);
    }
}
