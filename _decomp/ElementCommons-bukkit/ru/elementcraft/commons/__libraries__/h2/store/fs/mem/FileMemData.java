// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.mem;

import java.util.Map;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.nio.channels.NonWritableChannelException;
import java.util.Arrays;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.h2.compress.CompressLZF;

class FileMemData
{
    private static final int CACHE_SIZE = 8;
    private static final int BLOCK_SIZE_SHIFT = 10;
    private static final int BLOCK_SIZE = 1024;
    private static final int BLOCK_SIZE_MASK = 1023;
    private static final CompressLZF LZF;
    private static final byte[] BUFFER;
    private static final byte[] COMPRESSED_EMPTY_BLOCK;
    private static final Cache<CompressItem, CompressItem> COMPRESS_LATER;
    private String name;
    private final int id;
    private final boolean compress;
    private volatile long length;
    private AtomicReference<byte[]>[] data;
    private long lastModified;
    private boolean isReadOnly;
    private boolean isLockedExclusive;
    private int sharedLockCount;
    
    FileMemData(final String name, final boolean compress) {
        this.name = name;
        this.id = name.hashCode();
        this.compress = compress;
        this.data = new AtomicReference[0];
        this.lastModified = System.currentTimeMillis();
    }
    
    private byte[] getPage(final int n) {
        final AtomicReference<byte[]>[] data = this.data;
        if (n >= data.length) {
            return null;
        }
        return data[n].get();
    }
    
    private void setPage(final int n, final byte[] expectedValue, final byte[] array, final boolean b) {
        final AtomicReference<byte[]>[] data = this.data;
        if (n >= data.length) {
            return;
        }
        if (b) {
            data[n].set(array);
        }
        else {
            data[n].compareAndSet(expectedValue, array);
        }
    }
    
    int getId() {
        return this.id;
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
    
    synchronized void unlock() throws IOException {
        if (this.isLockedExclusive) {
            this.isLockedExclusive = false;
        }
        else {
            if (this.sharedLockCount <= 0) {
                throw new IOException("not locked");
            }
            --this.sharedLockCount;
        }
    }
    
    private void compressLater(final int page) {
        final CompressItem compressItem = new CompressItem();
        compressItem.file = this;
        compressItem.page = page;
        synchronized (FileMemData.LZF) {
            FileMemData.COMPRESS_LATER.put(compressItem, compressItem);
        }
    }
    
    private byte[] expand(final int n) {
        final byte[] page = this.getPage(n);
        if (page.length == 1024) {
            return page;
        }
        final byte[] array = new byte[1024];
        if (page != FileMemData.COMPRESSED_EMPTY_BLOCK) {
            synchronized (FileMemData.LZF) {
                FileMemData.LZF.expand(page, 0, page.length, array, 0, 1024);
            }
        }
        this.setPage(n, page, array, false);
        return array;
    }
    
    void compress(final int n) {
        final byte[] page = this.getPage(n);
        if (page == null || page.length != 1024) {
            return;
        }
        synchronized (FileMemData.LZF) {
            final int compress = FileMemData.LZF.compress(page, 0, 1024, FileMemData.BUFFER, 0);
            if (compress <= 1024) {
                this.setPage(n, page, Arrays.copyOf(FileMemData.BUFFER, compress), false);
            }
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
        this.changeLength(n);
        if (MathUtils.roundUpLong(n, 1024L) != n) {
            final int n2 = (int)(n >>> 10);
            final byte[] expand = this.expand(n2);
            final byte[] copy = Arrays.copyOf(expand, expand.length);
            for (int i = (int)(n & 0x3FFL); i < 1024; ++i) {
                copy[i] = 0;
            }
            this.setPage(n2, expand, copy, true);
            if (this.compress) {
                this.compressLater(n2);
            }
        }
    }
    
    private void changeLength(long roundUpLong) {
        this.length = roundUpLong;
        roundUpLong = MathUtils.roundUpLong(roundUpLong, 1024L);
        final int newLength = (int)(roundUpLong >>> 10);
        if (newLength != this.data.length) {
            final AtomicReference<byte[]>[] data = Arrays.copyOf(this.data, newLength);
            for (int i = this.data.length; i < newLength; ++i) {
                data[i] = new AtomicReference<byte[]>(FileMemData.COMPRESSED_EMPTY_BLOCK);
            }
            this.data = data;
        }
    }
    
    long readWrite(long n, final byte[] array, int n2, int i, final boolean b) {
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
            final int n4 = (int)Math.min(i, 1024L - (n & 0x3FFL));
            final int n5 = (int)(n >>> 10);
            final byte[] expand = this.expand(n5);
            final int n6 = (int)(n & 0x3FFL);
            if (b) {
                final byte[] copy = Arrays.copyOf(expand, expand.length);
                System.arraycopy(array, n2, copy, n6, n4);
                this.setPage(n5, expand, copy, true);
            }
            else {
                System.arraycopy(expand, n6, array, n2, n4);
            }
            if (this.compress) {
                this.compressLater(n5);
            }
            n2 += n4;
            n += n4;
            i -= n4;
        }
        return n;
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
        LZF = new CompressLZF();
        BUFFER = new byte[2048];
        COMPRESS_LATER = new Cache<CompressItem, CompressItem>(8);
        COMPRESSED_EMPTY_BLOCK = Arrays.copyOf(FileMemData.BUFFER, FileMemData.LZF.compress(new byte[1024], 0, 1024, FileMemData.BUFFER, 0));
    }
    
    static class Cache<K, V> extends LinkedHashMap<K, V>
    {
        private static final long serialVersionUID = 1L;
        private final int size;
        
        Cache(final int n) {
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
            compressItem.file.compress(compressItem.page);
            return true;
        }
    }
    
    static class CompressItem
    {
        FileMemData file;
        int page;
        
        @Override
        public int hashCode() {
            return this.page ^ this.file.getId();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o instanceof CompressItem) {
                final CompressItem compressItem = (CompressItem)o;
                return compressItem.page == this.page && compressItem.file == this.file;
            }
            return false;
        }
    }
}
