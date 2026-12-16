// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.h2.compress.CompressDeflate;
import ru.elementcraft.commons.__libraries__.h2.compress.CompressLZF;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.util.List;
import java.util.BitSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.Collection;
import java.util.ArrayList;
import java.nio.charset.StandardCharsets;
import java.nio.ByteBuffer;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.StringDataType;
import java.util.LinkedList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.ArrayDeque;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.Map;
import java.util.function.LongConsumer;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.h2.compress.Compressor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.HashMap;
import java.util.Deque;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.h2.mvstore.cache.CacheLongKeyLIRS;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

public class MVStore implements AutoCloseable
{
    private static final String HDR_H = "H";
    private static final String HDR_BLOCK_SIZE = "blockSize";
    private static final String HDR_FORMAT = "format";
    private static final String HDR_CREATED = "created";
    private static final String HDR_FORMAT_READ = "formatRead";
    private static final String HDR_CHUNK = "chunk";
    private static final String HDR_BLOCK = "block";
    private static final String HDR_VERSION = "version";
    private static final String HDR_CLEAN = "clean";
    private static final String HDR_FLETCHER = "fletcher";
    public static final String META_ID_KEY = "meta.id";
    static final int BLOCK_SIZE = 4096;
    private static final int FORMAT_WRITE_MIN = 2;
    private static final int FORMAT_WRITE_MAX = 2;
    private static final int FORMAT_READ_MIN = 2;
    private static final int FORMAT_READ_MAX = 2;
    private static final int STATE_OPEN = 0;
    private static final int STATE_STOPPING = 1;
    private static final int STATE_CLOSING = 2;
    private static final int STATE_CLOSED = 3;
    private static final int PIPE_LENGTH = 1;
    private final ReentrantLock storeLock;
    private final ReentrantLock serializationLock;
    private final ReentrantLock saveChunkLock;
    private final AtomicReference<BackgroundWriterThread> backgroundWriterThread;
    private ThreadPoolExecutor serializationExecutor;
    private ThreadPoolExecutor bufferSaveExecutor;
    private volatile boolean reuseSpace;
    private volatile int state;
    private final FileStore fileStore;
    private final boolean fileStoreShallBeClosed;
    private final int pageSplitSize;
    private final int keysPerPage;
    private final CacheLongKeyLIRS<Page<?, ?>> cache;
    private final CacheLongKeyLIRS<long[]> chunksToC;
    private volatile Chunk lastChunk;
    private final ConcurrentHashMap<Integer, Chunk> chunks;
    private final Queue<RemovedPageInfo> removedPages;
    private final Deque<Chunk> deadChunks;
    private long updateCounter;
    private long updateAttemptCounter;
    private final MVMap<String, String> layout;
    private final MVMap<String, String> meta;
    private final ConcurrentHashMap<Integer, MVMap<?, ?>> maps;
    private final HashMap<String, Object> storeHeader;
    private final Queue<WriteBuffer> writeBufferPool;
    private final AtomicInteger lastMapId;
    private int lastChunkId;
    private int versionsToKeep;
    private final int compressionLevel;
    private Compressor compressorFast;
    private Compressor compressorHigh;
    private final boolean recoveryMode;
    public final Thread.UncaughtExceptionHandler backgroundExceptionHandler;
    private volatile long currentVersion;
    private final AtomicLong oldestVersionToKeep;
    private final Deque<TxCounter> versions;
    private volatile TxCounter currentTxCounter;
    private int unsavedMemory;
    private final int autoCommitMemory;
    private volatile boolean saveNeeded;
    private long creationTime;
    private int retentionTime;
    private long lastCommitTime;
    private volatile long currentStoreVersion;
    private volatile boolean metaChanged;
    private int autoCommitDelay;
    private final int autoCompactFillRate;
    private long autoCompactLastFileOpCount;
    private volatile MVStoreException panicException;
    private long lastTimeAbsolute;
    private long leafCount;
    private long nonLeafCount;
    private volatile LongConsumer oldestVersionTracker;
    
    MVStore(final Map<String, Object> map) {
        this.storeLock = new ReentrantLock(true);
        this.serializationLock = new ReentrantLock(true);
        this.saveChunkLock = new ReentrantLock(true);
        this.backgroundWriterThread = new AtomicReference<BackgroundWriterThread>();
        this.reuseSpace = true;
        this.chunks = new ConcurrentHashMap<Integer, Chunk>();
        this.removedPages = new PriorityBlockingQueue<RemovedPageInfo>();
        this.deadChunks = new ArrayDeque<Chunk>();
        this.updateCounter = 0L;
        this.updateAttemptCounter = 0L;
        this.maps = new ConcurrentHashMap<Integer, MVMap<?, ?>>();
        this.storeHeader = new HashMap<String, Object>();
        this.writeBufferPool = new ArrayBlockingQueue<WriteBuffer>(2);
        this.lastMapId = new AtomicInteger();
        this.versionsToKeep = 5;
        this.oldestVersionToKeep = new AtomicLong();
        this.versions = new LinkedList<TxCounter>();
        this.currentTxCounter = new TxCounter(this.currentVersion);
        this.currentStoreVersion = -1L;
        this.recoveryMode = map.containsKey("recoveryMode");
        this.compressionLevel = DataUtils.getConfigParam(map, "compress", 0);
        final String s = map.get("fileName");
        FileStore fileStore = map.get("fileStore");
        boolean b = false;
        if (fileStore == null) {
            if (s != null) {
                fileStore = new FileStore();
                b = true;
            }
            this.fileStoreShallBeClosed = true;
        }
        else {
            if (s != null) {
                throw new IllegalArgumentException("fileName && fileStore");
            }
            final Boolean b2 = map.get("fileStoreIsAdopted");
            this.fileStoreShallBeClosed = (b2 != null && b2);
        }
        this.fileStore = fileStore;
        int n = 48;
        CacheLongKeyLIRS.Config config = null;
        CacheLongKeyLIRS.Config config2 = null;
        if (this.fileStore != null) {
            final int configParam = DataUtils.getConfigParam(map, "cacheSize", 16);
            if (configParam > 0) {
                config = new CacheLongKeyLIRS.Config();
                config.maxMemory = configParam * 1024L * 1024L;
                final Integer value = map.get("cacheConcurrency");
                if (value != null) {
                    config.segmentCount = value;
                }
            }
            config2 = new CacheLongKeyLIRS.Config();
            config2.maxMemory = 1048576L;
            n = 16384;
        }
        if (config != null) {
            this.cache = new CacheLongKeyLIRS<Page<?, ?>>(config);
        }
        else {
            this.cache = null;
        }
        this.chunksToC = ((config2 == null) ? null : new CacheLongKeyLIRS<long[]>(config2));
        int configParam2 = DataUtils.getConfigParam(map, "pageSplitSize", n);
        if (this.cache != null && configParam2 > this.cache.getMaxItemSize()) {
            configParam2 = (int)this.cache.getMaxItemSize();
        }
        this.pageSplitSize = configParam2;
        this.keysPerPage = DataUtils.getConfigParam(map, "keysPerPage", 48);
        this.backgroundExceptionHandler = map.get("backgroundExceptionHandler");
        this.layout = new MVMap<String, String>(this, 0, StringDataType.INSTANCE, StringDataType.INSTANCE);
        if (this.fileStore != null) {
            this.retentionTime = this.fileStore.getDefaultRetentionTime();
            this.autoCommitMemory = DataUtils.getConfigParam(map, "autoCommitBufferSize", Math.max(1, Math.min(19, Utils.scaleForAvailableMemory(64))) * 1024) * 1024;
            this.autoCompactFillRate = DataUtils.getConfigParam(map, "autoCompactFillRate", 90);
            final char[] a = map.remove("encryptionKey");
            this.storeLock.lock();
            try {
                this.saveChunkLock.lock();
                try {
                    if (b) {
                        this.fileStore.open(s, map.containsKey("readOnly"), a);
                    }
                    if (this.fileStore.size() == 0L) {
                        this.creationTime = this.getTimeAbsolute();
                        this.storeHeader.put("H", 2);
                        this.storeHeader.put("blockSize", 4096);
                        this.storeHeader.put("format", 2);
                        this.storeHeader.put("created", this.creationTime);
                        this.setLastChunk(null);
                        this.writeStoreHeader();
                    }
                    else {
                        this.readStoreHeader();
                    }
                }
                finally {
                    this.saveChunkLock.unlock();
                }
            }
            catch (final MVStoreException ex) {
                this.panic(ex);
            }
            finally {
                if (a != null) {
                    Arrays.fill(a, '\0');
                }
                this.unlockAndCheckPanicCondition();
            }
            this.lastCommitTime = this.getTimeSinceCreation();
            this.meta = this.openMetaMap();
            this.scrubLayoutMap();
            this.scrubMetaMap();
            this.setAutoCommitDelay(DataUtils.getConfigParam(map, "autoCommitDelay", 1000));
        }
        else {
            this.autoCommitMemory = 0;
            this.autoCompactFillRate = 0;
            this.meta = this.openMetaMap();
        }
        this.onVersionChange(this.currentVersion);
    }
    
    private MVMap<String, String> openMetaMap() {
        final String s = this.layout.get("meta.id");
        int i;
        if (s == null) {
            i = this.lastMapId.incrementAndGet();
            this.layout.put("meta.id", Integer.toHexString(i));
        }
        else {
            i = DataUtils.parseHexInt(s);
        }
        final MVMap mvMap = new MVMap(this, i, (DataType<Object>)StringDataType.INSTANCE, (DataType<Object>)StringDataType.INSTANCE);
        mvMap.setRootPos(this.getRootPos(mvMap.getId()), this.currentVersion - 1L);
        return (MVMap<String, String>)mvMap;
    }
    
    private void scrubLayoutMap() {
        final HashSet set = new HashSet();
        for (final String prefix : new String[] { "name.", "map." }) {
            final Iterator<String> keyIterator = this.layout.keyIterator(prefix);
            while (keyIterator.hasNext()) {
                final String s = keyIterator.next();
                if (!s.startsWith(prefix)) {
                    break;
                }
                this.meta.putIfAbsent(s, this.layout.get(s));
                this.markMetaChanged();
                set.add(s);
            }
        }
        final Iterator<String> keyIterator2 = this.layout.keyIterator("root.");
        while (keyIterator2.hasNext()) {
            final String s2 = keyIterator2.next();
            if (!s2.startsWith("root.")) {
                break;
            }
            final String substring = s2.substring(s2.lastIndexOf(46) + 1);
            if (this.meta.containsKey("map." + substring) || DataUtils.parseHexInt(substring) == this.meta.getId()) {
                continue;
            }
            set.add(s2);
        }
        final Iterator iterator = set.iterator();
        while (iterator.hasNext()) {
            this.layout.remove(iterator.next());
        }
    }
    
    private void scrubMetaMap() {
        final HashSet set = new HashSet();
        final Iterator<String> keyIterator = this.meta.keyIterator("name.");
        while (keyIterator.hasNext()) {
            final String s = keyIterator.next();
            if (!s.startsWith("name.")) {
                break;
            }
            if (s.substring("name.".length()).equals(this.getMapName(DataUtils.parseHexInt(this.meta.get(s))))) {
                continue;
            }
            set.add(s);
        }
        final Iterator iterator = set.iterator();
        while (iterator.hasNext()) {
            this.meta.remove(iterator.next());
            this.markMetaChanged();
        }
        final Iterator<String> keyIterator2 = this.meta.keyIterator("map.");
        while (keyIterator2.hasNext()) {
            final String s2 = keyIterator2.next();
            if (!s2.startsWith("map.")) {
                break;
            }
            final String mapName = DataUtils.getMapName(this.meta.get(s2));
            final String substring = s2.substring("map.".length());
            final int hexInt = DataUtils.parseHexInt(substring);
            if (hexInt > this.lastMapId.get()) {
                this.lastMapId.set(hexInt);
            }
            if (substring.equals(this.meta.get("name." + mapName))) {
                continue;
            }
            this.meta.put("name." + mapName, substring);
            this.markMetaChanged();
        }
    }
    
