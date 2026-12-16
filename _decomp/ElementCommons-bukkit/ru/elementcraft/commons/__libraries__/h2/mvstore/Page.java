// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.compress.Compressor;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

public abstract class Page<K, V> implements Cloneable
{
    public final MVMap<K, V> map;
    private volatile long pos;
    public int pageNo;
    private int cachedCompare;
    private int memory;
    private int diskSpaceUsed;
    private K[] keys;
    private static final AtomicLongFieldUpdater<Page> posUpdater;
    static final int PAGE_MEMORY_CHILD = 24;
    private static final int PAGE_MEMORY = 81;
    static final int PAGE_NODE_MEMORY = 121;
    static final int PAGE_LEAF_MEMORY = 113;
    private static final int IN_MEMORY = Integer.MIN_VALUE;
    private static final PageReference[] SINGLE_EMPTY;
    
    Page(final MVMap<K, V> map) {
        this.pageNo = -1;
        this.map = map;
    }
    
    Page(final MVMap<K, V> mvMap, final Page<K, V> page) {
        this((MVMap<Object, V>)mvMap, page.keys);
        this.memory = page.memory;
    }
    
    Page(final MVMap<K, V> map, final K[] keys) {
        this.pageNo = -1;
        this.map = map;
        this.keys = keys;
    }
    
    static <K, V> Page<K, V> createEmptyLeaf(final MVMap<K, V> mvMap) {
        return createLeaf(mvMap, mvMap.getKeyType().createStorage(0), mvMap.getValueType().createStorage(0), 113);
    }
    
    static <K, V> Page<K, V> createEmptyNode(final MVMap<K, V> mvMap) {
        return createNode(mvMap, mvMap.getKeyType().createStorage(0), Page.SINGLE_EMPTY, 0L, 153);
    }
    
    public static <K, V> Page<K, V> createNode(final MVMap<K, V> mvMap, final K[] array, final PageReference<K, V>[] array2, final long n, final int n2) {
        assert array != null;
        final NonLeaf nonLeaf = new NonLeaf((MVMap<K, V>)mvMap, (K[])array, (PageReference<K, V>[])array2, n);
        nonLeaf.initMemoryAccount(n2);
        return nonLeaf;
    }
    
    static <K, V> Page<K, V> createLeaf(final MVMap<K, V> mvMap, final K[] array, final V[] array2, final int n) {
        assert array != null;
        final Leaf leaf = new Leaf((MVMap<K, V>)mvMap, (K[])array, (V[])array2);
        leaf.initMemoryAccount(n);
        return leaf;
    }
    
    private void initMemoryAccount(final int n) {
        if (!this.map.isPersistent()) {
            this.memory = Integer.MIN_VALUE;
        }
        else if (n == 0) {
            this.recalculateMemory();
        }
        else {
            this.addMemory(n);
            assert n == this.getMemory();
        }
    }
    
    static <K, V> V get(Page<K, V> childPage, final K k) {
        int binarySearch;
        while (true) {
            binarySearch = childPage.binarySearch(k);
            if (childPage.isLeaf()) {
                break;
            }
            if (binarySearch++ < 0) {
                binarySearch = -binarySearch;
            }
            childPage = childPage.getChildPage(binarySearch);
        }
        return (V)((binarySearch >= 0) ? childPage.getValue(binarySearch) : null);
    }
    
    static <K, V> Page<K, V> read(final ByteBuffer byteBuffer, final long pos, final MVMap<K, V> mvMap) {
        final Cloneable cloneable = ((DataUtils.getPageType(pos) & 0x1) == 0x0) ? new Leaf<Object, Object>(mvMap) : new NonLeaf<Object, Object>(mvMap);
        ((Page)cloneable).pos = pos;
        ((Page)cloneable).read(byteBuffer);
        return (Page<K, V>)cloneable;
    }
    
    public final int getMapId() {
        return this.map.getId();
    }
    
    abstract Page<K, V> copy(final MVMap<K, V> p0, final boolean p1);
    
    public K getKey(final int n) {
        return this.keys[n];
    }
    
    public abstract Page<K, V> getChildPage(final int p0);
    
    public abstract long getChildPagePos(final int p0);
    
    public abstract V getValue(final int p0);
    
    public final int getKeyCount() {
        return this.keys.length;
    }
    
    public final boolean isLeaf() {
        return this.getNodeType() == 0;
    }
    
    public abstract int getNodeType();
    
    public final long getPos() {
        return this.pos;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        this.dump(sb);
        return sb.toString();
    }
    
    protected void dump(final StringBuilder sb) {
        sb.append("id: ").append(System.identityHashCode(this)).append('\n');
        sb.append("pos: ").append(Long.toHexString(this.pos)).append('\n');
        if (this.isSaved()) {
            sb.append("chunk: ").append(Long.toHexString(DataUtils.getPageChunkId(this.pos))).append('\n');
        }
    }
    
