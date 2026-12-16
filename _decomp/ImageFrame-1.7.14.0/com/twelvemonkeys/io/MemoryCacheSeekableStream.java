// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.io.InputStream;

public final class MemoryCacheSeekableStream extends AbstractCachedSeekableStream
{
    public MemoryCacheSeekableStream(final InputStream inputStream) {
        super(inputStream, new MemoryCache());
    }
    
    @Override
    public final boolean isCachedMemory() {
        return true;
    }
    
    @Override
    public final boolean isCachedFile() {
        return false;
    }
    
    static final class MemoryCache extends StreamCache
    {
        static final int BLOCK_SIZE = 8192;
        private final List<byte[]> cache;
        private long length;
        private long position;
        private long start;
        
        MemoryCache() {
            this.cache = new ArrayList<byte[]>();
        }
        
        private byte[] getBlock() throws IOException {
            final long n = this.position - this.start;
            if (n < 0L) {
                throw new IOException("StreamCache flushed before read position");
            }
            final long n2 = n / 8192L;
            if (n2 >= 2147483647L) {
                throw new IOException("Memory cache max size exceeded");
            }
            if (n2 >= this.cache.size()) {
                try {
                    this.cache.add(new byte[8192]);
                }
                catch (final OutOfMemoryError outOfMemoryError) {
                    throw new IOException("No more memory for cache: " + this.cache.size() * 8192);
                }
            }
            return this.cache.get((int)n2);
        }
        
        public void write(final int n) throws IOException {
            this.getBlock()[(int)(this.position % 8192L)] = (byte)n;
            ++this.position;
            if (this.position > this.length) {
                this.length = this.position;
            }
        }
        
        public void write(final byte[] array, final int n, final int n2) throws IOException {
            byte[] array2 = this.getBlock();
            for (int i = 0; i < n2; ++i) {
                final int n3 = (int)this.position % 8192;
                if (n3 == 0) {
                    array2 = this.getBlock();
                }
                array2[n3] = array[n + i];
                ++this.position;
            }
            if (this.position > this.length) {
                this.length = this.position;
            }
        }
        
        public int read() throws IOException {
            if (this.position >= this.length) {
                return -1;
            }
            final byte[] block = this.getBlock();
            final int n = (int)(this.position % 8192L);
            ++this.position;
            return block[n] & 0xFF;
        }
        
        public int read(final byte[] array, final int n, final int a) throws IOException {
            if (this.position >= this.length) {
                return -1;
            }
            final byte[] block = this.getBlock();
            final int n2 = (int)(this.position % 8192L);
            int n3;
            int i;
            for (n3 = (int)Math.min(Math.min(a, block.length - n2), this.length - this.position), i = 0; i < n3; ++i) {
                array[n + i] = block[n2 + i];
            }
            this.position += i;
            return i;
        }
        
        public void seek(final long position) throws IOException {
            if (position < this.start) {
                throw new IOException("Seek before flush position");
            }
            this.position = position;
        }
        
        public void flush(final long start) {
            for (int n = (int)(start / 8192L) - 1, i = 0; i < n; ++i) {
                this.cache.remove(0);
            }
            this.start = start;
        }
        
        @Override
        void close() throws IOException {
            this.cache.clear();
        }
        
        public long getPosition() {
            return this.position;
        }
    }
}