    private void unlockAndCheckPanicCondition() {
        this.storeLock.unlock();
        if (this.getPanicException() != null) {
            this.closeImmediately();
        }
    }
    
    public void panic(final MVStoreException panicException) {
        if (this.isOpen()) {
            this.handleException(panicException);
            this.panicException = panicException;
        }
        throw panicException;
    }
    
    public MVStoreException getPanicException() {
        return this.panicException;
    }
    
    public static MVStore open(final String value) {
        final HashMap hashMap = new HashMap();
        hashMap.put("fileName", value);
        return new MVStore(hashMap);
    }
    
    public <K, V> MVMap<K, V> openMap(final String s) {
        return this.openMap(s, (MVMap.MapBuilder<MVMap<K, V>, Object, Object>)new MVMap.Builder());
    }
    
    public <M extends MVMap<K, V>, K, V> M openMap(final String str, final MVMap.MapBuilder<M, K, V> mapBuilder) {
        final int mapId = this.getMapId(str);
        if (mapId >= 0) {
            ConcurrentMap<K, V> concurrentMap = (ConcurrentMap<K, V>)this.getMap(mapId);
            if (concurrentMap == null) {
                concurrentMap = (ConcurrentMap<K, V>)this.openMap(mapId, mapBuilder);
            }
            assert !(!((MVMap)concurrentMap).getKeyType().getClass().equals(mapBuilder.getKeyType().getClass()));
            assert !(!((MVMap<K, Object>)concurrentMap).getValueType().getClass().equals(mapBuilder.getValueType().getClass()));
            return (M)concurrentMap;
        }
        else {
            final HashMap hashMap = new HashMap();
            final int incrementAndGet = this.lastMapId.incrementAndGet();
            assert this.getMap(incrementAndGet) == null;
            hashMap.put("id", incrementAndGet);
            hashMap.put("createVersion", this.currentVersion);
            MVMap<K, V> create = mapBuilder.create(this, hashMap);
            final String hexString = Integer.toHexString(incrementAndGet);
            this.meta.put(MVMap.getMapKey(incrementAndGet), create.asString(str));
            if (this.meta.putIfAbsent("name." + str, hexString) != null) {
                this.meta.remove(MVMap.getMapKey(incrementAndGet));
                return (M)this.openMap(str, (MVMap.MapBuilder<MVMap, Object, Object>)mapBuilder);
            }
            create.setRootPos(0L, this.currentVersion - 1L);
            this.markMetaChanged();
            final MVMap<?, ?> mvMap = this.maps.putIfAbsent(incrementAndGet, create);
            if (mvMap != null) {
                create = (MVMap<K, V>)mvMap;
            }
            return (M)create;
        }
    }
    
    public <M extends MVMap<K, V>, K, V> M openMap(final int i, final MVMap.MapBuilder<M, K, V> mapBuilder) {
        ConcurrentMap<K, V> value;
        while ((value = (ConcurrentMap<K, V>)this.getMap(i)) == null) {
            final String s = this.meta.get(MVMap.getMapKey(i));
            DataUtils.checkArgument(s != null, "Missing map with id {0}", i);
            final HashMap hashMap = new HashMap<String, Object>(DataUtils.parseMap(s));
            hashMap.put("id", i);
            value = (ConcurrentMap<K, V>)mapBuilder.create(this, (Map<String, Object>)hashMap);
            ((MVMap)value).setRootPos(this.getRootPos(i), this.currentVersion - 1L);
            if (this.maps.putIfAbsent(i, (MVMap<?, ?>)value) == null) {
                break;
            }
        }
        return (M)value;
    }
    
    public <K, V> MVMap<K, V> getMap(final int i) {
        this.checkOpen();
        return (MVMap)this.maps.get(i);
    }
    
    public Set<String> getMapNames() {
        final HashSet set = new HashSet();
        this.checkOpen();
        final Iterator<String> keyIterator = this.meta.keyIterator("name.");
        while (keyIterator.hasNext()) {
            final String s = keyIterator.next();
            if (!s.startsWith("name.")) {
                break;
            }
            set.add(s.substring("name.".length()));
        }
        return set;
    }
    
    public MVMap<String, String> getLayoutMap() {
        this.checkOpen();
        return this.layout;
    }
    
    public MVMap<String, String> getMetaMap() {
        this.checkOpen();
        return this.meta;
    }
    
    private MVMap<String, String> getLayoutMap(final long l) {
        final Chunk chunkForVersion = this.getChunkForVersion(l);
        DataUtils.checkArgument(chunkForVersion != null, "Unknown version {0}", l);
        return this.layout.openReadOnly(this.readChunkHeader(chunkForVersion.block).layoutRootPos, l);
    }
    
    private Chunk getChunkForVersion(final long n) {
        Chunk chunk = null;
        for (final Chunk chunk2 : this.chunks.values()) {
            if (chunk2.version <= n && (chunk == null || chunk2.id > chunk.id)) {
                chunk = chunk2;
            }
        }
        return chunk;
    }
    
    public boolean hasMap(final String str) {
        return this.meta.containsKey("name." + str);
    }
    
    public boolean hasData(final String s) {
        return this.hasMap(s) && this.getRootPos(this.getMapId(s)) != 0L;
    }
    
    private void markMetaChanged() {
        this.metaChanged = true;
    }
    
    private void readStoreHeader() {
        Chunk lastChunk = null;
        int n = 1;
        boolean b = false;
        final ByteBuffer fully = this.fileStore.readFully(0L, 8192);
        final byte[] dst = new byte[4096];
        for (int i = 0; i <= 4096; i += 4096) {
            fully.get(dst);
            try {
                final HashMap<String, String> checksummedMap = DataUtils.parseChecksummedMap(dst);
                if (checksummedMap == null) {
                    n = 0;
                }
                else {
                    final long hexLong = DataUtils.readHexLong(checksummedMap, "version", 0L);
                    n = ((n != 0 && (lastChunk == null || hexLong == lastChunk.version)) ? 1 : 0);
                    if (lastChunk == null || hexLong > lastChunk.version) {
                        b = true;
                        this.storeHeader.putAll(checksummedMap);
                        this.creationTime = DataUtils.readHexLong(checksummedMap, "created", 0L);
                        final Chunk chunkHeaderAndFooter = this.readChunkHeaderAndFooter(DataUtils.readHexLong(checksummedMap, "block", 2L), DataUtils.readHexInt(checksummedMap, "chunk", 0));
                        if (chunkHeaderAndFooter != null) {
                            lastChunk = chunkHeaderAndFooter;
                        }
                    }
                }
            }
            catch (final Exception ex) {
                n = 0;
            }
        }
        if (!b) {
            throw DataUtils.newMVStoreException(6, "Store header is corrupt: {0}", this.fileStore);
        }
        final int hexInt = DataUtils.readHexInt(this.storeHeader, "blockSize", 4096);
        if (hexInt != 4096) {
            throw DataUtils.newMVStoreException(5, "Block size {0} is currently not supported", hexInt);
        }
        final long hexLong2 = DataUtils.readHexLong(this.storeHeader, "format", 1L);
        if (!this.fileStore.isReadOnly()) {
            if (hexLong2 > 2L) {
                throw this.getUnsupportedWriteFormatException(hexLong2, 2, "The write format {0} is larger than the supported format {1}");
            }
            if (hexLong2 < 2L) {
                throw this.getUnsupportedWriteFormatException(hexLong2, 2, "The write format {0} is smaller than the supported format {1}");
            }
        }
        final long hexLong3 = DataUtils.readHexLong(this.storeHeader, "formatRead", hexLong2);
        if (hexLong3 > 2L) {
            throw DataUtils.newMVStoreException(5, "The read format {0} is larger than the supported format {1}", hexLong3, 2);
        }
        if (hexLong3 < 2L) {
            throw DataUtils.newMVStoreException(5, "The read format {0} is smaller than the supported format {1}", hexLong3, 2);
        }
        int n2 = (n != 0 && lastChunk != null && !this.recoveryMode) ? 1 : 0;
        if (n2 != 0) {
            n2 = ((DataUtils.readHexInt(this.storeHeader, "clean", 0) != 0) ? 1 : 0);
        }
        this.chunks.clear();
        final long currentTimeMillis = System.currentTimeMillis();
        if (1970 + (int)(currentTimeMillis / 31557600000L) < 2014) {
            this.creationTime = currentTimeMillis - this.fileStore.getDefaultRetentionTime();
        }
        else if (currentTimeMillis < this.creationTime) {
            this.creationTime = currentTimeMillis;
            this.storeHeader.put("created", this.creationTime);
        }
        long block = this.fileStore.size() / 4096L;
        final Comparator c = (chunk5, chunk6) -> {
            Long.compare(chunk6.version, chunk5.version);
            int compare = 0;
            if (compare == 0) {
                compare = Long.compare(chunk5.block, chunk6.block);
            }
            return compare;
        };
        final HashMap hashMap = new HashMap();
        if (n2 == 0) {
            final Chunk discoverChunk = this.discoverChunk(block);
            if (discoverChunk != null) {
                block = discoverChunk.block;
                hashMap.put(block, discoverChunk);
                if (lastChunk == null || discoverChunk.version > lastChunk.version) {
                    lastChunk = discoverChunk;
                }
            }
            if (lastChunk != null) {
                while (true) {
                    hashMap.put(lastChunk.block, lastChunk);
                    if (lastChunk.next == 0L) {
                        break;
                    }
                    if (lastChunk.next >= block) {
                        break;
                    }
                    final Chunk chunkHeaderAndFooter2 = this.readChunkHeaderAndFooter(lastChunk.next, lastChunk.id + 1);
                    if (chunkHeaderAndFooter2 == null) {
                        break;
                    }
                    if (chunkHeaderAndFooter2.version <= lastChunk.version) {
                        break;
                    }
                    lastChunk = chunkHeaderAndFooter2;
                }
            }
        }
        if (n2 != 0) {
            final PriorityQueue priorityQueue = new PriorityQueue(20, Collections.reverseOrder((Comparator<Object>)c));
            try {
                this.setLastChunk(lastChunk);
                final Cursor<String, String> cursor = this.layout.cursor("chunk.");
                while (cursor.hasNext() && cursor.next().startsWith("chunk.")) {
                    final Chunk fromString = Chunk.fromString(cursor.getValue());
                    assert fromString.version <= this.currentVersion;
                    this.chunks.putIfAbsent(fromString.id, fromString);
                    priorityQueue.offer((Object)fromString);
                    if (priorityQueue.size() != 20) {
                        continue;
                    }
                    priorityQueue.poll();
                }
                Chunk chunk;
                while (n2 != 0 && (chunk = (Chunk)priorityQueue.poll()) != null) {
                    final Chunk chunkHeaderAndFooter3 = this.readChunkHeaderAndFooter(chunk.block, chunk.id);
                    n2 = ((chunkHeaderAndFooter3 != null) ? 1 : 0);
                    if (n2 != 0) {
                        hashMap.put(chunkHeaderAndFooter3.block, chunkHeaderAndFooter3);
                    }
                }
            }
            catch (final MVStoreException ex2) {
                n2 = 0;
            }
        }
        if (n2 == 0) {
            boolean lastChunkWithCompleteValidChunkSet = false;
            if (!this.recoveryMode) {
                final Chunk[] a = (Chunk[])hashMap.values().toArray(new Chunk[0]);
                Arrays.sort(a, c);
                final HashMap<Integer, Chunk> hashMap2 = new HashMap<Integer, Chunk>();
                for (final Chunk chunk2 : a) {
                    hashMap2.put(chunk2.id, chunk2);
                }
                lastChunkWithCompleteValidChunkSet = this.findLastChunkWithCompleteValidChunkSet(a, hashMap, hashMap2, false);
            }
            if (!lastChunkWithCompleteValidChunkSet) {
                long block2 = block;
                Chunk discoverChunk2;
                while ((discoverChunk2 = this.discoverChunk(block2)) != null) {
                    block2 = discoverChunk2.block;
                    hashMap.put(block2, discoverChunk2);
                }
                final Chunk[] a2 = (Chunk[])hashMap.values().toArray(new Chunk[0]);
                Arrays.sort(a2, c);
                final HashMap<Integer, Chunk> hashMap3 = new HashMap<Integer, Chunk>();
                for (final Chunk chunk3 : a2) {
                    hashMap3.put(chunk3.id, chunk3);
                }
                if (!this.findLastChunkWithCompleteValidChunkSet(a2, hashMap, hashMap3, true) && this.lastChunk != null) {
                    throw DataUtils.newMVStoreException(6, "File is corrupted - unable to recover a valid set of chunks", new Object[0]);
                }
            }
        }
        this.fileStore.clear();
        for (final Chunk chunk4 : this.chunks.values()) {
            if (chunk4.isSaved()) {
                this.fileStore.markUsed(chunk4.block * 4096L, chunk4.len * 4096);
            }
            if (!chunk4.isLive()) {
                this.deadChunks.offer(chunk4);
            }
        }
        assert this.validateFileLength("on open");
    }
    
