// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.WriteBuffer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.BasicDataType;
import java.io.FilterInputStream;
import java.util.function.LongConsumer;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobData;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataDatabase;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.store.CountingReaderInputStream;
import ru.elementcraft.commons.__libraries__.h2.value.ValueClob;
import java.io.Reader;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.store.RangeInputStream;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBlob;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStoreException;
import java.util.concurrent.BlockingQueue;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.ByteArrayDataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.LongDataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.TransactionStore;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.h2.mvstore.StreamStore;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.store.LobStorageInterface;

public final class LobStorageMap implements LobStorageInterface
{
    private static final boolean TRACE = false;
    private final Database database;
    final MVStore mvStore;
    private final AtomicLong nextLobId;
    private final ThreadPoolExecutor cleanupExecutor;
    private final MVMap<Long, BlobMeta> lobMap;
    private final MVMap<Long, byte[]> tempLobMap;
    private final MVMap<BlobReference, Value> refMap;
    private final StreamStore streamStore;
    private final Queue<LobRemovalInfo> pendingLobRemovals;
    
    public static MVMap<Long, BlobMeta> openLobMap(final TransactionStore transactionStore) {
        return transactionStore.openMap("lobMap", (DataType<Long>)LongDataType.INSTANCE, (DataType<BlobMeta>)BlobMeta.Type.INSTANCE);
    }
    
    public static MVMap<Long, byte[]> openLobDataMap(final TransactionStore transactionStore) {
        return transactionStore.openMap("lobData", (DataType<Long>)LongDataType.INSTANCE, (DataType<byte[]>)ByteArrayDataType.INSTANCE);
    }
    
    public LobStorageMap(final Database database) {
        this.nextLobId = new AtomicLong(0L);
        this.pendingLobRemovals = new ConcurrentLinkedQueue<LobRemovalInfo>();
        this.database = database;
        final Store store = database.getStore();
        final TransactionStore transactionStore = store.getTransactionStore();
        this.mvStore = store.getMvStore();
        if (this.mvStore.isVersioningRequired()) {
            this.cleanupExecutor = Utils.createSingleThreadExecutor("H2-lob-cleaner", new SynchronousQueue<Runnable>());
            this.mvStore.setOldestVersionTracker(p0 -> {
                if (this.needCleanup()) {
                    try {
                        this.cleanupExecutor.execute(() -> {
                            try {
                                this.cleanup(n5);
                            }
                            catch (final MVStoreException ex2) {
                                this.mvStore.panic(ex2);
                            }
                        });
                    }
                    catch (final RejectedExecutionException ex) {}
                }
                return;
            });
        }
        else {
            this.cleanupExecutor = null;
        }
        final MVStore.TxCounter registerVersionUsage = this.mvStore.registerVersionUsage();
        try {
            this.lobMap = openLobMap(transactionStore);
            this.tempLobMap = transactionStore.openMap("tempLobMap", (DataType<Long>)LongDataType.INSTANCE, (DataType<byte[]>)ByteArrayDataType.INSTANCE);
            this.refMap = transactionStore.openMap("lobRef", (DataType<BlobReference>)BlobReference.Type.INSTANCE, (DataType<Value>)NullValueDataType.INSTANCE);
            final MVMap<Long, byte[]> openLobDataMap = openLobDataMap(transactionStore);
            this.streamStore = new StreamStore(openLobDataMap);
            if (!database.isReadOnly()) {
                final Long n = openLobDataMap.lastKey();
                if (n != null) {
                    this.streamStore.setNextKey(n + 1L);
                }
                final Long n2 = this.lobMap.lastKey();
                final Long n3 = this.tempLobMap.lastKey();
                long max = 1L;
                if (n2 != null) {
                    max = n2 + 1L;
                }
                if (n3 != null) {
                    max = Math.max(max, n3 + 1L);
                }
                this.nextLobId.set(max);
            }
        }
        finally {
            this.mvStore.deregisterVersionUsage(registerVersionUsage);
        }
    }
    
    @Override
    public ValueBlob createBlob(InputStream inputStream, final long lng) {
        final MVStore.TxCounter registerVersionUsage = this.mvStore.registerVersionUsage();
        try {
            if (lng == -1L || lng > this.database.getMaxLengthInplaceLob()) {
                if (lng != -1L) {
                    inputStream = new RangeInputStream(inputStream, 0L, lng);
                }
                return this.createBlob(inputStream);
            }
            byte[] copy = new byte[(int)lng];
            final int fully = IOUtils.readFully(inputStream, copy, (int)lng);
            if (fully > lng) {
                throw new IllegalStateException("len > blobLength, " + fully + " > " + lng);
            }
            if (fully < copy.length) {
                copy = Arrays.copyOf(copy, fully);
            }
            return ValueBlob.createSmall(copy);
        }
        catch (final IllegalStateException ex) {
            throw DbException.get(90007, ex, new String[0]);
        }
        catch (final IOException ex2) {
            throw DbException.convertIOException(ex2, null);
        }
        finally {
            this.mvStore.deregisterVersionUsage(registerVersionUsage);
        }
    }
    
