// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import ru.elementcraft.commons.__libraries__.h2.mvstore.type.ObjectDataType;
import ru.elementcraft.commons.__libraries__.h2.util.MemoryEstimator;
import java.util.Arrays;
import java.util.AbstractSet;
import java.util.Set;
import java.util.Iterator;
import java.util.AbstractList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.ConcurrentMap;
import java.util.AbstractMap;

public class MVMap<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V>
{
    public final MVStore store;
    private final AtomicReference<RootReference<K, V>> root;
    private final int id;
    private final long createVersion;
    private final DataType<K> keyType;
    private final DataType<V> valueType;
    private final int keysPerPage;
    private final boolean singleWriter;
    private final K[] keysBuffer;
    private final V[] valuesBuffer;
    private final Object lock;
    private volatile boolean notificationRequested;
    private volatile boolean closed;
    private boolean readOnly;
    private boolean isVolatile;
    private final AtomicLong avgKeySize;
    private final AtomicLong avgValSize;
    static final long INITIAL_VERSION = -1L;
    
    protected MVMap(final Map<String, Object> map, final DataType<K> dataType, final DataType<V> dataType2) {
        this(map.get("store"), dataType, dataType2, DataUtils.readHexInt(map, "id", 0), DataUtils.readHexLong(map, "createVersion", 0L), (AtomicReference)new AtomicReference(), map.get("store").getKeysPerPage(), map.containsKey("singleWriter") && (boolean)map.get("singleWriter"));
        this.setInitialRoot(this.createEmptyLeaf(), this.store.getCurrentVersion());
    }
    
    protected MVMap(final MVMap<K, V> mvMap) {
        this(mvMap.store, mvMap.keyType, mvMap.valueType, mvMap.id, mvMap.createVersion, (AtomicReference)new AtomicReference(mvMap.root.get()), mvMap.keysPerPage, mvMap.singleWriter);
    }
    
    MVMap(final MVStore mvStore, final int n, final DataType<K> dataType, final DataType<V> dataType2) {
        this(mvStore, dataType, dataType2, n, 0L, (AtomicReference)new AtomicReference(), mvStore.getKeysPerPage(), false);
        this.setInitialRoot(this.createEmptyLeaf(), mvStore.getCurrentVersion());
    }
    
    private MVMap(final MVStore store, final DataType<K> keyType, final DataType<V> valueType, final int id, final long createVersion, final AtomicReference<RootReference<K, V>> root, final int keysPerPage, final boolean singleWriter) {
        this.lock = new Object();
        this.store = store;
        this.id = id;
        this.createVersion = createVersion;
        this.keyType = keyType;
        this.valueType = valueType;
        this.root = root;
        this.keysPerPage = keysPerPage;
        this.keysBuffer = (K[])(singleWriter ? keyType.createStorage(keysPerPage) : null);
        this.valuesBuffer = (V[])(singleWriter ? valueType.createStorage(keysPerPage) : null);
        this.singleWriter = singleWriter;
        this.avgKeySize = (keyType.isMemoryEstimationAllowed() ? new AtomicLong() : null);
        this.avgValSize = (valueType.isMemoryEstimationAllowed() ? new AtomicLong() : null);
    }
    
    protected MVMap<K, V> cloneIt() {
        return new MVMap<K, V>(this);
    }
    
    static String getMapRootKey(final int i) {
        return "root." + Integer.toHexString(i);
    }
    
    static String getMapKey(final int i) {
        return "map." + Integer.toHexString(i);
    }
    
    @Override
    public V put(final K k, final V v) {
        DataUtils.checkArgument(v != null, "The value may not be null", new Object[0]);
        return this.operate(k, v, DecisionMaker.PUT);
    }
    
    public final K firstKey() {
        return this.getFirstLast(true);
    }
    
    public final K lastKey() {
        return this.getFirstLast(false);
    }
    
    public final K getKey(final long n) {
        if (n < 0L || n >= this.sizeAsLong()) {
            return null;
        }
        Page<K, V> page = this.getRootPage();
        long n2 = 0L;
        while (!page.isLeaf()) {
            int i;
            int childPageCount;
            for (i = 0, childPageCount = this.getChildPageCount(page); i < childPageCount; ++i) {
                final long counts = page.getCounts(i);
                if (n < counts + n2) {
                    break;
                }
                n2 += counts;
            }
            if (i == childPageCount) {
                return null;
            }
            page = page.getChildPage(i);
        }
        if (n >= n2 + page.getKeyCount()) {
            return null;
        }
        return (K)page.getKey((int)(n - n2));
    }
    
    public final List<K> keyList() {
        return new AbstractList<K>() {
            @Override
            public K get(final int n) {
                return MVMap.this.getKey(n);
            }
            
            @Override
            public int size() {
                return MVMap.this.size();
            }
            
            @Override
            public int indexOf(final Object o) {
                return (int)MVMap.this.getKeyIndex(o);
            }
        };
    }
    
    public final long getKeyIndex(final K k) {
        Page<K, V> page = this.getRootPage();
        if (page.getTotalCount() == 0L) {
            return -1L;
        }
        long n = 0L;
        int binarySearch;
        while (true) {
            binarySearch = page.binarySearch(k);
            if (page.isLeaf()) {
                break;
            }
            if (binarySearch++ < 0) {
                binarySearch = -binarySearch;
            }
            for (int i = 0; i < binarySearch; ++i) {
                n += page.getCounts(i);
            }
            page = page.getChildPage(binarySearch);
        }
        if (binarySearch < 0) {
            n = -n;
        }
        return n + binarySearch;
    }
    
    private K getFirstLast(final boolean b) {
        return this.getFirstLast(this.getRootPage(), b);
    }
    
    private K getFirstLast(Page<K, V> childPage, final boolean b) {
        if (childPage.getTotalCount() == 0L) {
            return null;
        }
        while (!childPage.isLeaf()) {
            childPage = childPage.getChildPage(b ? 0 : (this.getChildPageCount(childPage) - 1));
        }
        return (K)childPage.getKey(b ? 0 : (childPage.getKeyCount() - 1));
    }
    