    private MVStoreException getUnsupportedWriteFormatException(long hexLong, final int i, String string) {
        hexLong = DataUtils.readHexLong(this.storeHeader, "formatRead", hexLong);
        if (hexLong >= 2L && hexLong <= 2L) {
            string += ", and the file was not opened in read-only mode";
        }
        return DataUtils.newMVStoreException(5, string, hexLong, i);
    }
    
    private boolean findLastChunkWithCompleteValidChunkSet(final Chunk[] array, final Map<Long, Chunk> map, final Map<Integer, Chunk> map2, final boolean b) {
        for (final Chunk lastChunk : array) {
            boolean b2 = true;
            try {
                this.setLastChunk(lastChunk);
                final Cursor<String, String> cursor = this.layout.cursor("chunk.");
                while (cursor.hasNext() && cursor.next().startsWith("chunk.")) {
                    Chunk fromString = Chunk.fromString(cursor.getValue());
                    assert fromString.version <= this.currentVersion;
                    final Chunk chunk = this.chunks.putIfAbsent(fromString.id, fromString);
                    if (chunk != null) {
                        fromString = chunk;
                    }
                    assert this.chunks.get(fromString.id) == fromString;
                    final Chunk chunk2;
                    if ((chunk2 = map.get(fromString.block)) == null || chunk2.id != fromString.id) {
                        final Chunk chunk3;
                        if ((chunk3 = map2.get(fromString.id)) != null) {
                            fromString.block = chunk3.block;
                        }
                        else if (fromString.isLive() && (b || this.readChunkHeaderAndFooter(fromString.block, fromString.id) == null)) {
                            b2 = false;
                            break;
                        }
                    }
                    if (fromString.isLive()) {
                        continue;
                    }
                    fromString.block = Long.MAX_VALUE;
                    fromString.len = Integer.MAX_VALUE;
                    if (fromString.unused == 0L) {
                        fromString.unused = this.creationTime;
                    }
                    if (fromString.unusedAtVersion != 0L) {
                        continue;
                    }
                    fromString.unusedAtVersion = -1L;
                }
            }
            catch (final Exception ex) {
                b2 = false;
            }
            if (b2) {
                return true;
            }
        }
        return false;
    }
    
    void adoptMetaFrom(final MVStore mvStore) {
        this.currentVersion = mvStore.currentVersion;
        this.lastMapId.set(mvStore.lastMapId.get());
    }
    
    private void setLastChunk(final Chunk chunk) {
        this.chunks.clear();
        this.lastChunk = chunk;
        this.lastChunkId = 0;
        this.currentVersion = this.lastChunkVersion();
        long layoutRootPos = 0L;
        int mapId = 0;
        if (chunk != null) {
            this.lastChunkId = chunk.id;
            this.currentVersion = chunk.version;
            layoutRootPos = chunk.layoutRootPos;
            mapId = chunk.mapId;
            this.chunks.put(chunk.id, chunk);
        }
        this.lastMapId.set(mapId);
        this.layout.setRootPos(layoutRootPos, this.currentVersion - 1L);
    }
    
    private Chunk discoverChunk(long n) {
        long block = Long.MAX_VALUE;
        Chunk chunk = null;
        while (n != block) {
            if (n == 2L) {
                return null;
            }
            final Chunk chunkFooter = this.readChunkFooter(n);
            if (chunkFooter != null) {
                block = Long.MAX_VALUE;
                final Chunk chunkHeaderOptionally = this.readChunkHeaderOptionally(chunkFooter.block, chunkFooter.id);
                if (chunkHeaderOptionally != null) {
                    chunk = chunkHeaderOptionally;
                    block = chunkHeaderOptionally.block;
                }
            }
            if (--n <= block || this.readChunkHeaderOptionally(n) == null) {
                continue;
            }
            block = Long.MAX_VALUE;
        }
        return chunk;
    }
    
    private Chunk readChunkHeaderAndFooter(final long n, final int n2) {
        final Chunk chunkHeaderOptionally = this.readChunkHeaderOptionally(n, n2);
        if (chunkHeaderOptionally != null) {
            final Chunk chunkFooter = this.readChunkFooter(n + chunkHeaderOptionally.len);
            if (chunkFooter == null || chunkFooter.id != n2 || chunkFooter.block != chunkHeaderOptionally.block) {
                return null;
            }
        }
        return chunkHeaderOptionally;
    }
    
    private Chunk readChunkFooter(final long n) {
        try {
            final long n2 = n * 4096L - 128L;
            if (n2 < 0L) {
                return null;
            }
            final ByteBuffer fully = this.fileStore.readFully(n2, 128);
            final byte[] dst = new byte[128];
            fully.get(dst);
            final HashMap<String, String> checksummedMap = DataUtils.parseChecksummedMap(dst);
            if (checksummedMap != null) {
                return new Chunk(checksummedMap);
            }
        }
        catch (final Exception ex) {}
        return null;
    }
    
    private void writeStoreHeader() {
        final Chunk lastChunk = this.lastChunk;
        if (lastChunk != null) {
            this.storeHeader.put("block", lastChunk.block);
            this.storeHeader.put("chunk", lastChunk.id);
            this.storeHeader.put("version", lastChunk.version);
        }
        final StringBuilder sb = new StringBuilder(112);
        DataUtils.appendMap(sb, this.storeHeader);
        final byte[] bytes = sb.toString().getBytes(StandardCharsets.ISO_8859_1);
        DataUtils.appendMap(sb, "fletcher", DataUtils.getFletcher32(bytes, 0, bytes.length));
        sb.append('\n');
        final byte[] bytes2 = sb.toString().getBytes(StandardCharsets.ISO_8859_1);
        final ByteBuffer allocate = ByteBuffer.allocate(8192);
        allocate.put(bytes2);
        allocate.position();
        allocate.put(bytes2);
        allocate.rewind();
        this.write(0L, allocate);
    }
    
    private void write(final long n, final ByteBuffer byteBuffer) {
        try {
            this.fileStore.writeFully(n, byteBuffer);
        }
        catch (final MVStoreException ex) {
            this.panic(ex);
        }
    }
    
    @Override
    public void close() {
        this.closeStore(true, 0);
    }
    
    public void close(final int n) {
        this.closeStore(true, n);
    }
    
    public void closeImmediately() {
        try {
            this.closeStore(false, 0);
        }
        catch (final Throwable t) {
            this.handleException(t);
        }
    }
    
    private void closeStore(final boolean b, final int n) {
        while (!this.isClosed()) {
            this.stopBackgroundThread(b);
            this.setOldestVersionTracker(null);
            this.storeLock.lock();
            try {
                if (this.state != 0) {
                    continue;
                }
                this.state = 1;
                try {
                    try {
                        if (b && this.fileStore != null && !this.fileStore.isReadOnly()) {
                            for (final MVMap mvMap : this.maps.values()) {
                                if (mvMap.isClosed()) {
                                    this.deregisterMapRoot(mvMap.getId());
                                }
                            }
                            this.setRetentionTime(0);
                            this.commit();
                            if (n > 0) {
                                this.compactFile(n);
                            }
                            else if (n < 0) {
                                this.doMaintenance(this.autoCompactFillRate);
                            }
                            this.saveChunkLock.lock();
                            try {
                                this.shrinkFileIfPossible(0);
                                this.storeHeader.put("clean", 1);
                                this.writeStoreHeader();
                                this.sync();
                                assert this.validateFileLength("on close");
                            }
                            finally {
                                this.saveChunkLock.unlock();
                            }
                        }
                        this.state = 2;
                        this.clearCaches();
                        final Iterator iterator2 = new ArrayList(this.maps.values()).iterator();
                        while (iterator2.hasNext()) {
                            ((MVMap)iterator2.next()).close();
                        }
                        this.chunks.clear();
                        this.maps.clear();
                    }
                    finally {
                        if (this.fileStore != null && this.fileStoreShallBeClosed) {
                            this.fileStore.close();
                        }
                    }
                }
                finally {
                    this.state = 3;
                }
            }
            finally {
                this.storeLock.unlock();
            }
        }
    }
    
    private Chunk getChunk(final long n) {
        final int pageChunkId = DataUtils.getPageChunkId(n);
        Chunk fromString = this.chunks.get(pageChunkId);
        if (fromString == null) {
            this.checkOpen();
            final String s = this.layout.get(Chunk.getMetaKey(pageChunkId));
            if (s == null) {
                throw DataUtils.newMVStoreException(9, "Chunk {0} not found", pageChunkId);
            }
            fromString = Chunk.fromString(s);
            if (!fromString.isSaved()) {
                throw DataUtils.newMVStoreException(6, "Chunk {0} is invalid", pageChunkId);
            }
            this.chunks.put(fromString.id, fromString);
        }
        return fromString;
    }
    
    private void setWriteVersion(final long writeVersion) {
        final Iterator<MVMap<?, ?>> iterator = this.maps.values().iterator();
        while (iterator.hasNext()) {
            final MVMap mvMap = iterator.next();
            assert mvMap != this.layout && mvMap != this.meta;
            if (mvMap.setWriteVersion(writeVersion) != null) {
                continue;
            }
            iterator.remove();
        }
        this.meta.setWriteVersion(writeVersion);
        this.layout.setWriteVersion(writeVersion);
        this.onVersionChange(writeVersion);
    }
    
    public long tryCommit() {
        return this.tryCommit(p0 -> true);
    }
    
    private long tryCommit(final Predicate<MVStore> predicate) {
        if ((!this.storeLock.isHeldByCurrentThread() || this.currentStoreVersion < 0L) && this.storeLock.tryLock()) {
            try {
                if (predicate.test(this)) {
                    this.store(false);
                }
            }
            finally {
                this.unlockAndCheckPanicCondition();
            }
        }
        return this.currentVersion;
    }
    
    public long commit() {
        return this.commit(p0 -> true);
    }
    
    private long commit(final Predicate<MVStore> predicate) {
        if (!this.storeLock.isHeldByCurrentThread() || this.currentStoreVersion < 0L) {
            this.storeLock.lock();
            try {
                if (predicate.test(this)) {
                    this.store(true);
                }
            }
            finally {
                this.unlockAndCheckPanicCondition();
            }
        }
        return this.currentVersion;
    }
    
    private void store(final boolean b) {
        assert this.storeLock.isHeldByCurrentThread();
        assert !this.saveChunkLock.isHeldByCurrentThread();
        if (this.isOpenOrStopping() && this.hasUnsavedChanges()) {
            this.dropUnusedChunks();
            try {
                this.currentStoreVersion = this.currentVersion;
                if (this.fileStore == null) {
                    this.setWriteVersion(++this.currentVersion);
                    this.metaChanged = false;
                }
                else {
                    if (this.fileStore.isReadOnly()) {
                        throw DataUtils.newMVStoreException(2, "This store is read-only", new Object[0]);
                    }
                    this.storeNow(b, 0L, () -> this.reuseSpace ? 0L : this.getAfterLastBlock());
                }
            }
            finally {
                this.currentStoreVersion = -1L;
            }
        }
    }
    