    @Override
    public ValueClob createClob(final Reader reader, long lng) {
        final MVStore.TxCounter registerVersionUsage = this.mvStore.registerVersionUsage();
        try {
            if (lng == -1L || lng * 3L > this.database.getMaxLengthInplaceLob()) {
                if (lng < 0L) {
                    lng = Long.MAX_VALUE;
                }
                final CountingReaderInputStream countingReaderInputStream = new CountingReaderInputStream(reader, lng);
                final ValueBlob blob = this.createBlob(countingReaderInputStream);
                return new ValueClob(blob.getLobData(), blob.octetLength(), countingReaderInputStream.getLength());
            }
            final char[] value = new char[(int)lng];
            final int fully = IOUtils.readFully(reader, value, (int)lng);
            if (fully > lng) {
                throw new IllegalStateException("len > blobLength, " + fully + " > " + lng);
            }
            final byte[] bytes = new String(value, 0, fully).getBytes(StandardCharsets.UTF_8);
            if (bytes.length > this.database.getMaxLengthInplaceLob()) {
                throw new IllegalStateException("len > maxinplace, " + bytes.length + " > " + this.database.getMaxLengthInplaceLob());
            }
            return ValueClob.createSmall(bytes, fully);
        }
        catch (final IllegalStateException ex) {
            throw DbException.get(90007, ex, new String[0]);
        }
        catch (final IOException ex2) {
            throw DbException.convertIOException(ex2, null);
        }
        finally {
            this.mvStore.deregisterVersionUsage(registerVersionUsage);
        }
    }
    
    private ValueBlob createBlob(final InputStream inputStream) throws IOException {
        byte[] put;
        try {
            put = this.streamStore.put(inputStream);
        }
        catch (final Exception ex) {
            throw DataUtils.convertToIOException(ex);
        }
        final long generateLobId = this.generateLobId();
        final long length = this.streamStore.length(put);
        this.tempLobMap.put(generateLobId, put);
        this.refMap.put(new BlobReference(put, generateLobId), ValueNull.INSTANCE);
        return new ValueBlob(new LobDataDatabase(this.database, -2, generateLobId), length);
    }
    
    private long generateLobId() {
        return this.nextLobId.getAndIncrement();
    }
    
    @Override
    public boolean isReadOnly() {
        return this.database.isReadOnly();
    }
    
    @Override
    public ValueLob copyLob(final ValueLob valueLob, final int n) {
        final MVStore.TxCounter registerVersionUsage = this.mvStore.registerVersionUsage();
        try {
            final LobDataDatabase lobDataDatabase = (LobDataDatabase)valueLob.getLobData();
            final int valueType = valueLob.getValueType();
            final long lobId = lobDataDatabase.getLobId();
            final long octetLength = valueLob.octetLength();
            byte[] streamStoreId;
            if (isTemporaryLob(lobDataDatabase.getTableId())) {
                streamStoreId = this.tempLobMap.get(lobId);
            }
            else {
                streamStoreId = this.lobMap.get(lobId).streamStoreId;
            }
            final long generateLobId = this.generateLobId();
            if (isTemporaryLob(n)) {
                this.tempLobMap.put(generateLobId, streamStoreId);
            }
            else {
                this.lobMap.put(generateLobId, new BlobMeta(streamStoreId, n, (valueType == 3) ? valueLob.charLength() : octetLength, 0L));
            }
            this.refMap.put(new BlobReference(streamStoreId, generateLobId), ValueNull.INSTANCE);
            final LobDataDatabase lobDataDatabase2 = new LobDataDatabase(this.database, n, generateLobId);
            return (valueType == 7) ? new ValueBlob(lobDataDatabase2, octetLength) : new ValueClob(lobDataDatabase2, octetLength, valueLob.charLength());
        }
        finally {
            this.mvStore.deregisterVersionUsage(registerVersionUsage);
        }
    }
    
    @Override
    public InputStream getInputStream(final long lng, final long n) throws IOException {
        final MVStore.TxCounter registerVersionUsage = this.mvStore.registerVersionUsage();
        try {
            byte[] streamStoreId = this.tempLobMap.get(lng);
            if (streamStoreId == null) {
                streamStoreId = this.lobMap.get(lng).streamStoreId;
            }
            if (streamStoreId == null) {
                throw DbException.get(90039, "" + lng);
            }
            return new LobInputStream(this.streamStore.get(streamStoreId));
        }
        finally {
            this.mvStore.deregisterVersionUsage(registerVersionUsage);
        }
    }
    