    public final K higherKey(final K k) {
        return this.getMinMax(k, false, true);
    }
    
    public final K higherKey(final RootReference<K, V> rootReference, final K k) {
        return this.getMinMax(rootReference, k, false, true);
    }
    
    public final K ceilingKey(final K k) {
        return this.getMinMax(k, false, false);
    }
    
    public final K floorKey(final K k) {
        return this.getMinMax(k, true, false);
    }
    
    public final K lowerKey(final K k) {
        return this.getMinMax(k, true, true);
    }
    
    public final K lowerKey(final RootReference<K, V> rootReference, final K k) {
        return this.getMinMax(rootReference, k, true, true);
    }
    
    private K getMinMax(final K k, final boolean b, final boolean b2) {
        return this.getMinMax(this.flushAndGetRoot(), k, b, b2);
    }
    
    private K getMinMax(final RootReference<K, V> rootReference, final K k, final boolean b, final boolean b2) {
        return this.getMinMax(rootReference.root, k, b, b2);
    }
    
    private K getMinMax(final Page<K, V> page, final K k, final boolean b, final boolean b2) {
        int binarySearch = page.binarySearch(k);
        if (!page.isLeaf()) {
            if (binarySearch++ < 0) {
                binarySearch = -binarySearch;
            }
            while (binarySearch >= 0 && binarySearch < this.getChildPageCount(page)) {
                final Object minMax = this.getMinMax(page.getChildPage(binarySearch), k, b, b2);
                if (minMax != null) {
                    return (K)minMax;
                }
                binarySearch += (b ? -1 : 1);
            }
            return null;
        }
        if (binarySearch < 0) {
            binarySearch = -binarySearch - (b ? 2 : 1);
        }
        else if (b2) {
            binarySearch += (b ? -1 : 1);
        }
        if (binarySearch < 0 || binarySearch >= page.getKeyCount()) {
            return null;
        }
        return (K)page.getKey(binarySearch);
    }
    
    @Override
    public final V get(final Object o) {
        return this.get(this.getRootPage(), o);
    }
    
    public V get(final Page<K, V> page, final K k) {
        return Page.get(page, k);
    }
    
    @Override
    public final boolean containsKey(final Object o) {
        return this.get(o) != null;
    }
    
    @Override
    public void clear() {
        this.clearIt();
    }
    
    RootReference<K, V> clearIt() {
        final Page<K, V> emptyLeaf = this.createEmptyLeaf();
        int n = 0;
        RootReference<K, V> rootReference;
        while (true) {
            rootReference = this.flushAndGetRoot();
            if (rootReference.getTotalCount() == 0L) {
                break;
            }
            int lockedByCurrentThread = rootReference.isLockedByCurrentThread() ? 1 : 0;
            if (lockedByCurrentThread == 0) {
                if (n++ == 0) {
                    this.beforeWrite();
                }
                else if (n > 3 || rootReference.isLocked()) {
                    rootReference = this.lockRoot(rootReference, n);
                    lockedByCurrentThread = 1;
                }
            }
            Cloneable root = rootReference.root;
            final long version = rootReference.version;
            try {
                if (lockedByCurrentThread == 0) {
                    rootReference = rootReference.updateRootPage(emptyLeaf, n);
                    if (rootReference == null) {
                        continue;
                    }
                }
                if (this.isPersistent()) {
                    this.store.registerUnsavedMemory(((Page)root).removeAllRecursive(version));
                }
                root = emptyLeaf;
                return rootReference;
            }
            finally {
                if (lockedByCurrentThread != 0) {
                    this.unlockRoot((Page<K, V>)root);
                }
            }
        }
        return rootReference;
    }
    
    final void close() {
        this.closed = true;
    }
    
    public final boolean isClosed() {
        return this.closed;
    }
    
    @Override
    public V remove(final Object o) {
        return this.operate(o, null, DecisionMaker.REMOVE);
    }
    
    @Override
    public final V putIfAbsent(final K k, final V v) {
        return this.operate(k, v, DecisionMaker.IF_ABSENT);
    }
    
    @Override
    public boolean remove(final Object o, final Object o2) {
        final EqualsDecisionMaker equalsDecisionMaker = new EqualsDecisionMaker((DataType<V>)this.valueType, (V)o2);
        this.operate(o, null, equalsDecisionMaker);
        return equalsDecisionMaker.getDecision() != Decision.ABORT;
    }
    
    static <X> boolean areValuesEqual(final DataType<X> dataType, final X x, final X x2) {
        return x == x2 || (x != null && x2 != null && dataType.compare(x, x2) == 0);
    }
    
    @Override
    public final boolean replace(final K k, final V obj, final V v) {
        final EqualsDecisionMaker equalsDecisionMaker = new EqualsDecisionMaker((DataType<V>)this.valueType, (V)obj);
        final Object operate = this.operate(k, v, equalsDecisionMaker);
        final boolean b = equalsDecisionMaker.getDecision() != Decision.ABORT;
        assert !(!areValuesEqual((DataType<Object>)this.valueType, obj, operate)) : obj + " != " + operate;
        return b;
    }
    
    @Override
    public final V replace(final K k, final V v) {
        return this.operate(k, v, DecisionMaker.IF_PRESENT);
    }
    
    final int compare(final K k, final K i) {
        return this.keyType.compare(k, i);
    }
    
    public final DataType<K> getKeyType() {
        return this.keyType;
    }
    
    public final DataType<V> getValueType() {
        return this.valueType;
    }
    
    boolean isSingleWriter() {
        return this.singleWriter;
    }
    
    final Page<K, V> readPage(final long n) {
        return this.store.readPage(this, n);
    }
    
    final void setRootPos(final long n, final long n2) {
        Page<K, V> page = this.readOrCreateRootPage(n);
        if (page.map != this) {
            assert this.id == page.map.id;
            page = page.copy(this, false);
        }
        this.setInitialRoot(page, n2);
        this.setWriteVersion(this.store.getCurrentVersion());
    }
    