    private void storeNow(final boolean b, final long n, final Supplier<Long> supplier) {
        try {
            this.lastCommitTime = this.getTimeSinceCreation();
            final int unsavedMemory = this.unsavedMemory;
            this.collectChangedMapRoots(++this.currentVersion);
            assert this.storeLock.isHeldByCurrentThread();
            submitOrRun(this.serializationExecutor, () -> this.serializeAndStore(b2, n2, supplier2, list, this.lastCommitTime, n3), b);
            this.saveNeeded = false;
            this.unsavedMemory = Math.max(0, this.unsavedMemory - unsavedMemory);
        }
        catch (final MVStoreException ex) {
            this.panic(ex);
        }
        catch (final Throwable t) {
            this.panic(DataUtils.newMVStoreException(3, "{0}", t.toString(), t));
        }
    }
    
    private static void submitOrRun(final ThreadPoolExecutor threadPoolExecutor, final Runnable task, final boolean b) throws ExecutionException {
        if (threadPoolExecutor != null) {
            try {
                final Future<?> submit = threadPoolExecutor.submit(task);
                if (!b) {
                    if (threadPoolExecutor.getQueue().size() <= 1) {
                        return;
                    }
                }
                try {
                    submit.get();
                }
                catch (final InterruptedException ex) {}
                return;
            }
            catch (final RejectedExecutionException ex2) {
                assert threadPoolExecutor.isShutdown();
                Utils.shutdownExecutor(threadPoolExecutor);
            }
        }
        task.run();
    }
    
    private ArrayList<Page<?, ?>> collectChangedMapRoots(final long n) {
        final long n2 = n - 2L;
        final ArrayList list = new ArrayList();
        final Iterator<MVMap<?, ?>> iterator = this.maps.values().iterator();
        while (iterator.hasNext()) {
            final MVMap mvMap = iterator.next();
            final RootReference setWriteVersion = mvMap.setWriteVersion(n);
            if (setWriteVersion == null) {
                iterator.remove();
            }
            else {
                if (mvMap.getCreateVersion() >= n || mvMap.isVolatile() || !mvMap.hasChangesSince(n2)) {
                    continue;
                }
                assert setWriteVersion.version <= n : setWriteVersion.version + " > " + n;
                final Page<K, V> root = setWriteVersion.root;
                if (root.isSaved() && !root.isLeaf()) {
                    continue;
                }
                list.add(root);
            }
        }
        final RootReference<String, String> setWriteVersion2 = this.meta.setWriteVersion(n);
        if (this.meta.hasChangesSince(n2) || this.metaChanged) {
            assert setWriteVersion2 != null && setWriteVersion2.version <= n : (setWriteVersion2 == null) ? "null" : (setWriteVersion2.version + " > " + n);
            final Page<String, String> root2 = setWriteVersion2.root;
            if (!root2.isSaved() || root2.isLeaf()) {
                list.add(root2);
            }
        }
        return list;
    }
    
    private void serializeAndStore(final boolean b, final long n, final Supplier<Long> supplier, final ArrayList<Page<?, ?>> list, final long n2, final long n3) {
        this.serializationLock.lock();
        try {
            final Chunk chunk = this.createChunk(n2, n3);
            this.chunks.put(chunk.id, chunk);
            this.serializeToBuffer(this.getWriteBuffer(), list, chunk, n, supplier);
            submitOrRun(this.bufferSaveExecutor, () -> this.storeBuffer(chunk2, writeBuffer, list2), b);
        }
        catch (final MVStoreException ex) {
            this.panic(ex);
        }
        catch (final Throwable t) {
            this.panic(DataUtils.newMVStoreException(3, "{0}", t.toString(), t));
        }
        finally {
            this.serializationLock.unlock();
        }
    }
    
    private Chunk createChunk(long max, final long n) {
        final int lastChunkId = this.lastChunkId;
        if (lastChunkId != 0) {
            final int i = lastChunkId & 0x3FFFFFF;
            final Chunk chunk = this.chunks.get(i);
            assert chunk != null;
            assert chunk.isSaved();
            assert chunk.version + 1L == n : chunk.version + " " + n;
            this.layout.put(Chunk.getMetaKey(i), chunk.asString());
            max = Math.max(chunk.time, max);
        }
        int j;
        while (true) {
            j = (++this.lastChunkId & 0x3FFFFFF);
            final Chunk chunk2 = this.chunks.get(j);
            if (chunk2 == null) {
                break;
            }
            if (chunk2.isSaved()) {
                continue;
            }
            this.panic(DataUtils.newMVStoreException(3, "Last block {0} not stored, possibly due to out-of-memory", chunk2));
        }
        final Chunk chunk3 = new Chunk(j);
        chunk3.pageCount = 0;
        chunk3.pageCountLive = 0;
        chunk3.maxLen = 0L;
        chunk3.maxLenLive = 0L;
        chunk3.layoutRootPos = Long.MAX_VALUE;
        chunk3.block = Long.MAX_VALUE;
        chunk3.len = Integer.MAX_VALUE;
        chunk3.time = max;
        chunk3.version = n;
        chunk3.next = Long.MAX_VALUE;
        chunk3.occupancy = new BitSet();
        return chunk3;
    }
    
    private void serializeToBuffer(final WriteBuffer writeBuffer, final ArrayList<Page<?, ?>> list, final Chunk chunk, final long n, final Supplier<Long> supplier) {
        chunk.writeChunkHeader(writeBuffer, 0);
        final int n2 = writeBuffer.position() + 44;
        writeBuffer.position(n2);
        final long version = chunk.version;
        final ArrayList list2 = new ArrayList();
        for (final Page page : list) {
            final String mapRootKey = MVMap.getMapRootKey(page.getMapId());
            if (page.getTotalCount() == 0L) {
                this.layout.remove(mapRootKey);
            }
            else {
                page.writeUnsavedRecursive(chunk, writeBuffer, list2);
                this.layout.put(mapRootKey, Long.toHexString(page.getPos()));
            }
        }
        this.acceptChunkOccupancyChanges(chunk.time, version);
        final RootReference<String, String> setWriteVersion = this.layout.setWriteVersion(version);
        assert setWriteVersion != null;
        assert setWriteVersion.version == version : setWriteVersion.version + " != " + version;
        this.metaChanged = false;
        this.acceptChunkOccupancyChanges(chunk.time, version);
        this.onVersionChange(version);
        final Page<String, String> root = setWriteVersion.root;
        root.writeUnsavedRecursive(chunk, writeBuffer, list2);
        chunk.layoutRootPos = root.getPos();
        list.add(root);
        chunk.mapId = this.lastMapId.get();
        chunk.tocPos = writeBuffer.position();
        final long[] array = new long[list2.size()];
        int n3 = 0;
        for (final long longValue : list2) {
            writeBuffer.putLong(array[n3++] = longValue);
            if (DataUtils.isLeafPosition(longValue)) {
                ++this.leafCount;
            }
            else {
                ++this.nonLeafCount;
            }
        }
        this.chunksToC.put(chunk.id, array);
        writeBuffer.limit(MathUtils.roundUpInt(writeBuffer.position() + 128, 4096));
        this.saveChunkLock.lock();
        try {
            final Long n4 = supplier.get();
            final long allocate = this.fileStore.allocate(writeBuffer.limit(), n, n4);
            chunk.len = writeBuffer.limit() / 4096;
            chunk.block = allocate / 4096L;
            assert this.validateFileLength(chunk.asString());
            if (n > 0L || n4 == n) {
                chunk.next = this.fileStore.predictAllocation(chunk.len, 0L, 0L);
            }
            else {
                chunk.next = 0L;
            }
            assert chunk.pageCountLive == chunk.pageCount : chunk;
            assert chunk.occupancy.cardinality() == 0 : chunk;
            writeBuffer.position(0);
            assert chunk.pageCountLive == chunk.pageCount : chunk;
            assert chunk.occupancy.cardinality() == 0 : chunk;
            chunk.writeChunkHeader(writeBuffer, n2);
            writeBuffer.position(writeBuffer.limit() - 128);
            writeBuffer.put(chunk.getFooterBytes());
        }
        finally {
            this.saveChunkLock.unlock();
        }
    }
    
    private void storeBuffer(final Chunk lastChunk, final WriteBuffer writeBuffer, final ArrayList<Page<?, ?>> list) {
        this.saveChunkLock.lock();
        try {
            writeBuffer.position(0);
            final long n = lastChunk.block * 4096L;
            this.write(n, writeBuffer.getBuffer());
            this.releaseWriteBuffer(writeBuffer);
            final boolean b = n + writeBuffer.limit() >= this.fileStore.size();
            final boolean writeStoreHeader = this.isWriteStoreHeader(lastChunk, b);
            this.lastChunk = lastChunk;
            if (writeStoreHeader) {
                this.writeStoreHeader();
            }
            if (!b) {
                this.shrinkFileIfPossible(1);
            }
        }
        catch (final MVStoreException ex) {
            this.panic(ex);
        }
        catch (final Throwable t) {
            this.panic(DataUtils.newMVStoreException(3, "{0}", t.toString(), t));
        }
        finally {
            this.saveChunkLock.unlock();
        }
        final Iterator<Page<?, ?>> iterator = list.iterator();
        while (iterator.hasNext()) {
            iterator.next().releaseSavedPages();
        }
    }
    
    private boolean isWriteStoreHeader(final Chunk chunk, final boolean b) {
        boolean b2 = false;
        if (!b) {
            final Chunk lastChunk = this.lastChunk;
            if (lastChunk == null) {
                b2 = true;
            }
            else if (lastChunk.next != chunk.block) {
                b2 = true;
            }
            else if (lastChunk.version - DataUtils.readHexLong(this.storeHeader, "version", 0L) > 20L) {
                b2 = true;
            }
            else {
                for (int hexInt = DataUtils.readHexInt(this.storeHeader, "chunk", 0); !b2 && hexInt <= lastChunk.id; b2 = !this.chunks.containsKey(hexInt), ++hexInt) {}
            }
        }
        if (this.storeHeader.remove("clean") != null) {
            b2 = true;
        }
        return b2;
    }
    
    private WriteBuffer getWriteBuffer() {
        WriteBuffer writeBuffer = this.writeBufferPool.poll();
        if (writeBuffer != null) {
            writeBuffer.clear();
        }
        else {
            writeBuffer = new WriteBuffer();
        }
        return writeBuffer;
    }
    
    private void releaseWriteBuffer(final WriteBuffer writeBuffer) {
        if (writeBuffer.capacity() <= 4194304) {
            this.writeBufferPool.offer(writeBuffer);
        }
    }
    
    private static boolean canOverwriteChunk(final Chunk chunk, final long n) {
        return !chunk.isLive() && chunk.unusedAtVersion < n;
    }
    
    private boolean isSeasonedChunk(final Chunk chunk, final long n) {
        return this.retentionTime < 0 || chunk.time + this.retentionTime <= n;
    }
    
    private long getTimeSinceCreation() {
        return Math.max(0L, this.getTimeAbsolute() - this.creationTime);
    }
    
    private long getTimeAbsolute() {
        long lastTimeAbsolute = System.currentTimeMillis();
        if (this.lastTimeAbsolute != 0L && lastTimeAbsolute < this.lastTimeAbsolute) {
            lastTimeAbsolute = this.lastTimeAbsolute;
        }
        else {
            this.lastTimeAbsolute = lastTimeAbsolute;
        }
        return lastTimeAbsolute;
    }
    
    private void acceptChunkOccupancyChanges(final long n, final long lng) {
        assert this.serializationLock.isHeldByCurrentThread();
        if (this.lastChunk == null) {
            return;
        }
        final HashSet set = new HashSet();
        while (true) {
            final RemovedPageInfo removedPageInfo;
            if ((removedPageInfo = this.removedPages.peek()) != null && removedPageInfo.version < lng) {
                final RemovedPageInfo obj = this.removedPages.poll();
                assert obj != null;
                assert obj.version < lng : obj + " < " + lng;
                final int pageChunkId = obj.getPageChunkId();
                final Chunk chunk = this.chunks.get(pageChunkId);
                assert chunk != null : pageChunkId;
                if (chunk == null) {
                    continue;
                }
                set.add(chunk);
                if (!chunk.accountForRemovedPage(obj.getPageNo(), obj.getPageLength(), obj.isPinned(), n, obj.version)) {
                    continue;
                }
                this.deadChunks.offer(chunk);
            }
            else {
                if (set.isEmpty()) {
                    return;
                }
                for (final Chunk chunk2 : set) {
                    this.layout.put(Chunk.getMetaKey(chunk2.id), chunk2.asString());
                }
                set.clear();
            }
        }
    }
    