    @Override
    public InputStream getInputStream(final long lng, final int n, final long n2) throws IOException {
        final MVStore.TxCounter registerVersionUsage = this.mvStore.registerVersionUsage();
        try {
            byte[] streamStoreId;
            if (isTemporaryLob(n)) {
                streamStoreId = this.tempLobMap.get(lng);
            }
            else {
                streamStoreId = this.lobMap.get(lng).streamStoreId;
            }
            if (streamStoreId == null) {
                throw DbException.get(90039, "" + lng);
            }
            return new LobInputStream(this.streamStore.get(streamStoreId));
        }
        finally {
            this.mvStore.deregisterVersionUsage(registerVersionUsage);
        }
    }
    
    @Override
    public void removeAllForTable(final int n) {
        if (this.mvStore.isClosed()) {
            return;
        }
        final MVStore.TxCounter registerVersionUsage = this.mvStore.registerVersionUsage();
        try {
            if (isTemporaryLob(n)) {
                final Iterator<Long> keyIterator = this.tempLobMap.keyIterator(0L);
                while (keyIterator.hasNext()) {
                    this.doRemoveLob(n, keyIterator.next());
                }
                this.tempLobMap.clear();
            }
            else {
                final ArrayList list = new ArrayList();
                for (final Map.Entry entry : this.lobMap.entrySet()) {
                    if (((BlobMeta)entry.getValue()).tableId == n) {
                        list.add(entry.getKey());
                    }
                }
                final Iterator iterator2 = list.iterator();
                while (iterator2.hasNext()) {
                    this.doRemoveLob(n, (long)iterator2.next());
                }
            }
        }
        finally {
            this.mvStore.deregisterVersionUsage(registerVersionUsage);
        }
    }
    
    @Override
    public void removeLob(final ValueLob valueLob) {
        final LobDataDatabase lobDataDatabase = (LobDataDatabase)valueLob.getLobData();
        this.requestLobRemoval(lobDataDatabase.getTableId(), lobDataDatabase.getLobId());
    }
    
    private void requestLobRemoval(final int n, final long n2) {
        this.pendingLobRemovals.offer(new LobRemovalInfo(this.mvStore.getCurrentVersion(), n2, n));
    }
    
    private boolean needCleanup() {
        return !this.pendingLobRemovals.isEmpty();
    }
    
    @Override
    public void close() {
        this.mvStore.setOldestVersionTracker(null);
        Utils.shutdownExecutor(this.cleanupExecutor);
        if (!this.mvStore.isClosed() && this.mvStore.isVersioningRequired()) {
            this.removeAllForTable(-1);
            this.cleanup(this.mvStore.getCurrentVersion() + 1L);
        }
    }
    
    private void cleanup(final long n) {
        final MVStore.TxCounter registerVersionUsage = this.mvStore.registerVersionUsage();
        try {
            LobRemovalInfo lobRemovalInfo;
            while ((lobRemovalInfo = this.pendingLobRemovals.poll()) != null && lobRemovalInfo.version < n) {
                this.doRemoveLob(lobRemovalInfo.mapId, lobRemovalInfo.lobId);
            }
            if (lobRemovalInfo != null) {
                this.pendingLobRemovals.offer(lobRemovalInfo);
            }
        }
        finally {
            this.mvStore.decrementVersionUsageCounter(registerVersionUsage);
        }
    }
    
    private void doRemoveLob(final int n, final long n2) {
        byte[] streamStoreId;
        if (isTemporaryLob(n)) {
            streamStoreId = this.tempLobMap.remove(n2);
            if (streamStoreId == null) {
                return;
            }
        }
        else {
            final BlobMeta blobMeta = this.lobMap.remove(n2);
            if (blobMeta == null) {
                return;
            }
            streamStoreId = blobMeta.streamStoreId;
        }
        final Value value = this.refMap.remove(new BlobReference(streamStoreId, n2));
        assert value != null;
        final BlobReference blobReference = this.refMap.ceilingKey(new BlobReference(streamStoreId, 0L));
        boolean b = false;
        if (blobReference != null && Arrays.equals(streamStoreId, blobReference.streamStoreId)) {
            b = true;
        }
        if (!b) {
            this.streamStore.remove(streamStoreId);
        }
    }
    
    private static boolean isTemporaryLob(final int n) {
        return n == -1 || n == -2 || n == -3;
    }
    
    private static void trace(final String str) {
        System.out.println("[" + Thread.currentThread().getName() + "] LOB " + str);
    }
    
    private final class LobInputStream extends FilterInputStream
    {
        public LobInputStream(final InputStream in) {
            super(in);
        }
        