    public final Page<K, V> copy() {
        final Page<K, V> clone = this.clone();
        clone.pos = 0L;
        return clone;
    }
    
    @Override
    protected final Page<K, V> clone() {
        Page page;
        try {
            page = (Page)super.clone();
        }
        catch (final CloneNotSupportedException cause) {
            throw new RuntimeException(cause);
        }
        return page;
    }
    
    int binarySearch(final K k) {
        final int binarySearch = this.map.getKeyType().binarySearch(k, this.keys, this.getKeyCount(), this.cachedCompare);
        this.cachedCompare = ((binarySearch < 0) ? (~binarySearch) : (binarySearch + 1));
        return binarySearch;
    }
    
    abstract Page<K, V> split(final int p0);
    
    final K[] splitKeys(final int n, final int n2) {
        assert n + n2 <= this.getKeyCount();
        final K[] keyStorage = this.createKeyStorage(n);
        final K[] keyStorage2 = this.createKeyStorage(n2);
        System.arraycopy(this.keys, 0, keyStorage, 0, n);
        System.arraycopy(this.keys, this.getKeyCount() - n2, keyStorage2, 0, n2);
        this.keys = keyStorage;
        return keyStorage2;
    }
    
    abstract void expand(final int p0, final K[] p1, final V[] p2);
    
    final void expandKeys(final int n, final K[] array) {
        final int keyCount = this.getKeyCount();
        final K[] keyStorage = this.createKeyStorage(keyCount + n);
        System.arraycopy(this.keys, 0, keyStorage, 0, keyCount);
        System.arraycopy(array, 0, keyStorage, keyCount, n);
        this.keys = keyStorage;
    }
    
    public abstract long getTotalCount();
    
    abstract long getCounts(final int p0);
    
    public abstract void setChild(final int p0, final Page<K, V> p1);
    
    public final void setKey(final int n, final K k) {
        this.keys = this.keys.clone();
        if (this.isPersistent()) {
            final K i = this.keys[n];
            if (!this.map.isMemoryEstimationAllowed() || i == null) {
                int evaluateMemoryForKey = this.map.evaluateMemoryForKey(k);
                if (i != null) {
                    evaluateMemoryForKey -= this.map.evaluateMemoryForKey(i);
                }
                this.addMemory(evaluateMemoryForKey);
            }
        }
        this.keys[n] = k;
    }
    
    public abstract V setValue(final int p0, final V p1);
    
    public abstract void insertLeaf(final int p0, final K p1, final V p2);
    
    public abstract void insertNode(final int p0, final K p1, final Page<K, V> p2);
    
    final void insertKey(final int i, final K k) {
        final int keyCount = this.getKeyCount();
        assert i <= keyCount : i + " > " + keyCount;
        final K[] keyStorage = this.createKeyStorage(keyCount + 1);
        DataUtils.copyWithGap(this.keys, keyStorage, keyCount, i);
        (this.keys = keyStorage)[i] = k;
        if (this.isPersistent()) {
            this.addMemory(8 + this.map.evaluateMemoryForKey(k));
        }
    }
    
    public void remove(int n) {
        final int keyCount = this.getKeyCount();
        if (n == keyCount) {
            --n;
        }
        if (this.isPersistent() && !this.map.isMemoryEstimationAllowed()) {
            this.addMemory(-8 - this.map.evaluateMemoryForKey(this.getKey(n)));
        }
        final K[] keyStorage = this.createKeyStorage(keyCount - 1);
        DataUtils.copyExcept(this.keys, keyStorage, keyCount, n);
        this.keys = keyStorage;
    }
    