    private void shrinkFileIfPossible(final int n) {
        assert this.saveChunkLock.isHeldByCurrentThread();
        if (this.fileStore.isReadOnly()) {
            return;
        }
        final long fileLengthInUse = this.getFileLengthInUse();
        final long size = this.fileStore.size();
        if (fileLengthInUse >= size) {
            return;
        }
        if (n > 0 && size - fileLengthInUse < 4096L) {
            return;
        }
        if ((int)(100L - fileLengthInUse * 100L / size) < n) {
            return;
        }
        if (this.isOpenOrStopping()) {
            this.sync();
        }
        this.fileStore.truncate(fileLengthInUse);
    }
    
    private long getFileLengthInUse() {
        assert this.saveChunkLock.isHeldByCurrentThread();
        final long fileLengthInUse = this.fileStore.getFileLengthInUse();
        assert fileLengthInUse == this.measureFileLengthInUse() : fileLengthInUse + " != " + this.measureFileLengthInUse();
        return fileLengthInUse;
    }
    
    private long getAfterLastBlock() {
        assert this.saveChunkLock.isHeldByCurrentThread();
        return this.fileStore.getAfterLastBlock();
    }
    
    private long measureFileLengthInUse() {
        assert this.saveChunkLock.isHeldByCurrentThread();
        long max = 2L;
        for (final Chunk chunk : this.chunks.values()) {
            if (chunk.isSaved()) {
                max = Math.max(max, chunk.block + chunk.len);
            }
        }
        return max * 4096L;
    }
    
    public boolean hasUnsavedChanges() {
        if (this.metaChanged) {
            return true;
        }
        final long n = this.currentVersion - 1L;
        for (final MVMap mvMap : this.maps.values()) {
            if (!mvMap.isClosed() && mvMap.hasChangesSince(n)) {
                return true;
            }
        }
        return this.layout.hasChangesSince(n) && n > -1L;
    }
    
    private Chunk readChunkHeader(final long n) {
        final long n2 = n * 4096L;
        return Chunk.readChunkHeader(this.fileStore.readFully(n2, 1024), n2);
    }
    