    private Page<K, V> readOrCreateRootPage(final long n) {
        return (n == 0L) ? this.createEmptyLeaf() : this.readPage(n);
    }
    
    public final Iterator<K> keyIterator(final K k) {
        return this.cursor(k, null, false);
    }
    
    public final Iterator<K> keyIteratorReverse(final K k) {
        return this.cursor(k, null, true);
    }
    
    final boolean rewritePage(final long n) {
        final Page<K, V> page = this.readPage(n);
        if (page.getKeyCount() == 0) {
            return true;
        }
        assert page.isSaved();
        final Object key = page.getKey(0);
        if (this.isClosed()) {
            return false;
        }
        final RewriteDecisionMaker rewriteDecisionMaker = new RewriteDecisionMaker<Object>(page.getPos());
        final Object operate = this.operate((K)key, null, (DecisionMaker<? super Object>)rewriteDecisionMaker);
        final boolean b = rewriteDecisionMaker.getDecision() != Decision.ABORT;
        assert operate != null;
        return b;
    }
    
    public final Cursor<K, V> cursor(final K k) {
        return this.cursor(k, null, false);
    }
    
    public final Cursor<K, V> cursor(final K k, final K i, final boolean b) {
        return this.cursor(this.flushAndGetRoot(), k, i, b);
    }
    
    public Cursor<K, V> cursor(final RootReference<K, V> rootReference, final K k, final K i, final boolean b) {
        return new Cursor<K, V>(rootReference, k, i, b);
    }
    
    @Override
    public final Set<Map.Entry<K, V>> entrySet() {
        return new AbstractSet<Map.Entry<K, V>>() {
            final /* synthetic */ RootReference val$rootReference = MVMap.this.flushAndGetRoot();
            
            @Override
            public Iterator<Map.Entry<K, V>> iterator() {
                return new Iterator<Map.Entry<K, V>>() {
                    final /* synthetic */ Cursor val$cursor = MVMap.this.cursor(MVMap$2.this.val$rootReference, null, null, false);
                    
                    @Override
                    public boolean hasNext() {
                        return this.val$cursor.hasNext();
                    }
                    
                    @Override
                    public Map.Entry<K, V> next() {
                        return new SimpleImmutableEntry<K, V>(this.val$cursor.next(), this.val$cursor.getValue());
                    }
                };
            }
            
            @Override
            public int size() {
                return MVMap.this.size();
            }
            
            @Override
            public boolean contains(final Object o) {
                return MVMap.this.containsKey(o);
            }
        };
    }
    
    @Override
    public Set<K> keySet() {
        return new AbstractSet<K>() {
            final /* synthetic */ RootReference val$rootReference = MVMap.this.flushAndGetRoot();
            
            @Override
            public Iterator<K> iterator() {
                return MVMap.this.cursor(this.val$rootReference, null, null, false);
            }
            
            @Override
            public int size() {
                return MVMap.this.size();
            }
            
            @Override
            public boolean contains(final Object o) {
                return MVMap.this.containsKey(o);
            }
        };
    }
    
    public final String getName() {
        return this.store.getMapName(this.id);
    }
    
    public final MVStore getStore() {
        return this.store;
    }
    
    protected final boolean isPersistent() {
        return this.store.getFileStore() != null && !this.isVolatile;
    }
    
    public final int getId() {
        return this.id;
    }
    
    public final Page<K, V> getRootPage() {
        return this.flushAndGetRoot().root;
    }
    
    public RootReference<K, V> getRoot() {
        return this.root.get();
    }
    
    public RootReference<K, V> flushAndGetRoot() {
        final RootReference<K, V> root = this.getRoot();
        if (this.singleWriter && root.getAppendCounter() > 0) {
            return this.flushAppendBuffer(root, true);
        }
        return root;
    }
    
    final void setInitialRoot(final Page<K, V> page, final long n) {
        this.root.set(new RootReference<K, V>(page, n));
    }
    
    final boolean compareAndSetRoot(final RootReference<K, V> expectedValue, final RootReference<K, V> newValue) {
        return this.root.compareAndSet(expectedValue, newValue);
    }
    
    final void rollbackTo(final long n) {
        if (n > this.createVersion) {
            this.rollbackRoot(n);
        }
    }
    
    boolean rollbackRoot(final long writeVersion) {
        RootReference<K, V> flushAndGetRoot;
        RootReference<K, V> previous;
        for (flushAndGetRoot = this.flushAndGetRoot(); flushAndGetRoot.version >= writeVersion && (previous = flushAndGetRoot.previous) != null; flushAndGetRoot = previous, this.closed = false) {
            if (this.root.compareAndSet(flushAndGetRoot, previous)) {}
        }
        this.setWriteVersion(writeVersion);
        return flushAndGetRoot.version < writeVersion;
    }
    
    protected static <K, V> boolean updateRoot(final RootReference<K, V> rootReference, final Page<K, V> page, final int n) {
        return rootReference.updateRootPage(page, n) != null;
    }
    
    private void removeUnusedOldVersions(final RootReference<K, V> rootReference) {
        rootReference.removeUnusedOldVersions(this.store.getOldestVersionToKeep());
    }
    
    public final boolean isReadOnly() {
        return this.readOnly;
    }
    
    public final void setVolatile(final boolean isVolatile) {
        this.isVolatile = isVolatile;
    }
    
    public final boolean isVolatile() {
        return this.isVolatile;
    }
    
    protected final void beforeWrite() {
        assert !this.getRoot().isLockedByCurrentThread() : this.getRoot();
        if (this.closed) {
            final int id = this.getId();
            throw DataUtils.newMVStoreException(4, "Map {0}({1}) is closed. {2}", this.store.getMapName(id), id, this.store.getPanicException());
        }
        if (this.readOnly) {
            throw DataUtils.newUnsupportedOperationException("This map is read-only");
        }
        this.store.beforeWrite(this);
    }
    
    @Override
    public final int hashCode() {
        return this.id;
    }
    
    @Override
    public final boolean equals(final Object o) {
        return this == o;
    }
    