        @Override
        public int read(final byte[] b, final int off, final int len) throws IOException {
            final MVStore.TxCounter registerVersionUsage = LobStorageMap.this.mvStore.registerVersionUsage();
            try {
                return super.read(b, off, len);
            }
            finally {
                LobStorageMap.this.mvStore.deregisterVersionUsage(registerVersionUsage);
            }
        }
        
        @Override
        public int read() throws IOException {
            final MVStore.TxCounter registerVersionUsage = LobStorageMap.this.mvStore.registerVersionUsage();
            try {
                return super.read();
            }
            finally {
                LobStorageMap.this.mvStore.deregisterVersionUsage(registerVersionUsage);
            }
        }
    }
    
    public static final class BlobReference implements Comparable<BlobReference>
    {
        public final byte[] streamStoreId;
        public final long lobId;
        
        public BlobReference(final byte[] streamStoreId, final long lobId) {
            this.streamStoreId = streamStoreId;
            this.lobId = lobId;
        }
        
        @Override
        public int compareTo(final BlobReference blobReference) {
            int n = Integer.compare(this.streamStoreId.length, blobReference.streamStoreId.length);
            if (n == 0) {
                for (int n2 = 0; n == 0 && n2 < this.streamStoreId.length; n = Byte.compare(this.streamStoreId[n2], blobReference.streamStoreId[n2]), ++n2) {}
                if (n == 0) {
                    n = Long.compare(this.lobId, blobReference.lobId);
                }
            }
            return n;
        }
        
        public static final class Type extends BasicDataType<BlobReference>
        {
            public static final Type INSTANCE;
            
            private Type() {
            }
            
            @Override
            public int getMemory(final BlobReference blobReference) {
                return blobReference.streamStoreId.length + 8;
            }
            
            @Override
            public int compare(final BlobReference blobReference, final BlobReference blobReference2) {
                return (blobReference == blobReference2) ? 0 : ((blobReference == null) ? 1 : ((blobReference2 == null) ? -1 : blobReference.compareTo(blobReference2)));
            }
            
            @Override
            public void write(final WriteBuffer writeBuffer, final BlobReference blobReference) {
                writeBuffer.putVarInt(blobReference.streamStoreId.length);
                writeBuffer.put(blobReference.streamStoreId);
                writeBuffer.putVarLong(blobReference.lobId);
            }
            
            @Override
            public BlobReference read(final ByteBuffer byteBuffer) {
                final byte[] dst = new byte[DataUtils.readVarInt(byteBuffer)];
                byteBuffer.get(dst);
                return new BlobReference(dst, DataUtils.readVarLong(byteBuffer));
            }
            
            @Override
            public BlobReference[] createStorage(final int n) {
                return new BlobReference[n];
            }
            
            static {
                INSTANCE = new Type();
            }
        }
    }
    
    public static final class BlobMeta
    {
        public final byte[] streamStoreId;
        final int tableId;
        final long byteCount;
        final long hash;
        
        public BlobMeta(final byte[] streamStoreId, final int tableId, final long byteCount, final long hash) {
            this.streamStoreId = streamStoreId;
            this.tableId = tableId;
            this.byteCount = byteCount;
            this.hash = hash;
        }
        
        public static final class Type extends BasicDataType<BlobMeta>
        {
            public static final Type INSTANCE;
            
            private Type() {
            }
            
            @Override
            public int getMemory(final BlobMeta blobMeta) {
                return blobMeta.streamStoreId.length + 20;
            }
            
            @Override
            public void write(final WriteBuffer writeBuffer, final BlobMeta blobMeta) {
                writeBuffer.putVarInt(blobMeta.streamStoreId.length);
                writeBuffer.put(blobMeta.streamStoreId);
                writeBuffer.putVarInt(blobMeta.tableId);
                writeBuffer.putVarLong(blobMeta.byteCount);
                writeBuffer.putLong(blobMeta.hash);
            }
            
            @Override
            public BlobMeta read(final ByteBuffer byteBuffer) {
                final byte[] dst = new byte[DataUtils.readVarInt(byteBuffer)];
                byteBuffer.get(dst);
                return new BlobMeta(dst, DataUtils.readVarInt(byteBuffer), DataUtils.readVarLong(byteBuffer), byteBuffer.getLong());
            }
            
            @Override
            public BlobMeta[] createStorage(final int n) {
                return new BlobMeta[n];
            }
            
            static {
                INSTANCE = new Type();
            }
        }
    }
    
    private static final class LobRemovalInfo
    {
        final long version;
        final long lobId;
        final int mapId;
        
        LobRemovalInfo(final long version, final long lobId, final int mapId) {
            this.version = version;
            this.lobId = lobId;
            this.mapId = mapId;
        }
    }
}