    private Chunk readChunkHeaderOptionally(final long n) {
        try {
            final Chunk chunkHeader = this.readChunkHeader(n);
            return (chunkHeader.block != n) ? null : chunkHeader;
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    private Chunk readChunkHeaderOptionally(final long n, final int n2) {
        final Chunk chunkHeaderOptionally = this.readChunkHeaderOptionally(n);
        return (chunkHeaderOptionally == null || chunkHeaderOptionally.id != n2) ? null : chunkHeaderOptionally;
    }
    
    public void compactMoveChunks() {
        this.compactMoveChunks(100, Long.MAX_VALUE);
    }
    
    boolean compactMoveChunks(final int n, final long n2) {
        boolean compactMoveChunks = false;
        this.storeLock.lock();
        try {
            this.checkOpen();
            Utils.flushExecutor(this.serializationExecutor);
            this.serializationLock.lock();
            try {
                Utils.flushExecutor(this.bufferSaveExecutor);
                this.saveChunkLock.lock();
                try {
                    if (this.lastChunk != null && this.reuseSpace && this.getFillRate() <= n) {
                        compactMoveChunks = this.compactMoveChunks(n2);
                    }
                }
                finally {
                    this.saveChunkLock.unlock();
                }
            }
            finally {
                this.serializationLock.unlock();
            }
        }
        catch (final MVStoreException ex) {
            this.panic(ex);
        }
        catch (final Throwable t) {
            this.panic(DataUtils.newMVStoreException(3, "{0}", t.toString(), t));
        }
        finally {
            this.unlockAndCheckPanicCondition();
        }
        return compactMoveChunks;
    }
    
    private boolean compactMoveChunks(final long n) {
        assert this.storeLock.isHeldByCurrentThread();
        this.dropUnusedChunks();
        final Iterable<Chunk> chunksToMove = this.findChunksToMove(this.fileStore.getFirstFree() / 4096L, n);
        if (chunksToMove == null) {
            return false;
        }
        this.compactMoveChunks(chunksToMove);
        return true;
    }
    
    private Iterable<Chunk> findChunksToMove(final long n, final long n2) {
        final long n3 = n2 / 4096L;
        Iterable<Chunk> iterable = null;
        if (n3 > 0L) {
            final PriorityQueue c = new PriorityQueue(this.chunks.size() / 2 + 1, (chunk2, chunk3) -> {
                Integer.compare(chunk3.collectPriority, chunk2.collectPriority);
                final int n5;
                if (n5 != 0) {
                    return n5;
                }
                else {
                    return Long.signum(chunk3.block - chunk2.block);
                }
            });
            long n4 = 0L;
            for (final Chunk e : this.chunks.values()) {
                if (e.isSaved() && e.block > n) {
                    e.collectPriority = this.getMovePriority(e);
                    c.offer(e);
                    Chunk chunk;
                    for (n4 += e.len; n4 > n3; n4 -= chunk.len) {
                        chunk = c.poll();
                        if (chunk == null) {
                            break;
                        }
                    }
                }
            }
            if (!c.isEmpty()) {
                final ArrayList list = new ArrayList(c);
                list.sort((Comparator)Chunk.PositionComparator.INSTANCE);
                iterable = (Iterable<Chunk>)list;
            }
        }
        return iterable;
    }
    
    private int getMovePriority(final Chunk chunk) {
        return this.fileStore.getMovePriority((int)chunk.block);
    }
    
    private void compactMoveChunks(final Iterable<Chunk> iterable) {
        assert this.storeLock.isHeldByCurrentThread();
        assert this.serializationLock.isHeldByCurrentThread();
        assert this.saveChunkLock.isHeldByCurrentThread();
        if (iterable != null) {
            this.writeStoreHeader();
            this.sync();
            final Iterator<Chunk> iterator = iterable.iterator();
            assert iterator.hasNext();
            final long block = iterator.next().block;
            final long afterLastBlock = this.getAfterLastBlock();
            final Iterator<Chunk> iterator2 = iterable.iterator();
            while (iterator2.hasNext()) {
                this.moveChunk(iterator2.next(), block, afterLastBlock);
            }
            this.store(block, afterLastBlock);
            this.sync();
            final Chunk lastChunk = this.lastChunk;
            assert lastChunk != null;
            final long afterLastBlock2 = this.getAfterLastBlock();
            final boolean b = lastChunk.block < block;
            boolean b2 = !b;
            for (final Chunk chunk : iterable) {
                if (chunk.block >= afterLastBlock && this.moveChunk(chunk, afterLastBlock, afterLastBlock2)) {
                    assert chunk.block < afterLastBlock;
                    b2 = true;
                }
            }
            assert afterLastBlock2 >= this.getAfterLastBlock();
            if (b2) {
                final boolean moveChunkInside = this.moveChunkInside(lastChunk, afterLastBlock);
                this.store(afterLastBlock, afterLastBlock2);
                this.sync();
                final long n = (moveChunkInside || b) ? afterLastBlock2 : lastChunk.block;
                final boolean b3 = !moveChunkInside && this.moveChunkInside(lastChunk, n);
                if (this.moveChunkInside(this.lastChunk, n) || b3) {
                    this.store(n, -1L);
                }
            }
            this.shrinkFileIfPossible(0);
            this.sync();
        }
    }
    
    private void store(final long n, final long n2) {
        this.saveChunkLock.unlock();
        try {
            this.serializationLock.unlock();
            try {
                this.storeNow(true, n, () -> l);
            }
            finally {
                this.serializationLock.lock();
            }
        }
        finally {
            this.saveChunkLock.lock();
        }
    }
    
    private boolean moveChunkInside(final Chunk chunk, final long n) {
        final boolean b = chunk.block >= n && this.fileStore.predictAllocation(chunk.len, n, -1L) < n && this.moveChunk(chunk, n, -1L);
        assert chunk.block + chunk.len <= n;
        return b;
    }
    
    private boolean moveChunk(final Chunk obj, final long n, final long n2) {
        if (!this.chunks.containsKey(obj.id)) {
            return false;
        }
        final long n3 = obj.block * 4096L;
        final int n4 = obj.len * 4096;
        final WriteBuffer writeBuffer = this.getWriteBuffer();
        long block;
        try {
            writeBuffer.limit(n4);
            final ByteBuffer fully = this.fileStore.readFully(n3, n4);
            final Chunk chunkHeader = Chunk.readChunkHeader(fully, n3);
            final int position = fully.position();
            writeBuffer.position(position);
            writeBuffer.put(fully);
            final long allocate = this.fileStore.allocate(n4, n, n2);
            block = allocate / 4096L;
            assert block <= obj.block : block + " " + obj;
            writeBuffer.position(0);
            chunkHeader.block = block;
            chunkHeader.next = 0L;
            chunkHeader.writeChunkHeader(writeBuffer, position);
            writeBuffer.position(n4 - 128);
            writeBuffer.put(chunkHeader.getFooterBytes());
            writeBuffer.position(0);
            this.write(allocate, writeBuffer.getBuffer());
        }
        finally {
            this.releaseWriteBuffer(writeBuffer);
        }
        this.fileStore.free(n3, n4);
        obj.block = block;
        obj.next = 0L;
        this.layout.put(Chunk.getMetaKey(obj.id), obj.asString());
        return true;
    }
    
    public void sync() {
        this.checkOpen();
        final FileStore fileStore = this.fileStore;
        if (fileStore != null) {
            fileStore.sync();
        }
    }
    
    public void compactFile(final int n) {
        this.setRetentionTime(0);
        final long n2 = System.nanoTime() + n * 1000000L;
        while (this.compact(95, 16777216)) {
            this.sync();
            this.compactMoveChunks(95, 16777216L);
            if (System.nanoTime() - n2 > 0L) {
                break;
            }
        }
    }
    
    public boolean compact(final int n, final int n2) {
        if (this.reuseSpace && this.lastChunk != null) {
            this.checkOpen();
            if (n > 0 && this.getChunksFillRate() < n) {
                try {
                    if (this.storeLock.tryLock(10L, TimeUnit.MILLISECONDS)) {
                        try {
                            return this.rewriteChunks(n2, 100);
                        }
                        finally {
                            this.storeLock.unlock();
                        }
                    }
                }
                catch (final InterruptedException cause) {
                    throw new RuntimeException(cause);
                }
            }
        }
        return false;
    }
    
    private boolean rewriteChunks(final int n, final int n2) {
        this.serializationLock.lock();
        try {
            final TxCounter registerVersionUsage = this.registerVersionUsage();
            try {
                this.acceptChunkOccupancyChanges(this.getTimeSinceCreation(), this.currentVersion);
                final Iterable<Chunk> oldChunks = this.findOldChunks(n, n2);
                if (oldChunks != null) {
                    final HashSet<Integer> idSet = createIdSet(oldChunks);
                    return !idSet.isEmpty() && this.compactRewrite(idSet) > 0;
                }
            }
            finally {
                this.deregisterVersionUsage(registerVersionUsage);
            }
            return false;
        }
        finally {
            this.serializationLock.unlock();
        }
    }
    
    public int getChunksFillRate() {
        return this.getChunksFillRate(true);
    }
    
    public int getRewritableChunksFillRate() {
        return this.getChunksFillRate(false);
    }
    
    private int getChunksFillRate(final boolean b) {
        long n = 1L;
        long n2 = 1L;
        final long timeSinceCreation = this.getTimeSinceCreation();
        for (final Chunk chunk : this.chunks.values()) {
            if (b || this.isRewritable(chunk, timeSinceCreation)) {
                assert chunk.maxLen >= 0L;
                n += chunk.maxLen;
                n2 += chunk.maxLenLive;
            }
        }
        return (int)(100L * n2 / n);
    }
    
    public int getChunkCount() {
        return this.chunks.size();
    }
    
    public int getPageCount() {
        int n = 0;
        final Iterator<Chunk> iterator = this.chunks.values().iterator();
        while (iterator.hasNext()) {
            n += iterator.next().pageCount;
        }
        return n;
    }
    
    public int getLivePageCount() {
        int n = 0;
        final Iterator<Chunk> iterator = this.chunks.values().iterator();
        while (iterator.hasNext()) {
            n += iterator.next().pageCountLive;
        }
        return n;
    }
    
    private int getProjectedFillRate(final int n) {
        this.saveChunkLock.lock();
        try {
            int n2 = 0;
            long n3 = 1L;
            long n4 = 1L;
            final long timeSinceCreation = this.getTimeSinceCreation();
            for (final Chunk chunk : this.chunks.values()) {
                assert chunk.maxLen >= 0L;
                if (!this.isRewritable(chunk, timeSinceCreation) || chunk.getFillRate() > n) {
                    continue;
                }
                assert chunk.maxLen >= chunk.maxLenLive;
                n2 += chunk.len;
                n3 += chunk.maxLen;
                n4 += chunk.maxLenLive;
            }
            return this.fileStore.getProjectedFillRate(n2 - (int)(n2 * n4 / n3));
        }
        finally {
            this.saveChunkLock.unlock();
        }
    }
    
    public int getFillRate() {
        this.saveChunkLock.lock();
        try {
            return this.fileStore.getFillRate();
        }
        finally {
            this.saveChunkLock.unlock();
        }
    }
    
    private Iterable<Chunk> findOldChunks(final int n, final int n2) {
        assert this.lastChunk != null;
        final long timeSinceCreation = this.getTimeSinceCreation();
        final PriorityQueue priorityQueue = new PriorityQueue(this.chunks.size() / 4 + 1, (chunk2, chunk3) -> {
            Integer.compare(chunk3.collectPriority, chunk2.collectPriority);
            int compare = 0;
            if (compare == 0) {
                compare = Long.compare(chunk3.maxLenLive, chunk2.maxLenLive);
            }
            return compare;
        });
        long n3 = 0L;
        final long n4 = this.lastChunk.version + 1L;
        for (final Chunk e : this.chunks.values()) {
            final int fillRate = e.getFillRate();
            if (this.isRewritable(e, timeSinceCreation) && fillRate <= n2) {
                e.collectPriority = (int)(fillRate * 1000 / Math.max(1L, n4 - e.version));
                n3 += e.maxLenLive;
                priorityQueue.offer(e);
                while (n3 > n) {
                    final Chunk chunk = priorityQueue.poll();
                    if (chunk == null) {
                        break;
                    }
                    n3 -= chunk.maxLenLive;
                }
            }
        }
        return priorityQueue.isEmpty() ? null : priorityQueue;
    }
    
    private boolean isRewritable(final Chunk chunk, final long n) {
        return chunk.isRewritable() && this.isSeasonedChunk(chunk, n);
    }
    
    private int compactRewrite(final Set<Integer> set) {
        assert this.storeLock.isHeldByCurrentThread();
        assert this.currentStoreVersion < 0L;
        this.acceptChunkOccupancyChanges(this.getTimeSinceCreation(), this.currentVersion);
        final int rewriteChunks = this.rewriteChunks(set, false);
        this.acceptChunkOccupancyChanges(this.getTimeSinceCreation(), this.currentVersion);
        return rewriteChunks + this.rewriteChunks(set, true);
    }
    
    private int rewriteChunks(final Set<Integer> set, final boolean b) {
        int n = 0;
        for (final int intValue : set) {
            final Chunk chunk = this.chunks.get(intValue);
            final long[] toC = this.getToC(chunk);
            if (toC != null) {
                for (int nextClearBit = 0; (nextClearBit = chunk.occupancy.nextClearBit(nextClearBit)) < chunk.pageCount; ++nextClearBit) {
                    final long n2 = toC[nextClearBit];
                    final int pageMapId = DataUtils.getPageMapId(n2);
                    final MVMap<String, String> mvMap = (pageMapId == this.layout.getId()) ? this.layout : ((pageMapId == this.meta.getId()) ? this.meta : this.getMap(pageMapId));
                    if (mvMap != null && !mvMap.isClosed()) {
                        assert !mvMap.isSingleWriter();
                        if (b || DataUtils.isLeafPosition(n2)) {
                            final long pagePos = DataUtils.getPagePos(intValue, n2);
                            this.serializationLock.unlock();
                            try {
                                if (mvMap.rewritePage(pagePos)) {
                                    ++n;
                                    if (mvMap == this.meta) {
                                        this.markMetaChanged();
                                    }
                                }
                            }
                            finally {
                                this.serializationLock.lock();
                            }
                        }
                    }
                }
            }
        }
        return n;
    }
    
    private static HashSet<Integer> createIdSet(final Iterable<Chunk> iterable) {
        final HashSet set = new HashSet();
        final Iterator<Chunk> iterator = iterable.iterator();
        while (iterator.hasNext()) {
            set.add(iterator.next().id);
        }
        return set;
    }
    
     <K, V> Page<K, V> readPage(final MVMap<K, V> mvMap, final long l) {
        try {
            if (!DataUtils.isPageSaved(l)) {
                throw DataUtils.newMVStoreException(6, "Position 0", new Object[0]);
            }
            Cloneable cloneable = this.readPageFromCache(l);
            if (cloneable == null) {
                final Chunk chunk = this.getChunk(l);
                final int pageOffset = DataUtils.getPageOffset(l);
                try {
                    cloneable = Page.read(chunk.readBufferForPage(this.fileStore, pageOffset, l), l, mvMap);
                }
                catch (final MVStoreException ex) {
                    throw ex;
                }
                catch (final Exception ex2) {
                    throw DataUtils.newMVStoreException(6, "Unable to read the page at position {0}, chunk {1}, offset {2}", l, chunk.id, pageOffset, ex2);
                }
                this.cachePage((Page<?, ?>)cloneable);
            }
            return (Page<K, V>)cloneable;
        }
        catch (final MVStoreException ex3) {
            if (this.recoveryMode) {
                return mvMap.createEmptyLeaf();
            }
            throw ex3;
        }
    }
    
    private long[] getToC(final Chunk chunk) {
        if (chunk.tocPos == 0) {
            return null;
        }
        long[] toC = this.chunksToC.get(chunk.id);
        if (toC == null) {
            toC = chunk.readToC(this.fileStore);
            this.chunksToC.put(chunk.id, toC, toC.length * 8);
        }
        assert toC.length == chunk.pageCount : toC.length + " != " + chunk.pageCount;
        return toC;
    }
    
    private <K, V> Page<K, V> readPageFromCache(final long n) {
        return (this.cache == null) ? null : ((Page)this.cache.get(n));
    }
    
    void accountForRemovedPage(final long n, final long n2, final boolean b, int calculatePageNo) {
        assert DataUtils.isPageSaved(n);
        if (calculatePageNo < 0) {
            calculatePageNo = this.calculatePageNo(n);
        }
        this.removedPages.add(new RemovedPageInfo(n, b, n2, calculatePageNo));
    }
    
    private int calculatePageNo(final long n) {
        int n2 = -1;
        final long[] toC = this.getToC(this.getChunk(n));
        if (toC != null) {
            final int pageOffset = DataUtils.getPageOffset(n);
            int i = 0;
            int n3 = toC.length - 1;
            while (i <= n3) {
                final int n4 = i + n3 >>> 1;
                final long n5 = DataUtils.getPageOffset(toC[n4]);
                if (n5 < pageOffset) {
                    i = n4 + 1;
                }
                else {
                    if (n5 <= pageOffset) {
                        n2 = n4;
                        break;
                    }
                    n3 = n4 - 1;
                }
            }
        }
        return n2;
    }
    
    Compressor getCompressorFast() {
        if (this.compressorFast == null) {
            this.compressorFast = new CompressLZF();
        }
        return this.compressorFast;
    }
    
    Compressor getCompressorHigh() {
        if (this.compressorHigh == null) {
            this.compressorHigh = new CompressDeflate();
        }
        return this.compressorHigh;
    }
    
    int getCompressionLevel() {
        return this.compressionLevel;
    }
    
    public int getPageSplitSize() {
        return this.pageSplitSize;
    }
    
    public int getKeysPerPage() {
        return this.keysPerPage;
    }
    
    public long getMaxPageSize() {
        return (this.cache == null) ? Long.MAX_VALUE : (this.cache.getMaxItemSize() >> 4);
    }
    
    public boolean getReuseSpace() {
        return this.reuseSpace;
    }
    
    public void setReuseSpace(final boolean reuseSpace) {
        this.reuseSpace = reuseSpace;
    }
    
    public int getRetentionTime() {
        return this.retentionTime;
    }
    
    public void setRetentionTime(final int retentionTime) {
        this.retentionTime = retentionTime;
    }
    
    public boolean isVersioningRequired() {
        return this.fileStore != null || this.versionsToKeep > 0;
    }
    
    public void setVersionsToKeep(final int versionsToKeep) {
        this.versionsToKeep = versionsToKeep;
    }
    
    public long getVersionsToKeep() {
        return this.versionsToKeep;
    }
    
    long getOldestVersionToKeep() {
        long max = Math.max(this.oldestVersionToKeep.get() - this.versionsToKeep, -1L);
        if (this.fileStore != null) {
            final long n = this.lastChunkVersion() - 1L;
            if (n != -1L && n < max) {
                max = n;
            }
        }
        return max;
    }
    
    private void setOldestVersionToKeep(final long newValue) {
        long value;
        do {
            value = this.oldestVersionToKeep.get();
        } while (newValue > value && !this.oldestVersionToKeep.compareAndSet(value, newValue));
        if (this.oldestVersionTracker != null) {
            this.oldestVersionTracker.accept(newValue);
        }
    }
    
    public void setOldestVersionTracker(final LongConsumer oldestVersionTracker) {
        this.oldestVersionTracker = oldestVersionTracker;
    }
    
    private long lastChunkVersion() {
        final Chunk lastChunk = this.lastChunk;
        return (lastChunk == null) ? 0L : lastChunk.version;
    }
    
    private boolean isKnownVersion(final long n) {
        if (n > this.currentVersion || n < 0L) {
            return false;
        }
        if (n == this.currentVersion || this.chunks.isEmpty()) {
            return true;
        }
        if (this.getChunkForVersion(n) == null) {
            return false;
        }
        final MVMap<String, String> layoutMap = this.getLayoutMap(n);
        try {
            final Iterator<String> keyIterator = layoutMap.keyIterator("chunk.");
            while (keyIterator.hasNext()) {
                final String s = keyIterator.next();
                if (!s.startsWith("chunk.")) {
                    break;
                }
                if (this.layout.containsKey(s)) {
                    continue;
                }
                final Chunk fromString = Chunk.fromString(layoutMap.get(s));
                if (this.readChunkHeaderAndFooter(fromString.block, fromString.id) == null) {
                    return false;
                }
            }
        }
        catch (final MVStoreException ex) {
            return false;
        }
        return true;
    }
    
    public void registerUnsavedMemory(final int n) {
        this.unsavedMemory += n;
        if (this.unsavedMemory > this.autoCommitMemory && this.autoCommitMemory > 0) {
            this.saveNeeded = true;
        }
    }
    
    boolean isSaveNeeded() {
        return this.saveNeeded;
    }
    
    void beforeWrite(final MVMap<?, ?> mvMap) {
        if (this.saveNeeded && this.fileStore != null && this.isOpenOrStopping() && (this.storeLock.isHeldByCurrentThread() || !mvMap.getRoot().isLockedByCurrentThread()) && mvMap != this.layout) {
            this.saveNeeded = false;
            if (this.autoCommitMemory > 0 && this.needStore()) {
                if (this.requireStore() && !mvMap.isSingleWriter()) {
                    this.commit(MVStore::requireStore);
                }
                else {
                    this.tryCommit(MVStore::needStore);
                }
            }
        }
    }
    
    private boolean requireStore() {
        return 3 * this.unsavedMemory > 4 * this.autoCommitMemory;
    }
    
    private boolean needStore() {
        return this.unsavedMemory > this.autoCommitMemory;
    }
    
    public int getStoreVersion() {
        this.checkOpen();
        final String s = this.meta.get("setting.storeVersion");
        return (s == null) ? 0 : DataUtils.parseHexInt(s);
    }
    
    public void setStoreVersion(final int i) {
        this.storeLock.lock();
        try {
            this.checkOpen();
            this.markMetaChanged();
            this.meta.put("setting.storeVersion", Integer.toHexString(i));
        }
        finally {
            this.storeLock.unlock();
        }
    }
    
    public void rollback() {
        this.rollbackTo(this.currentVersion);
    }
    
    public void rollbackTo(final long l) {
        this.storeLock.lock();
        try {
            this.checkOpen();
            this.currentVersion = l;
            if (l == 0L) {
                this.layout.setInitialRoot(this.layout.createEmptyLeaf(), -1L);
                this.meta.setInitialRoot(this.meta.createEmptyLeaf(), -1L);
                this.layout.put("meta.id", Integer.toHexString(this.meta.getId()));
                this.deadChunks.clear();
                this.removedPages.clear();
                this.chunks.clear();
                this.clearCaches();
                if (this.fileStore != null) {
                    this.saveChunkLock.lock();
                    try {
                        this.fileStore.clear();
                    }
                    finally {
                        this.saveChunkLock.unlock();
                    }
                }
                this.lastChunk = null;
                this.versions.clear();
                this.setWriteVersion(l);
                this.metaChanged = false;
                final Iterator<MVMap<?, ?>> iterator = this.maps.values().iterator();
                while (iterator.hasNext()) {
                    iterator.next().close();
                }
                return;
            }
            DataUtils.checkArgument(this.isKnownVersion(l), "Unknown version {0}", l);
            TxCounter txCounter;
            while ((txCounter = this.versions.peekLast()) != null && txCounter.version >= l) {
                this.versions.removeLast();
            }
            this.currentTxCounter = new TxCounter(l);
            if (!this.layout.rollbackRoot(l)) {
                this.layout.setInitialRoot(this.getLayoutMap(l).getRootPage(), l);
            }
            if (!this.meta.rollbackRoot(l)) {
                this.meta.setRootPos(this.getRootPos(this.meta.getId()), l - 1L);
            }
            this.metaChanged = false;
            for (final MVMap mvMap : new ArrayList(this.maps.values())) {
                final int id = mvMap.getId();
                if (mvMap.getCreateVersion() >= l) {
                    mvMap.close();
                    this.maps.remove(id);
                }
                else {
                    if (mvMap.rollbackRoot(l)) {
                        continue;
                    }
                    mvMap.setRootPos(this.getRootPos(id), l - 1L);
                }
            }
            this.deadChunks.clear();
            this.removedPages.clear();
            this.clearCaches();
            this.serializationLock.lock();
            try {
                final Chunk chunkForVersion = this.getChunkForVersion(l);
                if (chunkForVersion != null) {
                    this.saveChunkLock.lock();
                    try {
                        this.setLastChunk(chunkForVersion);
                        this.storeHeader.put("clean", 1);
                        this.writeStoreHeader();
                        this.readStoreHeader();
                    }
                    finally {
                        this.saveChunkLock.unlock();
                    }
                }
            }
            finally {
                this.serializationLock.unlock();
            }
            this.onVersionChange(this.currentVersion);
            assert !this.hasUnsavedChanges();
        }
        finally {
            this.unlockAndCheckPanicCondition();
        }
    }
    
    private void clearCaches() {
        if (this.cache != null) {
            this.cache.clear();
        }
        if (this.chunksToC != null) {
            this.chunksToC.clear();
        }
    }
    
    private long getRootPos(final int n) {
        final String s = this.layout.get(MVMap.getMapRootKey(n));
        return (s == null) ? 0L : DataUtils.parseHexLong(s);
    }
    
    public long getCurrentVersion() {
        return this.currentVersion;
    }
    
    public FileStore getFileStore() {
        return this.fileStore;
    }
    
    public Map<String, Object> getStoreHeader() {
        return this.storeHeader;
    }
    
    private void checkOpen() {
        if (!this.isOpenOrStopping()) {
            throw DataUtils.newMVStoreException(4, "This store is closed", this.panicException);
        }
    }
    
    public void renameMap(final MVMap<?, ?> mvMap, final String s) {
        this.checkOpen();
        DataUtils.checkArgument(mvMap != this.layout && mvMap != this.meta, "Renaming the meta map is not allowed", new Object[0]);
        final int id = mvMap.getId();
        final String mapName = this.getMapName(id);
        if (mapName != null && !mapName.equals(s)) {
            final String hexString = Integer.toHexString(id);
            final String s2 = this.meta.putIfAbsent("name." + s, hexString);
            DataUtils.checkArgument(s2 == null || s2.equals(hexString), "A map named {0} already exists", s);
            this.meta.put(MVMap.getMapKey(id), mvMap.asString(s));
            this.meta.remove("name." + mapName);
            this.markMetaChanged();
        }
    }
    
    public void removeMap(final MVMap<?, ?> mvMap) {
        this.storeLock.lock();
        try {
            this.checkOpen();
            DataUtils.checkArgument(this.layout != this.meta && mvMap != this.meta, "Removing the meta map is not allowed", new Object[0]);
            final RootReference clearIt = mvMap.clearIt();
            mvMap.close();
            this.updateCounter += clearIt.updateCounter;
            this.updateAttemptCounter += clearIt.updateAttemptCounter;
            final int id = mvMap.getId();
            final String mapName = this.getMapName(id);
            if (this.meta.remove(MVMap.getMapKey(id)) != null) {
                this.markMetaChanged();
            }
            if (this.meta.remove("name." + mapName) != null) {
                this.markMetaChanged();
            }
            if (!this.isVersioningRequired()) {
                this.maps.remove(id);
            }
        }
        finally {
            this.storeLock.unlock();
        }
    }
    
    void deregisterMapRoot(final int n) {
        if (this.layout.remove(MVMap.getMapRootKey(n)) != null) {
            this.markMetaChanged();
        }
    }
    
    public void removeMap(final String s) {
        final int mapId = this.getMapId(s);
        if (mapId > 0) {
            MVMap<Object, Object> mvMap = this.getMap(mapId);
            if (mvMap == null) {
                mvMap = this.openMap(s, (MVMap.MapBuilder<MVMap<Object, Object>, Object, Object>)MVStoreTool.getGenericMapBuilder());
            }
            this.removeMap(mvMap);
        }
    }
    
    public String getMapName(final int n) {
        final String s = this.meta.get(MVMap.getMapKey(n));
        return (s == null) ? null : DataUtils.getMapName(s);
    }
    
    private int getMapId(final String str) {
        final String s = this.meta.get("name." + str);
        return (s == null) ? -1 : DataUtils.parseHexInt(s);
    }
    
    void writeInBackground() {
        try {
            if (!this.isOpenOrStopping() || this.isReadOnly()) {
                return;
            }
            if (this.getTimeSinceCreation() > this.lastCommitTime + this.autoCommitDelay) {
                this.tryCommit();
                if (this.autoCompactFillRate < 0) {
                    this.compact(-this.getTargetFillRate(), this.autoCommitMemory);
                }
            }
            final int fillRate = this.getFillRate();
            if (this.fileStore.isFragmented() && fillRate < this.autoCompactFillRate) {
                if (this.storeLock.tryLock(10L, TimeUnit.MILLISECONDS)) {
                    try {
                        int autoCommitMemory = this.autoCommitMemory;
                        if (this.isIdle()) {
                            autoCommitMemory *= 4;
                        }
                        this.compactMoveChunks(101, autoCommitMemory);
                    }
                    finally {
                        this.unlockAndCheckPanicCondition();
                    }
                }
            }
            else if (fillRate >= this.autoCompactFillRate && this.lastChunk != null) {
                final int rewritableChunksFillRate = this.getRewritableChunksFillRate();
                final int a = this.isIdle() ? (100 - (100 - rewritableChunksFillRate) / 2) : rewritableChunksFillRate;
                if (a < this.getTargetFillRate() && this.storeLock.tryLock(10L, TimeUnit.MILLISECONDS)) {
                    try {
                        int n = this.autoCommitMemory * fillRate / Math.max(a, 1);
                        if (!this.isIdle()) {
                            n /= 4;
                        }
                        if (this.rewriteChunks(n, a)) {
                            this.dropUnusedChunks();
                        }
                    }
                    finally {
                        this.storeLock.unlock();
                    }
                }
            }
            this.autoCompactLastFileOpCount = this.fileStore.getWriteCount() + this.fileStore.getReadCount();
        }
        catch (final InterruptedException ex) {}
        catch (final Throwable t) {
            this.handleException(t);
            if (this.backgroundExceptionHandler == null) {
                throw t;
            }
        }
    }
    
    private void doMaintenance(final int n) {
        if (this.autoCompactFillRate > 0 && this.lastChunk != null && this.reuseSpace) {
            try {
                int n2 = -1;
                for (int i = 0; i < 5; ++i) {
                    final int fillRate = this.getFillRate();
                    int projectedFillRate;
                    if ((projectedFillRate = fillRate) > n) {
                        projectedFillRate = this.getProjectedFillRate(100);
                        if (projectedFillRate > n) {
                            break;
                        }
                        if (projectedFillRate <= n2) {
                            break;
                        }
                    }
                    n2 = projectedFillRate;
                    if (!this.storeLock.tryLock(10L, TimeUnit.MILLISECONDS)) {
                        break;
                    }
                    try {
                        final int n3 = this.autoCommitMemory * n / Math.max(projectedFillRate, 1);
                        if (projectedFillRate < fillRate && (!this.rewriteChunks(n3, n) || this.dropUnusedChunks() == 0) && i > 0) {
                            break;
                        }
                        if (!this.compactMoveChunks(101, n3)) {
                            break;
                        }
                    }
                    finally {
                        this.unlockAndCheckPanicCondition();
                    }
                }
            }
            catch (final InterruptedException cause) {
                throw new RuntimeException(cause);
            }
        }
    }
    
    private int getTargetFillRate() {
        int autoCompactFillRate = this.autoCompactFillRate;
        if (!this.isIdle()) {
            autoCompactFillRate /= 2;
        }
        return autoCompactFillRate;
    }
    
    private boolean isIdle() {
        return this.autoCompactLastFileOpCount == this.fileStore.getWriteCount() + this.fileStore.getReadCount();
    }
    
    private void handleException(final Throwable t) {
        if (this.backgroundExceptionHandler != null) {
            try {
                this.backgroundExceptionHandler.uncaughtException(Thread.currentThread(), t);
            }
            catch (final Throwable exception) {
                if (t != exception) {
                    t.addSuppressed(exception);
                }
            }
        }
    }
    
    public void setCacheSize(final int n) {
        final long maxMemory = n * 1024L * 1024L;
        if (this.cache != null) {
            this.cache.setMaxMemory(maxMemory);
            this.cache.clear();
        }
    }
    
    private boolean isOpen() {
        return this.state == 0;
    }
    
    public boolean isClosed() {
        if (this.isOpen()) {
            return false;
        }
        this.storeLock.lock();
        try {
            return this.state == 3;
        }
        finally {
            this.storeLock.unlock();
        }
    }
    
    private boolean isOpenOrStopping() {
        return this.state <= 1;
    }
    
    private void stopBackgroundThread(final boolean b) {
        BackgroundWriterThread expectedValue;
        while ((expectedValue = this.backgroundWriterThread.get()) != null) {
            if (this.backgroundWriterThread.compareAndSet(expectedValue, null)) {
                if (expectedValue != Thread.currentThread()) {
                    synchronized (expectedValue.sync) {
                        expectedValue.sync.notifyAll();
                    }
                    if (b) {
                        try {
                            expectedValue.join();
                        }
                        catch (final Exception ex) {}
                    }
                }
                Utils.shutdownExecutor(this.serializationExecutor);
                this.serializationExecutor = null;
                Utils.shutdownExecutor(this.bufferSaveExecutor);
                this.bufferSaveExecutor = null;
                break;
            }
        }
    }
    
    public void setAutoCommitDelay(final int autoCommitDelay) {
        if (this.autoCommitDelay == autoCommitDelay) {
            return;
        }
        this.autoCommitDelay = autoCommitDelay;
        if (this.fileStore == null || this.fileStore.isReadOnly()) {
            return;
        }
        this.stopBackgroundThread(true);
        if (autoCommitDelay > 0 && this.isOpen()) {
            final BackgroundWriterThread newValue = new BackgroundWriterThread(this, Math.max(1, autoCommitDelay / 10), this.fileStore.toString());
            if (this.backgroundWriterThread.compareAndSet(null, newValue)) {
                newValue.start();
                this.serializationExecutor = Utils.createSingleThreadExecutor("H2-serialization");
                this.bufferSaveExecutor = Utils.createSingleThreadExecutor("H2-save");
            }
        }
    }
    
    public boolean isBackgroundThread() {
        return Thread.currentThread() == this.backgroundWriterThread.get();
    }
    
    public int getAutoCommitDelay() {
        return this.autoCommitDelay;
    }
    
    public int getAutoCommitMemory() {
        return this.autoCommitMemory;
    }
    
    public int getUnsavedMemory() {
        return this.unsavedMemory;
    }
    
    void cachePage(final Page<?, ?> page) {
        if (this.cache != null) {
            this.cache.put(page.getPos(), page, page.getMemory());
        }
    }
    
    public int getCacheSizeUsed() {
        if (this.cache == null) {
            return 0;
        }
        return (int)(this.cache.getUsedMemory() >> 20);
    }
    
    public int getCacheSize() {
        if (this.cache == null) {
            return 0;
        }
        return (int)(this.cache.getMaxMemory() >> 20);
    }
    
    public CacheLongKeyLIRS<Page<?, ?>> getCache() {
        return this.cache;
    }
    
    public boolean isReadOnly() {
        return this.fileStore != null && this.fileStore.isReadOnly();
    }
    
    public int getCacheHitRatio() {
        return getCacheHitRatio(this.cache);
    }
    
    public int getTocCacheHitRatio() {
        return getCacheHitRatio(this.chunksToC);
    }
    
    private static int getCacheHitRatio(final CacheLongKeyLIRS<?> cacheLongKeyLIRS) {
        if (cacheLongKeyLIRS == null) {
            return 0;
        }
        final long hits = cacheLongKeyLIRS.getHits();
        return (int)(100L * hits / (hits + cacheLongKeyLIRS.getMisses() + 1L));
    }
    
    public int getLeafRatio() {
        return (int)(this.leafCount * 100L / Math.max(1L, this.leafCount + this.nonLeafCount));
    }
    
    public double getUpdateFailureRatio() {
        final long updateCounter = this.updateCounter;
        final long updateAttemptCounter = this.updateAttemptCounter;
        final RootReference<String, String> root = this.layout.getRoot();
        final long n = updateCounter + root.updateCounter;
        final long n2 = updateAttemptCounter + root.updateAttemptCounter;
        final RootReference<String, String> root2 = this.meta.getRoot();
        long n3 = n + root2.updateCounter;
        long n4 = n2 + root2.updateAttemptCounter;
        final Iterator<MVMap<?, ?>> iterator = this.maps.values().iterator();
        while (iterator.hasNext()) {
            final RootReference root3 = iterator.next().getRoot();
            n3 += root3.updateCounter;
            n4 += root3.updateAttemptCounter;
        }
        return (n4 == 0L) ? 0.0 : (1.0 - n3 / (double)n4);
    }
    
    public TxCounter registerVersionUsage() {
        while (true) {
            final TxCounter currentTxCounter = this.currentTxCounter;
            if (currentTxCounter.incrementAndGet() > 0) {
                return currentTxCounter;
            }
            assert currentTxCounter != this.currentTxCounter : currentTxCounter;
            currentTxCounter.decrementAndGet();
        }
    }
    
    public void deregisterVersionUsage(final TxCounter txCounter) {
        if (this.decrementVersionUsageCounter(txCounter)) {
            if (this.storeLock.isHeldByCurrentThread()) {
                this.dropUnusedVersions();
            }
            else if (this.storeLock.tryLock()) {
                try {
                    this.dropUnusedVersions();
                }
                finally {
                    this.storeLock.unlock();
                }
            }
        }
    }
    
    public boolean decrementVersionUsageCounter(final TxCounter txCounter) {
        return txCounter != null && txCounter.decrementAndGet() <= 0;
    }
    
    private void onVersionChange(final long n) {
        final TxCounter currentTxCounter = this.currentTxCounter;
        assert currentTxCounter.get() >= 0;
        this.versions.add(currentTxCounter);
        this.currentTxCounter = new TxCounter(n);
        currentTxCounter.decrementAndGet();
        this.dropUnusedVersions();
    }
    
    private void dropUnusedVersions() {
        TxCounter txCounter;
        while ((txCounter = this.versions.peek()) != null && txCounter.get() < 0) {
            this.versions.poll();
        }
        this.setOldestVersionToKeep(((txCounter != null) ? txCounter : this.currentTxCounter).version);
    }
    
    private int dropUnusedChunks() {
        assert this.storeLock.isHeldByCurrentThread();
        int n = 0;
        if (!this.deadChunks.isEmpty()) {
            final long oldestVersionToKeep = this.getOldestVersionToKeep();
            final long timeSinceCreation = this.getTimeSinceCreation();
            this.saveChunkLock.lock();
            try {
                Chunk chunk;
                while ((chunk = this.deadChunks.poll()) != null && ((this.isSeasonedChunk(chunk, timeSinceCreation) && canOverwriteChunk(chunk, oldestVersionToKeep)) || !this.deadChunks.offerFirst(chunk))) {
                    if (this.chunks.remove(chunk.id) != null) {
                        final long[] array = this.chunksToC.remove(chunk.id);
                        if (array != null && this.cache != null) {
                            final long[] array2 = array;
                            for (int length = array2.length, i = 0; i < length; ++i) {
                                this.cache.remove(DataUtils.getPagePos(chunk.id, array2[i]));
                            }
                        }
                        if (this.layout.remove(Chunk.getMetaKey(chunk.id)) != null) {
                            this.markMetaChanged();
                        }
                        if (chunk.isSaved()) {
                            this.freeChunkSpace(chunk);
                        }
                        ++n;
                    }
                }
            }
            finally {
                this.saveChunkLock.unlock();
            }
        }
        return n;
    }
    
    private void freeChunkSpace(final Chunk chunk) {
        this.freeFileSpace(chunk.block * 4096L, chunk.len * 4096);
    }
    
    private void freeFileSpace(final long lng, final int i) {
        this.fileStore.free(lng, i);
        assert this.validateFileLength(lng + ":" + i);
    }
    
    private boolean validateFileLength(final String str) {
        assert this.saveChunkLock.isHeldByCurrentThread();
        assert this.fileStore.getFileLengthInUse() == this.measureFileLengthInUse() : this.fileStore.getFileLengthInUse() + " != " + this.measureFileLengthInUse() + " " + str;
        return true;
    }
    
    public static final class TxCounter
    {
        public final long version;
        private volatile int counter;
        private static final AtomicIntegerFieldUpdater<TxCounter> counterUpdater;
        
        TxCounter(final long version) {
            this.version = version;
        }
        
        int get() {
            return this.counter;
        }
        
        int incrementAndGet() {
            return TxCounter.counterUpdater.incrementAndGet(this);
        }
        
        int decrementAndGet() {
            return TxCounter.counterUpdater.decrementAndGet(this);
        }
        
        @Override
        public String toString() {
            return "v=" + this.version + " / cnt=" + this.counter;
        }
        
        static {
            counterUpdater = AtomicIntegerFieldUpdater.newUpdater(TxCounter.class, "counter");
        }
    }
    
    private static class BackgroundWriterThread extends Thread
    {
        public final Object sync;
        private final MVStore store;
        private final int sleep;
        
        BackgroundWriterThread(final MVStore store, final int sleep, final String str) {
            super("MVStore background writer " + str);
            this.sync = new Object();
            this.store = store;
            this.sleep = sleep;
            this.setDaemon(true);
        }
        
        @Override
        public void run() {
            while (this.store.isBackgroundThread()) {
                synchronized (this.sync) {
                    try {
                        this.sync.wait(this.sleep);
                    }
                    catch (final InterruptedException ex) {}
                }
                if (!this.store.isBackgroundThread()) {
                    break;
                }
                this.store.writeInBackground();
            }
        }
    }
    
    private static class RemovedPageInfo implements Comparable<RemovedPageInfo>
    {
        final long version;
        final long removedPageInfo;
        
        RemovedPageInfo(final long n, final boolean b, final long version, final int n2) {
            this.removedPageInfo = createRemovedPageInfo(n, b, n2);
            this.version = version;
        }
        
        @Override
        public int compareTo(final RemovedPageInfo removedPageInfo) {
            return Long.compare(this.version, removedPageInfo.version);
        }
        
        int getPageChunkId() {
            return DataUtils.getPageChunkId(this.removedPageInfo);
        }
        
        int getPageNo() {
            return DataUtils.getPageOffset(this.removedPageInfo);
        }
        
        int getPageLength() {
            return DataUtils.getPageMaxLength(this.removedPageInfo);
        }
        
        boolean isPinned() {
            return (this.removedPageInfo & 0x1L) == 0x1L;
        }
        
        private static long createRemovedPageInfo(final long n, final boolean b, final int n2) {
            long n3 = (n & 0xFFFFFFC00000003EL) | ((long)n2 << 6 & 0xFFFFFFFFL);
            if (b) {
                n3 |= 0x1L;
            }
            return n3;
        }
        
        @Override
        public String toString() {
            return "RemovedPageInfo{version=" + this.version + ", chunk=" + this.getPageChunkId() + ", pageNo=" + this.getPageNo() + ", len=" + this.getPageLength() + (this.isPinned() ? ", pinned" : "") + '}';
        }
    }
    
    public static final class Builder
    {
        private final HashMap<String, Object> config;
        
        private Builder(final HashMap<String, Object> config) {
            this.config = config;
        }
        
        public Builder() {
            this.config = new HashMap<String, Object>();
        }
        
        private Builder set(final String key, final Object value) {
            this.config.put(key, value);
            return this;
        }
        
        public Builder autoCommitDisabled() {
            return this.set("autoCommitDelay", 0);
        }
        
        public Builder autoCommitBufferSize(final int i) {
            return this.set("autoCommitBufferSize", i);
        }
        
        public Builder autoCompactFillRate(final int i) {
            return this.set("autoCompactFillRate", i);
        }
        
        public Builder fileName(final String s) {
            return this.set("fileName", s);
        }
        
        public Builder encryptionKey(final char[] array) {
            return this.set("encryptionKey", array);
        }
        
        public Builder readOnly() {
            return this.set("readOnly", 1);
        }
        
        public Builder keysPerPage(final int i) {
            return this.set("keysPerPage", i);
        }
        
        public Builder recoveryMode() {
            return this.set("recoveryMode", 1);
        }
        
        public Builder cacheSize(final int i) {
            return this.set("cacheSize", i);
        }
        
        public Builder cacheConcurrency(final int i) {
            return this.set("cacheConcurrency", i);
        }
        
        public Builder compress() {
            return this.set("compress", 1);
        }
        
        public Builder compressHigh() {
            return this.set("compress", 2);
        }
        
        public Builder pageSplitSize(final int i) {
            return this.set("pageSplitSize", i);
        }
        
        public Builder backgroundExceptionHandler(final Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            return this.set("backgroundExceptionHandler", uncaughtExceptionHandler);
        }
        
        public Builder fileStore(final FileStore fileStore) {
            return this.set("fileStore", fileStore);
        }
        
        public Builder adoptFileStore(final FileStore fileStore) {
            this.set("fileStoreIsAdopted", true);
            return this.set("fileStore", fileStore);
        }
        
        public MVStore open() {
            return new MVStore(this.config);
        }
        
        @Override
        public String toString() {
            return DataUtils.appendMap(new StringBuilder(), this.config).toString();
        }
        
        public static Builder fromString(final String s) {
            return new Builder((HashMap<String, Object>)DataUtils.parseMap(s));
        }
    }
}