    private void read(ByteBuffer allocate) {
        final int pageChunkId = DataUtils.getPageChunkId(this.pos);
        final int pageOffset = DataUtils.getPageOffset(this.pos);
        final int position = allocate.position();
        final int int1 = allocate.getInt();
        final int i = allocate.remaining() + 4;
        if (int1 > i || int1 < 4) {
            throw DataUtils.newMVStoreException(6, "File corrupted in chunk {0}, expected page length 4..{1}, got {2}", pageChunkId, i, int1);
        }
        final short short1 = allocate.getShort();
        final int j = DataUtils.getCheckValue(pageChunkId) ^ DataUtils.getCheckValue(pageOffset) ^ DataUtils.getCheckValue(int1);
        if (short1 != (short)j) {
            throw DataUtils.newMVStoreException(6, "File corrupted in chunk {0}, expected check value {1}, got {2}", pageChunkId, j, short1);
        }
        this.pageNo = DataUtils.readVarInt(allocate);
        if (this.pageNo < 0) {
            throw DataUtils.newMVStoreException(6, "File corrupted in chunk {0}, got negative page No {1}", pageChunkId, this.pageNo);
        }
        final int varInt = DataUtils.readVarInt(allocate);
        if (varInt != this.map.getId()) {
            throw DataUtils.newMVStoreException(6, "File corrupted in chunk {0}, expected map id {1}, got {2}", pageChunkId, this.map.getId(), varInt);
        }
        final int varInt2 = DataUtils.readVarInt(allocate);
        this.keys = this.createKeyStorage(varInt2);
        final byte value = allocate.get();
        if (this.isLeaf() != ((value & 0x1) == 0x0)) {
            throw DataUtils.newMVStoreException(6, "File corrupted in chunk {0}, expected node type {1}, got {2}", pageChunkId, this.isLeaf() ? "0" : "1", value);
        }
        allocate.limit();
        if (!this.isLeaf()) {
            this.readPayLoad(allocate);
        }
        if ((value & 0x2) != 0x0) {
            Compressor compressor;
            if ((value & 0x6) == 0x6) {
                compressor = this.map.getStore().getCompressorHigh();
            }
            else {
                compressor = this.map.getStore().getCompressorFast();
            }
            final int varInt3 = DataUtils.readVarInt(allocate);
            final int remaining = allocate.remaining();
            int n = 0;
            byte[] dst;
            if (allocate.hasArray()) {
                dst = allocate.array();
                n = allocate.arrayOffset() + allocate.position();
            }
            else {
                dst = Utils.newBytes(remaining);
                allocate.get(dst);
            }
            final int capacity = remaining + varInt3;
            allocate = ByteBuffer.allocate(capacity);
            compressor.expand(dst, n, remaining, allocate.array(), allocate.arrayOffset(), capacity);
        }
        this.map.getKeyType().read(allocate, this.keys, varInt2);
        if (this.isLeaf()) {
            this.readPayLoad(allocate);
        }
        this.diskSpaceUsed = int1;
        this.recalculateMemory();
    }
    
    protected abstract void readPayLoad(final ByteBuffer p0);
    
    public final boolean isSaved() {
        return DataUtils.isPageSaved(this.pos);
    }
    
    public final boolean isRemoved() {
        return DataUtils.isPageRemoved(this.pos);
    }
    
    private boolean markAsRemoved() {
        assert this.getTotalCount() > 0L : this;
        do {
            final long pos = this.pos;
            if (DataUtils.isPageSaved(pos)) {
                return false;
            }
            assert !DataUtils.isPageRemoved(pos);
        } while (!Page.posUpdater.compareAndSet(this, 0L, 1L));
        return true;
    }
    
    protected final int write(final Chunk chunk, final WriteBuffer writeBuffer, final List<Long> list) {
        this.pageNo = list.size();
        final int keyCount = this.getKeyCount();
        final int position = writeBuffer.position();
        writeBuffer.putInt(0).putShort((short)0).putVarInt(this.pageNo).putVarInt(this.map.getId()).putVarInt(keyCount);
        final int position2 = writeBuffer.position();
        final int n = this.isLeaf() ? 0 : 1;
        writeBuffer.put((byte)n);
        final int position3 = writeBuffer.position();
        this.writeChildren(writeBuffer, true);
        final int position4 = writeBuffer.position();
        this.map.getKeyType().write(writeBuffer, this.keys, keyCount);
        this.writeValues(writeBuffer);
        final MVStore store = this.map.getStore();
        final int n2 = writeBuffer.position() - position4;
        if (n2 > 16) {
            final int compressionLevel = store.getCompressionLevel();
            if (compressionLevel > 0) {
                Compressor compressor;
                int n3;
                if (compressionLevel == 1) {
                    compressor = store.getCompressorFast();
                    n3 = 2;
                }
                else {
                    compressor = store.getCompressorHigh();
                    n3 = 6;
                }
                final byte[] array = new byte[n2 * 2];
                final ByteBuffer buffer = writeBuffer.getBuffer();
                int n4 = 0;
                byte[] array2;
                if (buffer.hasArray()) {
                    array2 = buffer.array();
                    n4 = buffer.arrayOffset() + position4;
                }
                else {
                    array2 = Utils.newBytes(n2);
                    writeBuffer.position(position4).get(array2);
                }
                final int compress = compressor.compress(array2, n4, n2, array, 0);
                if (compress + DataUtils.getVarIntLen(n2 - compress) < n2) {
                    writeBuffer.position(position2).put((byte)(n | n3));
                    writeBuffer.position(position4).putVarInt(n2 - compress).put(array, 0, compress);
                }
            }
        }
        final int n5 = writeBuffer.position() - position;
        final long tocElement = DataUtils.getTocElement(this.getMapId(), position, writeBuffer.position() - position, n);
        list.add(tocElement);
        final int id = chunk.id;
        writeBuffer.putInt(position, n5).putShort(position + 4, (short)(DataUtils.getCheckValue(id) ^ DataUtils.getCheckValue(position) ^ DataUtils.getCheckValue(n5)));
        if (this.isSaved()) {
            throw DataUtils.newMVStoreException(3, "Page already stored", new Object[0]);
        }
        long pagePos;
        int n6;
        for (pagePos = DataUtils.getPagePos(id, tocElement), n6 = (this.isRemoved() ? 1 : 0); !Page.posUpdater.compareAndSet(this, n6, pagePos); n6 = (this.isRemoved() ? 1 : 0)) {}
        store.cachePage(this);
        if (n == 1) {
            store.cachePage(this);
        }
        final int pageMaxLength = DataUtils.getPageMaxLength(this.pos);
        final boolean singleWriter = this.map.isSingleWriter();
        chunk.accountForWrittenPage(pageMaxLength, singleWriter);
        if (n6 != 0) {
            store.accountForRemovedPage(pagePos, chunk.version + 1L, singleWriter, this.pageNo);
        }
        this.diskSpaceUsed = ((pageMaxLength != 2097152) ? pageMaxLength : n5);
        return position3;
    }
    
