// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.niomem;

import java.util.Map;
import java.util.LinkedHashMap;
import java.util.function.Supplier;
import java.util.concurrent.locks.Lock;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.nio.channels.NonWritableChannelException;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.h2.compress.CompressLZF;
import java.nio.ByteBuffer;

class FileNioMemData
{
    private static final int CACHE_MIN_SIZE = 8;
    private static final int BLOCK_SIZE_SHIFT = 16;
    private static final int BLOCK_SIZE = 65536;
    private static final int BLOCK_SIZE_MASK = 65535;
    private static final ByteBuffer COMPRESSED_EMPTY_BLOCK;
    private static final ThreadLocal<CompressLZF> LZF_THREAD_LOCAL;
    private static final ThreadLocal<byte[]> COMPRESS_OUT_BUF_THREAD_LOCAL;
    final int nameHashCode;
    private final CompressLaterCache<CompressItem, CompressItem> compressLaterCache;
    private String name;
    private final boolean compress;
    private final float compressLaterCachePercent;
    private volatile long length;
    private AtomicReference<ByteBuffer>[] buffers;
    private long lastModified;
    private boolean isReadOnly;
    private boolean isLockedExclusive;
    private int sharedLockCount;
    private final ReentrantReadWriteLock rwLock;
    
    FileNioMemData(final String name, final boolean compress, final float compressLaterCachePercent) {
        this.compressLaterCache = new CompressLaterCache<CompressItem, CompressItem>(8);
        this.rwLock = new ReentrantReadWriteLock();
        this.name = name;
        this.nameHashCode = name.hashCode();
        this.compress = compress;
        this.compressLaterCachePercent = compressLaterCachePercent;
        this.buffers = new AtomicReference[0];
        this.lastModified = System.currentTimeMillis();
    }
    
    synchronized boolean lockExclusive() {
        return this.sharedLockCount <= 0 && !this.isLockedExclusive && (this.isLockedExclusive = true);
    }
    
    synchronized boolean lockShared() {
        if (this.isLockedExclusive) {
            return false;
        }
        ++this.sharedLockCount;
        return true;
    }
    
    synchronized void unlock() {
        if (this.isLockedExclusive) {
            this.isLockedExclusive = false;
        }
        else {
            this.sharedLockCount = Math.max(0, this.sharedLockCount - 1);
        }
    }
    
    private void addToCompressLaterCache(final int n) {
        final CompressItem compressItem = new CompressItem(this, n);
        this.compressLaterCache.put(compressItem, compressItem);
    }
    
    private ByteBuffer expandPage(final int n) {
        final ByteBuffer expectedValue = this.buffers[n].get();
        if (expectedValue.capacity() == 65536) {
            return expectedValue;
        }
        synchronized (expectedValue) {
            if (expectedValue.capacity() == 65536) {
                return expectedValue;
            }
            final ByteBuffer allocateDirect = ByteBuffer.allocateDirect(65536);
            if (expectedValue != FileNioMemData.COMPRESSED_EMPTY_BLOCK) {
                expectedValue.position();
                CompressLZF.expand(expectedValue, allocateDirect);
            }
            this.buffers[n].compareAndSet(expectedValue, allocateDirect);
            return allocateDirect;
        }
    }
    
    void compressPage(final int n) {
        final ByteBuffer expectedValue = this.buffers[n].get();
        synchronized (expectedValue) {
            if (expectedValue.capacity() != 65536) {
                return;
            }
            final byte[] src = FileNioMemData.COMPRESS_OUT_BUF_THREAD_LOCAL.get();
            final int compress = FileNioMemData.LZF_THREAD_LOCAL.get().compress(expectedValue, 0, src, 0);
            final ByteBuffer allocateDirect = ByteBuffer.allocateDirect(compress);
            allocateDirect.put(src, 0, compress);
            this.buffers[n].compareAndSet(expectedValue, allocateDirect);
        }
    }
    
    void touch(final boolean b) {
        if (this.isReadOnly || b) {
            throw new NonWritableChannelException();
        }
        this.lastModified = System.currentTimeMillis();
    }
    
    long length() {
        return this.length;
    }
    
    void truncate(final long n) {
        this.rwLock.writeLock().lock();
        try {
            this.changeLength(n);
            if (MathUtils.roundUpLong(n, 65536L) != n) {
                final int n2 = (int)(n >>> 16);
                final ByteBuffer expandPage = this.expandPage(n2);
                for (int i = (int)(n & 0xFFFFL); i < 65536; ++i) {
                    expandPage.put(i, (byte)0);
                }
                if (this.compress) {
                    this.addToCompressLaterCache(n2);
                }
            }
        }
        finally {
            this.rwLock.writeLock().unlock();
        }
    }
    