    @Override
    public final int size() {
        final long sizeAsLong = this.sizeAsLong();
        return (sizeAsLong > 2147483647L) ? Integer.MAX_VALUE : ((int)sizeAsLong);
    }
    
    public final long sizeAsLong() {
        return this.getRoot().getTotalCount();
    }
    
    @Override
    public boolean isEmpty() {
        return this.sizeAsLong() == 0L;
    }
    
    final long getCreateVersion() {
        return this.createVersion;
    }
    
    public final MVMap<K, V> openVersion(final long lng) {
        if (this.readOnly) {
            throw DataUtils.newUnsupportedOperationException("This map is read-only; need to call the method on the writable map");
        }
        DataUtils.checkArgument(lng >= this.createVersion, "Unknown version {0}; this map was created in version is {1}", lng, this.createVersion);
        RootReference<K, V> flushAndGetRoot = this.flushAndGetRoot();
        this.removeUnusedOldVersions(flushAndGetRoot);
        RootReference<K, V> previous;
        while ((previous = flushAndGetRoot.previous) != null && previous.version >= lng) {
            flushAndGetRoot = previous;
        }
        if (previous == null && lng < this.store.getOldestVersionToKeep()) {
            throw DataUtils.newIllegalArgumentException("Unknown version {0}", lng);
        }
        final MVMap<K, V> openReadOnly = this.openReadOnly((Page<K, V>)flushAndGetRoot.root, lng);
        assert openReadOnly.getVersion() <= lng : openReadOnly.getVersion() + " <= " + lng;
        return (MVMap<K, V>)openReadOnly;
    }
    
    final MVMap<K, V> openReadOnly(final long n, final long n2) {
        return this.openReadOnly(this.readOrCreateRootPage(n), n2);
    }
    
    private MVMap<K, V> openReadOnly(final Page<K, V> page, final long n) {
        final MVMap<K, V> cloneIt = this.cloneIt();
        cloneIt.readOnly = true;
        cloneIt.setInitialRoot(page, n);
        return cloneIt;
    }
    
    public final long getVersion() {
        return this.getRoot().getVersion();
    }
    
    final boolean hasChangesSince(final long n) {
        return this.getRoot().hasChangesSince(n, this.isPersistent());
    }
    
    protected int getChildPageCount(final Page<K, V> page) {
        return page.getRawChildPageCount();
    }
    
    public String getType() {
        return null;
    }
    
    protected String asString(final String s) {
        final StringBuilder sb = new StringBuilder();
        if (s != null) {
            DataUtils.appendMap(sb, "name", s);
        }
        if (this.createVersion != 0L) {
            DataUtils.appendMap(sb, "createVersion", this.createVersion);
        }
        final String type = this.getType();
        if (type != null) {
            DataUtils.appendMap(sb, "type", type);
        }
        return sb.toString();
    }
    
    final RootReference<K, V> setWriteVersion(final long n) {
        int n2 = 0;
        while (true) {
            RootReference<K, V> rootReference = this.flushAndGetRoot();
            if (rootReference.version >= n) {
                return rootReference;
            }
            if (this.isClosed() && rootReference.getVersion() + 1L < this.store.getOldestVersionToKeep()) {
                this.store.deregisterMapRoot(this.id);
                return null;
            }
            RootReference<K, V> lockRoot = null;
            if (++n2 > 3 || rootReference.isLocked()) {
                lockRoot = this.lockRoot(rootReference, n2);
                rootReference = this.flushAndGetRoot();
            }
            try {
                final RootReference tryUnlockAndUpdateVersion = rootReference.tryUnlockAndUpdateVersion(n, n2);
                if (tryUnlockAndUpdateVersion != null) {
                    lockRoot = null;
                    this.removeUnusedOldVersions(tryUnlockAndUpdateVersion);
                    return tryUnlockAndUpdateVersion;
                }
                continue;
            }
            finally {
                if (lockRoot != null) {
                    this.unlockRoot();
                }
            }
        }
    }
    
    protected Page<K, V> createEmptyLeaf() {
        return Page.createEmptyLeaf(this);
    }
    
    protected Page<K, V> createEmptyNode() {
        return Page.createEmptyNode(this);
    }
    
    final void copyFrom(final MVMap<K, V> mvMap) {
        final MVStore.TxCounter registerVersionUsage = this.store.registerVersionUsage();
        try {
            this.beforeWrite();
            this.copy(mvMap.getRootPage(), null, 0);
        }
        finally {
            this.store.deregisterVersionUsage(registerVersionUsage);
        }
    }
    
    private void copy(final Page<K, V> page, final Page<K, V> page2, final int n) {
        final Page<K, V> copy = page.copy(this, true);
        if (page2 == null) {
            this.setInitialRoot(copy, -1L);
        }
        else {
            page2.setChild(n, copy);
        }
        if (!page.isLeaf()) {
            for (int i = 0; i < this.getChildPageCount(copy); ++i) {
                if (page.getChildPagePos(i) != 0L) {
                    this.copy(page.getChildPage(i), copy, i);
                }
            }
            copy.setComplete();
        }
        this.store.registerUnsavedMemory(copy.getMemory());
        if (this.store.isSaveNeeded()) {
            this.store.commit();
        }
    }
    