    protected abstract void writeValues(final WriteBuffer p0);
    
    protected abstract void writeChildren(final WriteBuffer p0, final boolean p1);
    
    abstract void writeUnsavedRecursive(final Chunk p0, final WriteBuffer p1, final List<Long> p2);
    
    abstract void releaseSavedPages();
    
    public abstract int getRawChildPageCount();
    
    protected final boolean isPersistent() {
        return this.memory != Integer.MIN_VALUE;
    }
    
    public final int getMemory() {
        if (this.isPersistent()) {
            return this.memory;
        }
        return 0;
    }
    
    public long getDiskSpaceUsed() {
        long n = 0L;
        if (this.isPersistent()) {
            n += this.diskSpaceUsed;
            if (!this.isLeaf()) {
                for (int i = 0; i < this.getRawChildPageCount(); ++i) {
                    if (this.getChildPagePos(i) != 0L) {
                        n += this.getChildPage(i).getDiskSpaceUsed();
                    }
                }
            }
        }
        return n;
    }
    
    final void addMemory(final int n) {
        this.memory += n;
        assert this.memory >= 0;
    }
    
    final void recalculateMemory() {
        assert this.isPersistent();
        this.memory = this.calculateMemory();
    }
    
    protected int calculateMemory() {
        return this.map.evaluateMemoryForKeys(this.keys, this.getKeyCount());
    }
    
    public boolean isComplete() {
        return true;
    }
    
    public void setComplete() {
    }
    
    public final int removePage(final long n) {
        if (this.isPersistent() && this.getTotalCount() > 0L) {
            final MVStore store = this.map.store;
            if (this.markAsRemoved()) {
                return -this.memory;
            }
            store.accountForRemovedPage(this.pos, n, this.map.isSingleWriter(), this.pageNo);
        }
        return 0;
    }
    
    public abstract CursorPos<K, V> getPrependCursorPos(final CursorPos<K, V> p0);
    
    public abstract CursorPos<K, V> getAppendCursorPos(final CursorPos<K, V> p0);
    
    public abstract int removeAllRecursive(final long p0);
    
    public final K[] createKeyStorage(final int n) {
        return this.map.getKeyType().createStorage(n);
    }
    
    final V[] createValueStorage(final int n) {
        return this.map.getValueType().createStorage(n);
    }
    
    public static <K, V> PageReference<K, V>[] createRefStorage(final int n) {
        return new PageReference[n];
    }
    
    static {
        posUpdater = AtomicLongFieldUpdater.newUpdater(Page.class, "pos");
        SINGLE_EMPTY = new PageReference[] { PageReference.EMPTY };
    }
    
    public static final class PageReference<K, V>
    {
        static final PageReference EMPTY;
        private long pos;
        private Page<K, V> page;
        final long count;
        
        public static <X, Y> PageReference<X, Y> empty() {
            return PageReference.EMPTY;
        }
        
        public PageReference(final Page<K, V> page) {
            this(page, page.getPos(), page.getTotalCount());
        }
        
        PageReference(final long n, final long n2) {
            this(null, n, n2);
            assert DataUtils.isPageSaved(n);
        }
        
        private PageReference(final Page<K, V> page, final long pos, final long count) {
            this.page = page;
            this.pos = pos;
            this.count = count;
        }
        
        public Page<K, V> getPage() {
            return this.page;
        }
        
        void clearPageReference() {
            if (this.page != null) {
                this.page.releaseSavedPages();
                assert !this.page.isComplete();
                if (this.page.isSaved()) {
                    assert this.pos == this.page.getPos();
                    assert this.count == this.page.getTotalCount() : this.count + " != " + this.page.getTotalCount();
                    this.page = null;
                }
            }
        }
        