    private void changeLength(long roundUpLong) {
        this.length = roundUpLong;
        roundUpLong = MathUtils.roundUpLong(roundUpLong, 65536L);
        final int n = (int)(roundUpLong >>> 16);
        if (n != this.buffers.length) {
            final AtomicReference[] buffers = new AtomicReference[n];
            System.arraycopy(this.buffers, 0, buffers, 0, Math.min(this.buffers.length, buffers.length));
            for (int i = this.buffers.length; i < n; ++i) {
                buffers[i] = new AtomicReference((V)FileNioMemData.COMPRESSED_EMPTY_BLOCK);
            }
            this.buffers = buffers;
        }
        this.compressLaterCache.setCacheSize(Math.max(8, (int)(n * this.compressLaterCachePercent / 100.0f)));
    }
    
    long readWrite(long n, final ByteBuffer byteBuffer, int n2, int i, final boolean b) {
        final Lock lock = b ? this.rwLock.writeLock() : this.rwLock.readLock();
        lock.lock();
        try {
            final long n3 = n + i;
            if (n3 > this.length) {
                if (b) {
                    this.changeLength(n3);
                }
                else {
                    i = (int)(this.length - n);
                }
            }
            while (i > 0) {
                final int n4 = (int)Math.min(i, 65536L - (n & 0xFFFFL));
                final int n5 = (int)(n >>> 16);
                final ByteBuffer expandPage = this.expandPage(n5);
                final int n6 = (int)(n & 0xFFFFL);
                if (b) {
                    final ByteBuffer slice = byteBuffer.slice();
                    final ByteBuffer duplicate = expandPage.duplicate();
                    slice.position();
                    slice.limit();
                    duplicate.position();
                    duplicate.put(slice);
                }
                else {
                    final ByteBuffer duplicate2 = expandPage.duplicate();
                    duplicate2.position();
                    duplicate2.limit();
                    final int position = byteBuffer.position();
                    byteBuffer.position();
                    byteBuffer.put(duplicate2);
                    byteBuffer.position();
                }
                if (this.compress) {
                    this.addToCompressLaterCache(n5);
                }
                n2 += n4;
                n += n4;
                i -= n4;
            }
            return n;
        }
        finally {
            lock.unlock();
        }
    }
    
    void setName(final String name) {
        this.name = name;
    }
    
    String getName() {
        return this.name;
    }
    
    long getLastModified() {
        return this.lastModified;
    }
    
    boolean canWrite() {
        return !this.isReadOnly;
    }
    
    boolean setReadOnly() {
        return this.isReadOnly = true;
    }
    
    static {
        LZF_THREAD_LOCAL = ThreadLocal.withInitial((Supplier<? extends CompressLZF>)CompressLZF::new);
        COMPRESS_OUT_BUF_THREAD_LOCAL = ThreadLocal.withInitial(() -> new byte[131072]);
        final byte[] array = new byte[65536];
        final byte[] src = new byte[131072];
        final int compress = new CompressLZF().compress(array, 0, 65536, src, 0);
        (COMPRESSED_EMPTY_BLOCK = ByteBuffer.allocateDirect(compress)).put(src, 0, compress);
    }
    
    static class CompressLaterCache<K, V> extends LinkedHashMap<K, V>
    {
        private static final long serialVersionUID = 1L;
        private int size;
        
        CompressLaterCache(final int n) {
            super(n, 0.75f, true);
            this.size = n;
        }
        
        @Override
        public synchronized V put(final K key, final V value) {
            return super.put(key, value);
        }
        
        @Override
        protected boolean removeEldestEntry(final Map.Entry<K, V> entry) {
            if (this.size() < this.size) {
                return false;
            }
            final CompressItem compressItem = (CompressItem)entry.getKey();
            compressItem.data.compressPage(compressItem.page);
            return true;
        }
        
        public void setCacheSize(final int size) {
            this.size = size;
        }
    }
    
    static class CompressItem
    {
        public final FileNioMemData data;
        public final int page;
        
        public CompressItem(final FileNioMemData data, final int page) {
            this.data = data;
            this.page = page;
        }
        
        @Override
        public int hashCode() {
            return this.page ^ this.data.nameHashCode;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o instanceof CompressItem) {
                final CompressItem compressItem = (CompressItem)o;
                return compressItem.data == this.data && compressItem.page == this.page;
            }
            return false;
        }
    }
}