    private RootReference<K, V> flushAppendBuffer(RootReference<K, V> rootReference, final boolean b) {
        int lockedByCurrentThread;
        final boolean b2 = (lockedByCurrentThread = (rootReference.isLockedByCurrentThread() ? 1 : 0)) != 0;
        final int keysPerPage = this.store.getKeysPerPage();
        try {
            final IntValueHolder intValueHolder = new IntValueHolder();
            int n = 0;
            final int n2 = b ? 0 : (keysPerPage - 1);
            int appendCounter;
            while ((appendCounter = rootReference.getAppendCounter()) > n2) {
                if (lockedByCurrentThread == 0) {
                    rootReference = this.tryLock(rootReference, ++n);
                    if (rootReference == null) {
                        rootReference = this.getRoot();
                        continue;
                    }
                    lockedByCurrentThread = 1;
                }
                final Page<K, V> root = (Page<K, V>)rootReference.root;
                final long version = rootReference.version;
                final CursorPos<K, V> appendCursorPos = root.getAppendCursorPos(null);
                assert appendCursorPos != null;
                assert appendCursorPos.index < 0 : appendCursorPos.index;
                final int i = -appendCursorPos.index - 1;
                assert i == appendCursorPos.page.getKeyCount() : i + " != " + appendCursorPos.page.getKeyCount();
                Cloneable cloneable = appendCursorPos.page;
                Object parent = appendCursorPos;
                Object o = appendCursorPos.parent;
                int n3 = 0;
                Cloneable cloneable2 = null;
                final int n4 = keysPerPage - ((Page)cloneable).getKeyCount();
                if (n4 > 0) {
                    cloneable = ((Page)cloneable).copy();
                    if (appendCounter <= n4) {
                        ((Page)cloneable).expand(appendCounter, this.keysBuffer, this.valuesBuffer);
                    }
                    else {
                        ((Page)cloneable).expand(n4, this.keysBuffer, this.valuesBuffer);
                        final int n5 = appendCounter - n4;
                        if (b) {
                            final Object[] keyStorage = ((Page)cloneable).createKeyStorage(n5);
                            final Object[] valueStorage = ((Page)cloneable).createValueStorage(n5);
                            System.arraycopy(this.keysBuffer, n4, keyStorage, 0, n5);
                            if (this.valuesBuffer != null) {
                                System.arraycopy(this.valuesBuffer, n4, valueStorage, 0, n5);
                            }
                            cloneable2 = Page.createLeaf((MVMap<Object, Object>)this, keyStorage, valueStorage, 0);
                        }
                        else {
                            System.arraycopy(this.keysBuffer, n4, this.keysBuffer, 0, n5);
                            if (this.valuesBuffer != null) {
                                System.arraycopy(this.valuesBuffer, n4, this.valuesBuffer, 0, n5);
                            }
                            n3 = n5;
                        }
                    }
                }
                else {
                    parent = ((CursorPos)parent).parent;
                    cloneable2 = Page.createLeaf(this, Arrays.copyOf(this.keysBuffer, appendCounter), (V[])((this.valuesBuffer == null) ? null : Arrays.copyOf(this.valuesBuffer, appendCounter)), 0);
                }
                intValueHolder.value = 0;
                Label_0810: {
                    if (cloneable2 != null) {
                        assert ((Page)cloneable2).map == this;
                        assert ((Page)cloneable2).getKeyCount() > 0;
                        Object o2 = ((Page<Object, V>)cloneable2).getKey(0);
                        final IntValueHolder intValueHolder2 = intValueHolder;
                        intValueHolder2.value += ((Page)cloneable2).getMemory();
                        while (o != null) {
                            final Page page = (Page)cloneable;
                            final Page<K, V> page2 = ((CursorPos)o).page;
                            final int index = ((CursorPos)o).index;
                            o = ((CursorPos)o).parent;
                            cloneable = page2.copy();
                            ((Page)cloneable).setChild(index, (Page)cloneable2);
                            ((Page)cloneable).insertNode(index, o2, page);
                            final int keyCount = ((Page)cloneable).getKeyCount();
                            final int n6 = keyCount - (((Page)cloneable).isLeaf() ? 1 : 2);
                            if (keyCount <= keysPerPage) {
                                if (((Page)cloneable).getMemory() < this.store.getMaxPageSize()) {
                                    break Label_0810;
                                }
                                if (n6 <= 0) {
                                    break Label_0810;
                                }
                            }
                            o2 = ((Page)cloneable).getKey(n6);
                            cloneable2 = ((Page)cloneable).split(n6);
                            final IntValueHolder intValueHolder3 = intValueHolder;
                            intValueHolder3.value += ((Page)cloneable).getMemory() + ((Page)cloneable2).getMemory();
                        }
                        if (((Page)cloneable).getKeyCount() == 0) {
                            cloneable = cloneable2;
                        }
                        else {
                            final Object[] keyStorage2 = ((Page)cloneable).createKeyStorage(1);
                            keyStorage2[0] = o2;
                            final Page.PageReference<Object, Object>[] refStorage = Page.createRefStorage(2);
                            refStorage[0] = new Page.PageReference<Object, Object>((Page<Object, Object>)cloneable);
                            refStorage[1] = new Page.PageReference<Object, Object>((Page<Object, Object>)cloneable2);
                            final IntValueHolder intValueHolder4 = intValueHolder;
                            intValueHolder4.value += ((Page)cloneable).getMemory();
                            cloneable = Page.createNode((MVMap<Object, Object>)this, keyStorage2, refStorage, ((Page)cloneable).getTotalCount() + ((Page)cloneable2).getTotalCount(), 0);
                        }
                    }
                }
                rootReference = rootReference.updatePageAndLockedStatus(replacePage((CursorPos<K, V>)o, (Page<K, V>)cloneable, intValueHolder), b2 || this.isPersistent(), n3);
                if (rootReference != null) {
                    lockedByCurrentThread = ((b2 || this.isPersistent()) ? 1 : 0);
                    if (this.isPersistent() && parent != null) {
                        this.store.registerUnsavedMemory(intValueHolder.value + ((CursorPos)parent).processRemovalInfo(version));
                    }
                    assert rootReference.getAppendCounter() <= n2;
                    break;
                }
                else {
                    rootReference = this.getRoot();
                }
            }
        }
        finally {
            if (lockedByCurrentThread != 0 && !b2) {
                rootReference = this.unlockRoot();
            }
        }
        return rootReference;
    }
    
    private static <K, V> Page<K, V> replacePage(CursorPos<K, V> parent, Page<K, V> copy, final IntValueHolder intValueHolder) {
        int n = copy.isSaved() ? 0 : copy.getMemory();
        while (parent != null) {
            final Page<K, V> page = parent.page;
            if (page.getKeyCount() > 0) {
                final Page page2 = copy;
                copy = page.copy();
                copy.setChild(parent.index, page2);
                n += copy.getMemory();
            }
            parent = parent.parent;
        }
        intValueHolder.value += n;
        return copy;
    }
    