        long getPos() {
            return this.pos;
        }
        
        void resetPos() {
            final Page<K, V> page = this.page;
            if (page != null && page.isSaved()) {
                this.pos = page.getPos();
                assert this.count == page.getTotalCount();
            }
        }
        
        @Override
        public String toString() {
            return "Cnt:" + this.count + ", pos:" + ((this.pos == 0L) ? "0" : (DataUtils.getPageChunkId(this.pos) + ((this.page == null) ? "" : ("/" + this.page.pageNo)) + "-" + DataUtils.getPageOffset(this.pos) + ":" + DataUtils.getPageMaxLength(this.pos))) + (((this.page == null) ? (DataUtils.getPageType(this.pos) == 0) : this.page.isLeaf()) ? " leaf" : " node") + ", page:{" + this.page + "}";
        }
        
        static {
            EMPTY = new PageReference(null, 0L, 0L);
        }
    }
    
    private static class NonLeaf<K, V> extends Page<K, V>
    {
        private PageReference<K, V>[] children;
        private long totalCount;
        static final /* synthetic */ boolean $assertionsDisabled;
        
        NonLeaf(final MVMap<K, V> mvMap) {
            super(mvMap);
        }
        
        NonLeaf(final MVMap<K, V> mvMap, final NonLeaf<K, V> nonLeaf, final PageReference<K, V>[] children, final long totalCount) {
            super(mvMap, nonLeaf);
            this.children = children;
            this.totalCount = totalCount;
        }
        
        NonLeaf(final MVMap<K, V> mvMap, final K[] array, final PageReference<K, V>[] children, final long totalCount) {
            super(mvMap, array);
            this.children = children;
            this.totalCount = totalCount;
        }
        
        @Override
        public int getNodeType() {
            return 1;
        }
        
        public Page<K, V> copy(final MVMap<K, V> mvMap, final boolean b) {
            return b ? new IncompleteNonLeaf<K, V>(mvMap, this) : new NonLeaf((MVMap<Object, Object>)mvMap, (NonLeaf<Object, Object>)this, (PageReference<Object, Object>[])this.children, this.totalCount);
        }
        
        @Override
        public Page<K, V> getChildPage(final int n) {
            final PageReference<K, V> pageReference = this.children[n];
            Page<K, V> page = pageReference.getPage();
            if (page == null) {
                page = this.map.readPage(pageReference.getPos());
                assert pageReference.getPos() == page.getPos();
                assert pageReference.count == page.getTotalCount();
            }
            return page;
        }
        
        @Override
        public long getChildPagePos(final int n) {
            return this.children[n].getPos();
        }
        
        @Override
        public V getValue(final int n) {
            throw new UnsupportedOperationException();
        }
        
        public Page<K, V> split(final int n) {
            assert !this.isSaved();
            final int n2 = this.getKeyCount() - n;
            final K[] splitKeys = this.splitKeys(n, n2 - 1);
            final PageReference<Object, Object>[] refStorage = Page.createRefStorage(n + 1);
            final PageReference<Object, Object>[] refStorage2 = Page.createRefStorage(n2);
            System.arraycopy(this.children, 0, refStorage, 0, n + 1);
            System.arraycopy(this.children, n + 1, refStorage2, 0, n2);
            this.children = (PageReference<K, V>[])refStorage;
            long totalCount = 0L;
            final PageReference<Object, Object>[] array = refStorage;
            for (int length = array.length, i = 0; i < length; ++i) {
                totalCount += array[i].count;
            }
            this.totalCount = totalCount;
            long n3 = 0L;
            final PageReference<Object, Object>[] array2 = refStorage2;
            for (int length2 = array2.length, j = 0; j < length2; ++j) {
                n3 += array2[j].count;
            }
            final Page<K, V> node = Page.createNode(this.map, splitKeys, (PageReference<K, V>[])refStorage2, n3, 0);
            if (this.isPersistent()) {
                this.recalculateMemory();
            }
            return node;
        }
        
        public void expand(final int n, final Object[] array, final Object[] array2) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public long getTotalCount() {
            assert this.totalCount == this.calculateTotalCount() : "Total count: " + this.totalCount + " != " + this.calculateTotalCount();
            return this.totalCount;
        }
        
        private long calculateTotalCount() {
            long n = 0L;
            for (int keyCount = this.getKeyCount(), i = 0; i <= keyCount; ++i) {
                n += this.children[i].count;
            }
            return n;
        }
        
        void recalculateTotalCount() {
            this.totalCount = this.calculateTotalCount();
        }
        
        @Override
        long getCounts(final int n) {
            return this.children[n].count;
        }
        
