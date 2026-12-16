// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import java.util.Iterator;
import java.util.Map;
import java.nio.ByteBuffer;
import java.util.TreeMap;

public class OffHeapStore extends FileStore
{
    private final TreeMap<Long, ByteBuffer> memory;
    
    public OffHeapStore() {
        this.memory = new TreeMap<Long, ByteBuffer>();
    }
    
    @Override
    public void open(final String s, final boolean b, final char[] array) {
        this.memory.clear();
    }
    
    @Override
    public String toString() {
        return this.memory.toString();
    }
    
    @Override
    public ByteBuffer readFully(final long n, final int n2) {
        final Map.Entry<Long, ByteBuffer> floorEntry = this.memory.floorEntry(n);
        if (floorEntry == null) {
            throw DataUtils.newMVStoreException(1, "Could not read from position {0}", n);
        }
        this.readCount.incrementAndGet();
        this.readBytes.addAndGet(n2);
        final ByteBuffer duplicate = floorEntry.getValue().duplicate();
        final int n3 = (int)(n - floorEntry.getKey());
        duplicate.position();
        duplicate.limit();
        return duplicate.slice();
    }
    
    @Override
    public void free(final long n, final int n2) {
        this.freeSpace.free(n, n2);
        final ByteBuffer byteBuffer = this.memory.remove(n);
        if (byteBuffer != null) {
            if (byteBuffer.remaining() != n2) {
                throw DataUtils.newMVStoreException(1, "Partial remove is not supported at position {0}", n);
            }
        }
    }
    
    @Override
    public void writeFully(final long l, final ByteBuffer src) {
        this.fileSize = Math.max(this.fileSize, l + src.remaining());
        final Map.Entry<Long, ByteBuffer> floorEntry = this.memory.floorEntry(l);
        if (floorEntry == null) {
            this.writeNewEntry(l, src);
            return;
        }
        final long longValue = floorEntry.getKey();
        final ByteBuffer byteBuffer = floorEntry.getValue();
        final int capacity = byteBuffer.capacity();
        final int remaining = src.remaining();
        if (longValue == l) {
            if (capacity != remaining) {
                throw DataUtils.newMVStoreException(1, "Could not write to position {0}; partial overwrite is not supported", l);
            }
            this.writeCount.incrementAndGet();
            this.writeBytes.addAndGet(remaining);
            byteBuffer.rewind();
            byteBuffer.put(src);
        }
        else {
            if (longValue + capacity > l) {
                throw DataUtils.newMVStoreException(1, "Could not write to position {0}; partial overwrite is not supported", l);
            }
            this.writeNewEntry(l, src);
        }
    }
    
    private void writeNewEntry(final long l, final ByteBuffer src) {
        final int remaining = src.remaining();
        this.writeCount.incrementAndGet();
        this.writeBytes.addAndGet(remaining);
        final ByteBuffer allocateDirect = ByteBuffer.allocateDirect(remaining);
        allocateDirect.put(src);
        allocateDirect.rewind();
        this.memory.put(l, allocateDirect);
    }
    
    @Override
    public void truncate(final long fileSize) {
        this.writeCount.incrementAndGet();
        if (fileSize == 0L) {
            this.fileSize = 0L;
            this.memory.clear();
            return;
        }
        this.fileSize = fileSize;
        final Iterator<Long> iterator = this.memory.keySet().iterator();
        while (iterator.hasNext()) {
            final long longValue = iterator.next();
            if (longValue < fileSize) {
                break;
            }
            if (this.memory.get(longValue).capacity() > fileSize) {
                throw DataUtils.newMVStoreException(1, "Could not truncate to {0}; partial truncate is not supported", longValue);
            }
            iterator.remove();
        }
    }
    
    @Override
    public void close() {
        this.memory.clear();
    }
    
    @Override
    public void sync() {
    }
    
    @Override
    public int getDefaultRetentionTime() {
        return 0;
    }
}