    public void append(final K k, final V v) {
        if (this.singleWriter) {
            this.beforeWrite();
            final RootReference<K, V> lockRoot = this.lockRoot(this.getRoot(), 1);
            int n = lockRoot.getAppendCounter();
            try {
                if (n >= this.keysPerPage) {
                    n = this.flushAppendBuffer(lockRoot, false).getAppendCounter();
                    assert n < this.keysPerPage;
                }
                this.keysBuffer[n] = k;
                if (this.valuesBuffer != null) {
                    this.valuesBuffer[n] = v;
                }
                ++n;
            }
            finally {
                this.unlockRoot(n);
            }
        }
        else {
            this.put(k, v);
        }
    }
    
    public void trimLast() {
        if (this.singleWriter) {
            RootReference<K, V> rootReference = this.getRoot();
            int n = rootReference.getAppendCounter();
            boolean b = n == 0;
            if (!b) {
                rootReference = this.lockRoot(rootReference, 1);
                try {
                    n = rootReference.getAppendCounter();
                    b = (n == 0);
                    if (!b) {
                        --n;
                    }
                }
                finally {
                    this.unlockRoot(n);
                }
            }
            if (b) {
                final Page<K, V> page = rootReference.root.getAppendCursorPos((CursorPos<K, V>)null).page;
                assert page.isLeaf();
                assert page.getKeyCount() > 0;
                this.remove(page.getKey(page.getKeyCount() - 1));
            }
        }
        else {
            this.remove(this.lastKey());
        }
    }
    
    @Override
    public final String toString() {
        return this.asString(null);
    }
    
    public V operate(final K k, V selectValue, final DecisionMaker<? super V> decisionMaker) {
        final IntValueHolder intValueHolder = new IntValueHolder();
        int n = 0;
        while (true) {
            RootReference<K, V> rootReference = this.flushAndGetRoot();
            int lockedByCurrentThread = rootReference.isLockedByCurrentThread() ? 1 : 0;
            if (lockedByCurrentThread == 0) {
                if (n++ == 0) {
                    this.beforeWrite();
                }
                if (n > 3 || rootReference.isLocked()) {
                    rootReference = this.lockRoot(rootReference, n);
                    lockedByCurrentThread = 1;
                }
            }
            Cloneable cloneable = rootReference.root;
            final long version = rootReference.version;
            intValueHolder.value = 0;
            try {
                final CursorPos<K, V> traverseDown = CursorPos.traverseDown((Page<K, V>)cloneable, k);
                if (lockedByCurrentThread == 0 && rootReference != this.getRoot()) {
                    continue;
                }
                Page<K, V> page = traverseDown.page;
                int n2 = traverseDown.index;
                final CursorPos<K, V> cursorPos = traverseDown;
                CursorPos<K, V> cursorPos2 = traverseDown.parent;
                final Object o = (n2 < 0) ? null : page.getValue(n2);
                switch (decisionMaker.decide((V)o, selectValue, cursorPos)) {
                    case REPEAT: {
                        decisionMaker.reset();
                        continue;
                    }
                    case ABORT: {
                        if (lockedByCurrentThread == 0 && rootReference != this.getRoot()) {
                            decisionMaker.reset();
                            continue;
                        }
                        return (V)o;
                    }
                    case REMOVE: {
                        if (n2 >= 0) {
                            if (page.getTotalCount() == 1L && cursorPos2 != null) {
                                int keyCount;
                                do {
                                    page = cursorPos2.page;
                                    n2 = cursorPos2.index;
                                    cursorPos2 = cursorPos2.parent;
                                    keyCount = page.getKeyCount();
                                } while (keyCount == 0 && cursorPos2 != null);
                                if (keyCount <= 1) {
                                    if (keyCount != 1) {
                                        page = Page.createEmptyLeaf(this);
                                        break;
                                    }
                                    assert n2 <= 1;
                                    page = page.getChildPage(1 - n2);
                                    break;
                                }
                            }
                            page = page.copy();
                            page.remove(n2);
                            break;
                        }
                        if (lockedByCurrentThread == 0 && rootReference != this.getRoot()) {
                            decisionMaker.reset();
                            continue;
                        }
                        return null;
                    }
                    case PUT: {
                        selectValue = decisionMaker.selectValue(o, selectValue);
                        page = page.copy();
                        if (n2 < 0) {
                            page.insertLeaf(-n2 - 1, k, selectValue);
                            int keyCount2;
                            while ((keyCount2 = page.getKeyCount()) > this.store.getKeysPerPage() || (page.getMemory() > this.store.getMaxPageSize() && keyCount2 > (page.isLeaf() ? 1 : 2))) {
                                final long totalCount = page.getTotalCount();
                                final int n3 = keyCount2 >> 1;
                                final Object key = page.getKey(n3);
                                final Page split = page.split(n3);
                                final IntValueHolder intValueHolder2 = intValueHolder;
                                intValueHolder2.value += page.getMemory() + split.getMemory();
                                if (cursorPos2 == null) {
                                    final Object[] keyStorage = page.createKeyStorage(1);
                                    keyStorage[0] = key;
                                    final Page.PageReference<K, V>[] refStorage = Page.createRefStorage(2);
                                    refStorage[0] = new Page.PageReference<K, V>(page);
                                    refStorage[1] = new Page.PageReference<K, V>(split);
                                    page = Page.createNode(this, (K[])keyStorage, refStorage, totalCount, 0);
                                    break;
                                }
                                final Page page2 = page;
                                final Page<K, V> page3 = cursorPos2.page;
                                final int index = cursorPos2.index;
                                cursorPos2 = cursorPos2.parent;
                                page = page3.copy();
                                page.setChild(index, (Page<K, Object>)split);
                                page.insertNode(index, (K)key, (Page<K, Object>)page2);
                            }
                            break;
                        }
                        page.setValue(n2, selectValue);
                        break;
                    }
                }
                cloneable = replacePage((CursorPos<K, V>)cursorPos2, (Page<K, V>)page, intValueHolder);
                if (lockedByCurrentThread != 0 || rootReference.updateRootPage((Page<K, V>)cloneable, (long)n) != null) {
                    if (this.isPersistent()) {
                        this.store.registerUnsavedMemory(intValueHolder.value + cursorPos.processRemovalInfo(version));
                    }
                    return (V)o;
                }
                decisionMaker.reset();
            }
            finally {
                if (lockedByCurrentThread != 0) {
                    this.unlockRoot((Page<K, V>)cloneable);
                }
            }
        }
    }
    