        @Override
        public void setChild(final int n, final Page<K, V> page) {
            assert page != null;
            final PageReference<K, V> pageReference = this.children[n];
            if (page != pageReference.getPage() || page.getPos() != pageReference.getPos()) {
                this.totalCount += page.getTotalCount() - pageReference.count;
                (this.children = this.children.clone())[n] = new PageReference<K, V>(page);
            }
        }
        
        @Override
        public V setValue(final int n, final V v) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void insertLeaf(final int n, final K k, final V v) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void insertNode(final int n, final K k, final Page<K, V> page) {
            final int rawChildPageCount = this.getRawChildPageCount();
            this.insertKey(n, k);
            final PageReference<Object, Object>[] refStorage = (PageReference<Object, Object>[])Page.createRefStorage(rawChildPageCount + 1);
            DataUtils.copyWithGap(this.children, refStorage, rawChildPageCount, n);
            (this.children = (PageReference<K, V>[])refStorage)[n] = new PageReference<K, V>(page);
            this.totalCount += page.getTotalCount();
            if (this.isPersistent()) {
                this.addMemory(32);
            }
        }
        
        @Override
        public void remove(final int n) {
            final int rawChildPageCount = this.getRawChildPageCount();
            super.remove(n);
            if (this.isPersistent()) {
                if (this.map.isMemoryEstimationAllowed()) {
                    this.addMemory(-this.getMemory() / rawChildPageCount);
                }
                else {
                    this.addMemory(-32);
                }
            }
            this.totalCount -= this.children[n].count;
            final PageReference<Object, Object>[] refStorage = (PageReference<Object, Object>[])Page.createRefStorage(rawChildPageCount - 1);
            DataUtils.copyExcept(this.children, refStorage, rawChildPageCount, n);
            this.children = (PageReference<K, V>[])refStorage;
        }
        
        @Override
        public int removeAllRecursive(final long n) {
            int removePage = this.removePage(n);
            if (this.isPersistent()) {
                for (int i = 0; i < this.map.getChildPageCount(this); ++i) {
                    final PageReference<K, V> pageReference = this.children[i];
                    final Page page = pageReference.getPage();
                    if (page != null) {
                        removePage += page.removeAllRecursive(n);
                    }
                    else {
                        final long pos = pageReference.getPos();
                        assert DataUtils.isPageSaved(pos);
                        if (DataUtils.isLeafPosition(pos)) {
                            this.map.store.accountForRemovedPage(pos, n, this.map.isSingleWriter(), -1);
                        }
                        else {
                            removePage += this.map.readPage(pos).removeAllRecursive(n);
                        }
                    }
                }
            }
            return removePage;
        }
        
        @Override
        public CursorPos<K, V> getPrependCursorPos(final CursorPos<K, V> cursorPos) {
            return this.getChildPage(0).getPrependCursorPos(new CursorPos<K, V>(this, 0, cursorPos));
        }
        
        @Override
        public CursorPos<K, V> getAppendCursorPos(final CursorPos<K, V> cursorPos) {
            final int keyCount = this.getKeyCount();
            return this.getChildPage(keyCount).getAppendCursorPos(new CursorPos<K, V>((Page<Object, Object>)this, keyCount, (CursorPos<Object, Object>)cursorPos));
        }
        
        @Override
        protected void readPayLoad(final ByteBuffer byteBuffer) {
            final int keyCount = this.getKeyCount();
            this.children = (PageReference<K, V>[])Page.createRefStorage(keyCount + 1);
            final long[] array = new long[keyCount + 1];
            for (int i = 0; i <= keyCount; ++i) {
                array[i] = byteBuffer.getLong();
            }
            long totalCount = 0L;
            for (int j = 0; j <= keyCount; ++j) {
                final long varLong = DataUtils.readVarLong(byteBuffer);
                final long n = array[j];
                Label_0106: {
                    if (!NonLeaf.$assertionsDisabled) {
                        if (n == 0L) {
                            if (varLong == 0L) {
                                break Label_0106;
                            }
                        }
                        else if (varLong >= 0L) {
                            break Label_0106;
                        }
                        throw new AssertionError();
                    }
                }
                totalCount += varLong;
                this.children[j] = (PageReference<K, V>)((n == 0L) ? PageReference.empty() : new PageReference<Object, Object>(n, varLong));
            }
            this.totalCount = totalCount;
        }
        
        @Override
        protected void writeValues(final WriteBuffer writeBuffer) {
        }
        
        @Override
        protected void writeChildren(final WriteBuffer writeBuffer, final boolean b) {
            final int keyCount = this.getKeyCount();
            for (int i = 0; i <= keyCount; ++i) {
                writeBuffer.putLong(this.children[i].getPos());
            }
            if (b) {
                for (int j = 0; j <= keyCount; ++j) {
                    writeBuffer.putVarLong(this.children[j].count);
                }
            }
        }
        
        @Override
        void writeUnsavedRecursive(final Chunk chunk, final WriteBuffer writeBuffer, final List<Long> list) {
            if (!this.isSaved()) {
                final int write = this.write(chunk, writeBuffer, list);
                this.writeChildrenRecursive(chunk, writeBuffer, list);
                final int position = writeBuffer.position();
                writeBuffer.position(write);
                this.writeChildren(writeBuffer, false);
                writeBuffer.position(position);
            }
        }
        
        void writeChildrenRecursive(final Chunk chunk, final WriteBuffer writeBuffer, final List<Long> list) {
            for (int rawChildPageCount = this.getRawChildPageCount(), i = 0; i < rawChildPageCount; ++i) {
                final PageReference<K, V> pageReference = this.children[i];
                final Page<K, V> page = pageReference.getPage();
                if (page != null) {
                    page.writeUnsavedRecursive(chunk, writeBuffer, list);
                    pageReference.resetPos();
                }
            }
        }
        
        @Override
        void releaseSavedPages() {
            for (int rawChildPageCount = this.getRawChildPageCount(), i = 0; i < rawChildPageCount; ++i) {
                this.children[i].clearPageReference();
            }
        }
        
        @Override
        public int getRawChildPageCount() {
            return this.getKeyCount() + 1;
        }
        
        @Override
        protected int calculateMemory() {
            return super.calculateMemory() + 121 + this.getRawChildPageCount() * 32;
        }
        
        public void dump(final StringBuilder sb) {
            super.dump(sb);
            for (int keyCount = this.getKeyCount(), i = 0; i <= keyCount; ++i) {
                if (i > 0) {
                    sb.append(" ");
                }
                sb.append("[").append(Long.toHexString(this.children[i].getPos())).append("]");
                if (i < keyCount) {
                    sb.append(" ").append(this.getKey(i));
                }
            }
        }
    }
    
    private static class IncompleteNonLeaf<K, V> extends NonLeaf<K, V>
    {
        private boolean complete;
        
        IncompleteNonLeaf(final MVMap<K, V> mvMap, final NonLeaf<K, V> nonLeaf) {
            super((MVMap<Object, Object>)mvMap, (NonLeaf<Object, Object>)nonLeaf, constructEmptyPageRefs(nonLeaf.getRawChildPageCount()), nonLeaf.getTotalCount());
        }
        
        private static <K, V> PageReference<K, V>[] constructEmptyPageRefs(final int n) {
            final PageReference<Object, Object>[] refStorage = Page.createRefStorage(n);
            Arrays.fill(refStorage, PageReference.empty());
            return (PageReference<K, V>[])refStorage;
        }
        
        @Override
        void writeUnsavedRecursive(final Chunk chunk, final WriteBuffer writeBuffer, final List<Long> list) {
            if (this.complete) {
                super.writeUnsavedRecursive(chunk, writeBuffer, list);
            }
            else if (!this.isSaved()) {
                this.writeChildrenRecursive(chunk, writeBuffer, list);
            }
        }
        
        @Override
        public boolean isComplete() {
            return this.complete;
        }
        
        @Override
        public void setComplete() {
            this.recalculateTotalCount();
            this.complete = true;
        }
        
        @Override
        public void dump(final StringBuilder sb) {
            super.dump(sb);
            sb.append(", complete:").append(this.complete);
        }
    }
    
    private static class Leaf<K, V> extends Page<K, V>
    {
        private V[] values;
        
        Leaf(final MVMap<K, V> mvMap) {
            super(mvMap);
        }
        
        private Leaf(final MVMap<K, V> mvMap, final Leaf<K, V> leaf) {
            super(mvMap, leaf);
            this.values = leaf.values;
        }
        
        Leaf(final MVMap<K, V> mvMap, final K[] array, final V[] values) {
            super(mvMap, array);
            this.values = values;
        }
        
        @Override
        public int getNodeType() {
            return 0;
        }
        
        public Page<K, V> copy(final MVMap<K, V> mvMap, final boolean b) {
            return new Leaf((MVMap<Object, Object>)mvMap, (Leaf<Object, Object>)this);
        }
        
        @Override
        public Page<K, V> getChildPage(final int n) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public long getChildPagePos(final int n) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public V getValue(final int n) {
            return (this.values == null) ? null : this.values[n];
        }
        
        public Page<K, V> split(final int n) {
            assert !this.isSaved();
            final int n2 = this.getKeyCount() - n;
            final K[] splitKeys = this.splitKeys(n, n2);
            final V[] valueStorage = this.createValueStorage(n2);
            if (this.values != null) {
                final V[] valueStorage2 = this.createValueStorage(n);
                System.arraycopy(this.values, 0, valueStorage2, 0, n);
                System.arraycopy(this.values, n, valueStorage, 0, n2);
                this.values = valueStorage2;
            }
            final Page<K, V> leaf = Page.createLeaf(this.map, splitKeys, valueStorage, 0);
            if (this.isPersistent()) {
                this.recalculateMemory();
            }
            return leaf;
        }
        