    private RootReference<K, V> lockRoot(RootReference<K, V> root, int n) {
        RootReference<K, V> tryLock;
        while (true) {
            tryLock = this.tryLock(root, n++);
            if (tryLock != null) {
                break;
            }
            root = this.getRoot();
        }
        return tryLock;
    }
    
    protected RootReference<K, V> tryLock(final RootReference<K, V> detailMessage, final int n) {
        final RootReference tryLock = detailMessage.tryLock(n);
        if (tryLock != null) {
            return tryLock;
        }
        assert !detailMessage.isLockedByCurrentThread() : detailMessage;
        final RootReference<K, V> previous = (RootReference<K, V>)detailMessage.previous;
        int n2 = 1;
        if (previous != null) {
            final long n3 = detailMessage.updateAttemptCounter - previous.updateAttemptCounter;
            assert n3 >= 0L : n3;
            final long n4 = detailMessage.updateCounter - previous.updateCounter;
            assert n4 >= 0L : n4;
            assert n3 >= n4 : n3 + " >= " + n4;
            n2 += (int)((n3 + 1L) / (n4 + 1L));
        }
        if (n > 4) {
            if (n <= 12) {
                Thread.yield();
            }
            else {
                if (n <= 70 - 2 * n2) {
                    try {
                        Thread.sleep(n2);
                        return null;
                    }
                    catch (final InterruptedException cause) {
                        throw new RuntimeException(cause);
                    }
                }
                synchronized (this.lock) {
                    this.notificationRequested = true;
                    try {
                        this.lock.wait(5L);
                    }
                    catch (final InterruptedException ex) {}
                }
            }
        }
        return null;
    }
    
    private RootReference<K, V> unlockRoot() {
        return this.unlockRoot(null, -1);
    }
    
    protected RootReference<K, V> unlockRoot(final Page<K, V> page) {
        return this.unlockRoot(page, -1);
    }
    
    private void unlockRoot(final int n) {
        this.unlockRoot(null, n);
    }
    
    private RootReference<K, V> unlockRoot(final Page<K, V> page, final int n) {
        RootReference<K, V> updatePageAndLockedStatus;
        do {
            final RootReference<K, V> root = this.getRoot();
            assert root.isLockedByCurrentThread();
            updatePageAndLockedStatus = root.updatePageAndLockedStatus((page == null) ? root.root : page, false, (n == -1) ? root.getAppendCounter() : n);
        } while (updatePageAndLockedStatus == null);
        this.notifyWaiters();
        return updatePageAndLockedStatus;
    }
    
    private void notifyWaiters() {
        if (this.notificationRequested) {
            synchronized (this.lock) {
                this.notificationRequested = false;
                this.lock.notify();
            }
        }
    }
    
    final boolean isMemoryEstimationAllowed() {
        return this.avgKeySize != null || this.avgValSize != null;
    }
    
    final int evaluateMemoryForKeys(final K[] array, final int n) {
        if (this.avgKeySize == null) {
            return calculateMemory(this.keyType, array, n);
        }
        return MemoryEstimator.estimateMemory(this.avgKeySize, this.keyType, array, n);
    }
    
    final int evaluateMemoryForValues(final V[] array, final int n) {
        if (this.avgValSize == null) {
            return calculateMemory(this.valueType, array, n);
        }
        return MemoryEstimator.estimateMemory(this.avgValSize, this.valueType, array, n);
    }
    
    private static <T> int calculateMemory(final DataType<T> dataType, final T[] array, final int n) {
        int n2 = n * 8;
        for (int i = 0; i < n; ++i) {
            n2 += dataType.getMemory(array[i]);
        }
        return n2;
    }
    
    final int evaluateMemoryForKey(final K k) {
        if (this.avgKeySize == null) {
            return this.keyType.getMemory(k);
        }
        return MemoryEstimator.estimateMemory(this.avgKeySize, this.keyType, k);
    }
    
    final int evaluateMemoryForValue(final V v) {
        if (this.avgValSize == null) {
            return this.valueType.getMemory(v);
        }
        return MemoryEstimator.estimateMemory(this.avgValSize, this.valueType, v);
    }
    
    static int samplingPct(final AtomicLong atomicLong) {
        return MemoryEstimator.samplingPct(atomicLong);
    }
    
    public abstract static class BasicBuilder<M extends MVMap<K, V>, K, V> implements MapBuilder<M, K, V>
    {
        private DataType<K> keyType;
        private DataType<V> valueType;
        
        protected BasicBuilder() {
        }
        
        @Override
        public DataType<K> getKeyType() {
            return this.keyType;
        }
        
        @Override
        public DataType<V> getValueType() {
            return this.valueType;
        }
        
        @Override
        public void setKeyType(final DataType<? super K> keyType) {
            this.keyType = (DataType<K>)keyType;
        }
        
        @Override
        public void setValueType(final DataType<? super V> valueType) {
            this.valueType = (DataType<V>)valueType;
        }
        
        public BasicBuilder<M, K, V> keyType(final DataType<? super K> keyType) {
            this.setKeyType(keyType);
            return this;
        }
        
        public BasicBuilder<M, K, V> valueType(final DataType<? super V> valueType) {
            this.setValueType(valueType);
            return this;
        }
        