        public void expand(final int n, final K[] array, final V[] array2) {
            final int keyCount = this.getKeyCount();
            this.expandKeys(n, array);
            if (this.values != null) {
                final V[] valueStorage = this.createValueStorage(keyCount + n);
                System.arraycopy(this.values, 0, valueStorage, 0, keyCount);
                System.arraycopy(array2, 0, valueStorage, keyCount, n);
                this.values = valueStorage;
            }
            if (this.isPersistent()) {
                this.recalculateMemory();
            }
        }
        
        @Override
        public long getTotalCount() {
            return this.getKeyCount();
        }
        
        @Override
        long getCounts(final int n) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setChild(final int n, final Page<K, V> page) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public V setValue(final int n, final V v) {
            this.values = this.values.clone();
            final Object setValueInternal = this.setValueInternal(n, v);
            if (this.isPersistent() && !this.map.isMemoryEstimationAllowed()) {
                this.addMemory(this.map.evaluateMemoryForValue(v) - this.map.evaluateMemoryForValue((V)setValueInternal));
            }
            return (V)setValueInternal;
        }
        
        private V setValueInternal(final int n, final V v) {
            final V v2 = this.values[n];
            this.values[n] = v;
            return v2;
        }
        
        @Override
        public void insertLeaf(final int n, final K k, final V v) {
            final int keyCount = this.getKeyCount();
            this.insertKey(n, k);
            if (this.values != null) {
                final V[] valueStorage = this.createValueStorage(keyCount + 1);
                DataUtils.copyWithGap(this.values, valueStorage, keyCount, n);
                this.values = valueStorage;
                this.setValueInternal(n, v);
                if (this.isPersistent()) {
                    this.addMemory(8 + this.map.evaluateMemoryForValue(v));
                }
            }
        }
        
        @Override
        public void insertNode(final int n, final K k, final Page<K, V> page) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void remove(final int n) {
            final int keyCount = this.getKeyCount();
            super.remove(n);
            if (this.values != null) {
                if (this.isPersistent()) {
                    if (this.map.isMemoryEstimationAllowed()) {
                        this.addMemory(-this.getMemory() / keyCount);
                    }
                    else {
                        this.addMemory(-8 - this.map.evaluateMemoryForValue(this.getValue(n)));
                    }
                }
                final V[] valueStorage = this.createValueStorage(keyCount - 1);
                DataUtils.copyExcept(this.values, valueStorage, keyCount, n);
                this.values = valueStorage;
            }
        }
        
        @Override
        public int removeAllRecursive(final long n) {
            return this.removePage(n);
        }
        
        @Override
        public CursorPos<K, V> getPrependCursorPos(final CursorPos<K, V> cursorPos) {
            return new CursorPos<K, V>(this, -1, cursorPos);
        }
        
        @Override
        public CursorPos<K, V> getAppendCursorPos(final CursorPos<K, V> cursorPos) {
            return new CursorPos<K, V>(this, ~this.getKeyCount(), cursorPos);
        }
        
        @Override
        protected void readPayLoad(final ByteBuffer byteBuffer) {
            this.values = this.createValueStorage(this.getKeyCount());
            this.map.getValueType().read(byteBuffer, this.values, this.getKeyCount());
        }
        
        @Override
        protected void writeValues(final WriteBuffer writeBuffer) {
            this.map.getValueType().write(writeBuffer, this.values, this.getKeyCount());
        }
        
        @Override
        protected void writeChildren(final WriteBuffer writeBuffer, final boolean b) {
        }
        
        @Override
        void writeUnsavedRecursive(final Chunk chunk, final WriteBuffer writeBuffer, final List<Long> list) {
            if (!this.isSaved()) {
                this.write(chunk, writeBuffer, list);
            }
        }
        
        @Override
        void releaseSavedPages() {
        }
        
        @Override
        public int getRawChildPageCount() {
            return 0;
        }
        
        @Override
        protected int calculateMemory() {
            return super.calculateMemory() + 113 + ((this.values == null) ? 0 : this.map.evaluateMemoryForValues(this.values, this.getKeyCount()));
        }
        
        public void dump(final StringBuilder sb) {
            super.dump(sb);
            for (int keyCount = this.getKeyCount(), i = 0; i < keyCount; ++i) {
                if (i > 0) {
                    sb.append(" ");
                }
                sb.append(this.getKey(i));
                if (this.values != null) {
                    sb.append(':');
                    sb.append(this.getValue(i));
                }
            }
        }
    }
}