        @Override
        public M create(final MVStore mvStore, final Map<String, Object> map) {
            if (this.getKeyType() == null) {
                this.setKeyType(new ObjectDataType());
            }
            if (this.getValueType() == null) {
                this.setValueType(new ObjectDataType());
            }
            final DataType<K> keyType = this.getKeyType();
            final DataType<V> valueType = this.getValueType();
            map.put("store", mvStore);
            map.put("key", keyType);
            map.put("val", valueType);
            return this.create(map);
        }
        
        protected abstract M create(final Map<String, Object> p0);
    }
    
    public static class Builder<K, V> extends BasicBuilder<MVMap<K, V>, K, V>
    {
        private boolean singleWriter;
        
        @Override
        public Builder<K, V> keyType(final DataType<? super K> keyType) {
            this.setKeyType(keyType);
            return this;
        }
        
        @Override
        public Builder<K, V> valueType(final DataType<? super V> valueType) {
            this.setValueType(valueType);
            return this;
        }
        
        public Builder<K, V> singleWriter() {
            this.singleWriter = true;
            return this;
        }
        
        @Override
        protected MVMap<K, V> create(final Map<String, Object> map) {
            map.put("singleWriter", this.singleWriter);
            final Object value = map.get("type");
            if (value == null || value.equals("rtree")) {
                return new MVMap<K, V>(map, this.getKeyType(), this.getValueType());
            }
            throw new IllegalArgumentException("Incompatible map type");
        }
    }
    
    public enum Decision
    {
        ABORT, 
        REMOVE, 
        PUT, 
        REPEAT;
    }
    
    public abstract static class DecisionMaker<V>
    {
        public static final DecisionMaker<Object> DEFAULT;
        public static final DecisionMaker<Object> PUT;
        public static final DecisionMaker<Object> REMOVE;
        static final DecisionMaker<Object> IF_ABSENT;
        static final DecisionMaker<Object> IF_PRESENT;
        
        public Decision decide(final V v, final V v2, final CursorPos<?, ?> cursorPos) {
            return this.decide(v, v2);
        }
        
        public abstract Decision decide(final V p0, final V p1);
        
        public <T extends V> T selectValue(final T t, final T t2) {
            return t2;
        }
        
        public void reset() {
        }
        
        static {
            DEFAULT = new DecisionMaker<Object>() {
                @Override
                public Decision decide(final Object o, final Object o2) {
                    return (o2 == null) ? Decision.REMOVE : Decision.PUT;
                }
                
                @Override
                public String toString() {
                    return "default";
                }
            };
            PUT = new DecisionMaker<Object>() {
                @Override
                public Decision decide(final Object o, final Object o2) {
                    return Decision.PUT;
                }
                
                @Override
                public String toString() {
                    return "put";
                }
            };
            REMOVE = new DecisionMaker<Object>() {
                @Override
                public Decision decide(final Object o, final Object o2) {
                    return Decision.REMOVE;
                }
                
                @Override
                public String toString() {
                    return "remove";
                }
            };
            IF_ABSENT = new DecisionMaker<Object>() {
                @Override
                public Decision decide(final Object o, final Object o2) {
                    return (o == null) ? Decision.PUT : Decision.ABORT;
                }
                
                @Override
                public String toString() {
                    return "if_absent";
                }
            };
            IF_PRESENT = new DecisionMaker<Object>() {
                @Override
                public Decision decide(final Object o, final Object o2) {
                    return (o != null) ? Decision.PUT : Decision.ABORT;
                }
                
                @Override
                public String toString() {
                    return "if_present";
                }
            };
        }
    }
    
    private static final class EqualsDecisionMaker<V> extends DecisionMaker<V>
    {
        private final DataType<V> dataType;
        private final V expectedValue;
        private Decision decision;
        
        EqualsDecisionMaker(final DataType<V> dataType, final V expectedValue) {
            this.dataType = dataType;
            this.expectedValue = expectedValue;
        }
        
        @Override
        public Decision decide(final V v, final V v2) {
            assert this.decision == null;
            return this.decision = (MVMap.areValuesEqual(this.dataType, this.expectedValue, v) ? ((v2 == null) ? Decision.REMOVE : Decision.PUT) : Decision.ABORT);
        }
        
        @Override
        public void reset() {
            this.decision = null;
        }
        
        Decision getDecision() {
            return this.decision;
        }
        
        @Override
        public String toString() {
            return "equals_to " + this.expectedValue;
        }
    }
    
    private static final class RewriteDecisionMaker<V> extends DecisionMaker<V>
    {
        private final long pagePos;
        private Decision decision;
        
        RewriteDecisionMaker(final long pagePos) {
            this.pagePos = pagePos;
        }
        
        @Override
        public Decision decide(final V v, final V v2, CursorPos<?, ?> parent) {
            assert this.decision == null;
            this.decision = Decision.ABORT;
            if (!DataUtils.isLeafPosition(this.pagePos)) {
                while ((parent = parent.parent) != null) {
                    if (parent.page.getPos() == this.pagePos) {
                        this.decision = this.decide(v, v2);
                        break;
                    }
                }
            }
            else if (parent.page.getPos() == this.pagePos) {
                this.decision = this.decide(v, v2);
            }
            return this.decision;
        }
        
        @Override
        public Decision decide(final V v, final V v2) {
            return this.decision = ((v == null) ? Decision.ABORT : Decision.PUT);
        }
        
        @Override
        public <T extends V> T selectValue(final T t, final T t2) {
            return t;
        }
        
        @Override
        public void reset() {
            this.decision = null;
        }
        
        Decision getDecision() {
            return this.decision;
        }
        
        @Override
        public String toString() {
            return "rewrite";
        }
    }
    
    private static final class IntValueHolder
    {
        int value;
        
        IntValueHolder() {
        }
    }
    
    public interface MapBuilder<M extends MVMap<K, V>, K, V>
    {
        M create(final MVStore p0, final Map<String, Object> p1);
        
        DataType<K> getKeyType();
        
        DataType<V> getValueType();
        
        void setKeyType(final DataType<? super K> p0);
        
        void setValueType(final DataType<? super V> p0);
    }
}
