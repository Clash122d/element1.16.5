// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.io.OutputStream;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Map;

public class StreamStore
{
    private final Map<Long, byte[]> map;
    private int minBlockSize;
    private int maxBlockSize;
    private final AtomicLong nextKey;
    private final AtomicReference<byte[]> nextBuffer;
    
    public StreamStore(final Map<Long, byte[]> map) {
        this.minBlockSize = 256;
        this.maxBlockSize = 262144;
        this.nextKey = new AtomicLong();
        this.nextBuffer = new AtomicReference<byte[]>();
        this.map = map;
    }
    
    public Map<Long, byte[]> getMap() {
        return this.map;
    }
    
    public void setNextKey(final long newValue) {
        this.nextKey.set(newValue);
    }
    
    public long getNextKey() {
        return this.nextKey.get();
    }
    
    public void setMinBlockSize(final int minBlockSize) {
        this.minBlockSize = minBlockSize;
    }
    
    public int getMinBlockSize() {
        return this.minBlockSize;
    }
    
    public void setMaxBlockSize(final int maxBlockSize) {
        this.maxBlockSize = maxBlockSize;
    }
    
    public long getMaxBlockSize() {
        return this.maxBlockSize;
    }
    
    public byte[] put(final InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int n = 0;
        try {
            while (!this.put(byteArrayOutputStream, inputStream, n)) {
                if (byteArrayOutputStream.size() > this.maxBlockSize / 2) {
                    byteArrayOutputStream = this.putIndirectId(byteArrayOutputStream);
                    ++n;
                }
            }
        }
        catch (final IOException ex) {
            this.remove(byteArrayOutputStream.toByteArray());
            throw ex;
        }
        if (byteArrayOutputStream.size() > this.minBlockSize * 2) {
            byteArrayOutputStream = this.putIndirectId(byteArrayOutputStream);
        }
        return byteArrayOutputStream.toByteArray();
    }
    
    private boolean put(final ByteArrayOutputStream byteArrayOutputStream, final InputStream inputStream, final int n) throws IOException {
        if (n > 0) {
            final ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            while (true) {
                final boolean put = this.put(byteArrayOutputStream2, inputStream, n - 1);
                if (byteArrayOutputStream2.size() > this.maxBlockSize / 2) {
                    this.putIndirectId(byteArrayOutputStream2).writeTo(byteArrayOutputStream);
                    return put;
                }
                if (put) {
                    byteArrayOutputStream2.writeTo(byteArrayOutputStream);
                    return true;
                }
            }
        }
        else {
            byte[] newValue = this.nextBuffer.getAndSet(null);
            if (newValue == null) {
                newValue = new byte[this.maxBlockSize];
            }
            final byte[] read = read(inputStream, newValue);
            if (read != newValue) {
                this.nextBuffer.set(newValue);
            }
            final int length = read.length;
            if (length == 0) {
                return true;
            }
            final boolean b = length < this.maxBlockSize;
            if (length < this.minBlockSize) {
                byteArrayOutputStream.write(0);
                DataUtils.writeVarInt(byteArrayOutputStream, length);
                byteArrayOutputStream.write(read);
            }
            else {
                byteArrayOutputStream.write(1);
                DataUtils.writeVarInt(byteArrayOutputStream, length);
                DataUtils.writeVarLong(byteArrayOutputStream, this.writeBlock(read));
            }
            return b;
        }
    }
    
    private static byte[] read(final InputStream inputStream, final byte[] array) throws IOException {
        int n = 0;
        int i = array.length;
        while (i > 0) {
            try {
                final int read = inputStream.read(array, n, i);
                if (read < 0) {
                    return Arrays.copyOf(array, n);
                }
                n += read;
                i -= read;
                continue;
            }
            catch (final RuntimeException cause) {
                throw new IOException(cause);
            }
            break;
        }
        return array;
    }
    
    private ByteArrayOutputStream putIndirectId(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        final byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(2);
        DataUtils.writeVarLong(byteArrayOutputStream, this.length(byteArray));
        DataUtils.writeVarLong(byteArrayOutputStream, this.writeBlock(byteArray));
        return byteArrayOutputStream;
    }
    
    private long writeBlock(final byte[] array) {
        final long andIncrementNextKey = this.getAndIncrementNextKey();
        this.map.put(andIncrementNextKey, array);
        this.onStore(array.length);
        return andIncrementNextKey;
    }
    
    protected void onStore(final int n) {
    }
    
    private long getAndIncrementNextKey() {
        final long andIncrement = this.nextKey.getAndIncrement();
        if (!this.map.containsKey(andIncrement)) {
            return andIncrement;
        }
        synchronized (this) {
            long n = andIncrement;
            long n2 = Long.MAX_VALUE;
            while (n < n2) {
                final long l = n + n2 >>> 1;
                if (this.map.containsKey(l)) {
                    n = l + 1L;
                }
                else {
                    n2 = l;
                }
            }
            final long n3 = n;
            this.nextKey.set(n3 + 1L);
            return n3;
        }
    }
    
    public long getMaxBlockKey(final byte[] array) {
        long n = -1L;
        final ByteBuffer wrap = ByteBuffer.wrap(array);
        while (wrap.hasRemaining()) {
            switch (wrap.get()) {
                case 0: {
                    wrap.position();
                    continue;
                }
                case 1: {
                    DataUtils.readVarInt(wrap);
                    n = Math.max(n, DataUtils.readVarLong(wrap));
                    continue;
                }
                case 2: {
                    DataUtils.readVarLong(wrap);
                    final long maxBlockKey = this.getMaxBlockKey(this.map.get(n = DataUtils.readVarLong(wrap)));
                    if (maxBlockKey >= 0L) {
                        n = Math.max(n, maxBlockKey);
                        continue;
                    }
                    continue;
                }
                default: {
                    throw DataUtils.newIllegalArgumentException("Unsupported id {0}", Arrays.toString(array));
                }
            }
        }
        return n;
    }
    
    public void remove(final byte[] array) {
        final ByteBuffer wrap = ByteBuffer.wrap(array);
        while (wrap.hasRemaining()) {
            switch (wrap.get()) {
                case 0: {
                    wrap.position();
                    continue;
                }
                case 1: {
                    DataUtils.readVarInt(wrap);
                    this.map.remove(DataUtils.readVarLong(wrap));
                    continue;
                }
                case 2: {
                    DataUtils.readVarLong(wrap);
                    final long varLong = DataUtils.readVarLong(wrap);
                    this.remove(this.map.get(varLong));
                    this.map.remove(varLong);
                    continue;
                }
                default: {
                    throw DataUtils.newIllegalArgumentException("Unsupported id {0}", Arrays.toString(array));
                }
            }
        }
    }
    
    public static String toString(final byte[] array) {
        final StringBuilder sb = new StringBuilder();
        final ByteBuffer wrap = ByteBuffer.wrap(array);
        long lng = 0L;
        while (wrap.hasRemaining()) {
            switch (wrap.get()) {
                case 0: {
                    final int varInt = DataUtils.readVarInt(wrap);
                    wrap.position();
                    sb.append("data len=").append(varInt);
                    lng += varInt;
                    break;
                }
                case 1: {
                    final int varInt2 = DataUtils.readVarInt(wrap);
                    lng += varInt2;
                    sb.append("block ").append(DataUtils.readVarLong(wrap)).append(" len=").append(varInt2);
                    break;
                }
                case 2: {
                    final int varInt3 = DataUtils.readVarInt(wrap);
                    lng += DataUtils.readVarLong(wrap);
                    sb.append("indirect block ").append(DataUtils.readVarLong(wrap)).append(" len=").append(varInt3);
                    break;
                }
                default: {
                    sb.append("error");
                    break;
                }
            }
            sb.append(", ");
        }
        sb.append("length=").append(lng);
        return sb.toString();
    }
    
    public long length(final byte[] array) {
        final ByteBuffer wrap = ByteBuffer.wrap(array);
        long n = 0L;
        while (wrap.hasRemaining()) {
            switch (wrap.get()) {
                case 0: {
                    final int varInt = DataUtils.readVarInt(wrap);
                    wrap.position();
                    n += varInt;
                    continue;
                }
                case 1: {
                    n += DataUtils.readVarInt(wrap);
                    DataUtils.readVarLong(wrap);
                    continue;
                }
                case 2: {
                    n += DataUtils.readVarLong(wrap);
                    DataUtils.readVarLong(wrap);
                    continue;
                }
                default: {
                    throw DataUtils.newIllegalArgumentException("Unsupported id {0}", Arrays.toString(array));
                }
            }
        }
        return n;
    }
    
    public boolean isInPlace(final byte[] array) {
        final ByteBuffer wrap = ByteBuffer.wrap(array);
        while (wrap.hasRemaining()) {
            if (wrap.get() != 0) {
                return false;
            }
            wrap.position();
        }
        return true;
    }
    
    public InputStream get(final byte[] array) {
        return new Stream(this, array);
    }
    
    byte[] getBlock(final long n) {
        final byte[] array = this.map.get(n);
        if (array == null) {
            throw DataUtils.newMVStoreException(50, "Block {0} not found", n);
        }
        return array;
    }
    
    static class Stream extends InputStream
    {
        private final StreamStore store;
        private byte[] oneByteBuffer;
        private ByteBuffer idBuffer;
        private ByteArrayInputStream buffer;
        private long skip;
        private final long length;
        private long pos;
        
        Stream(final StreamStore store, final byte[] array) {
            this.store = store;
            this.length = store.length(array);
            this.idBuffer = ByteBuffer.wrap(array);
        }
        
        @Override
        public int read() throws IOException {
            byte[] oneByteBuffer = this.oneByteBuffer;
            if (oneByteBuffer == null) {
                final byte[] oneByteBuffer2 = { 0 };
                this.oneByteBuffer = oneByteBuffer2;
                oneByteBuffer = oneByteBuffer2;
            }
            return (this.read(oneByteBuffer, 0, 1) == -1) ? -1 : (oneByteBuffer[0] & 0xFF);
        }
        
        @Override
        public long skip(long min) {
            min = Math.min(this.length - this.pos, min);
            if (min == 0L) {
                return 0L;
            }
            if (this.buffer != null) {
                final long skip = this.buffer.skip(min);
                if (skip > 0L) {
                    min = skip;
                }
                else {
                    this.buffer = null;
                    this.skip += min;
                }
            }
            else {
                this.skip += min;
            }
            this.pos += min;
            return min;
        }
        
        @Override
        public void close() {
            this.buffer = null;
            this.idBuffer.position();
            this.pos = this.length;
        }
        
        @Override
        public int read(final byte[] b, final int off, final int len) throws IOException {
            if (len <= 0) {
                return 0;
            }
            while (true) {
                if (this.buffer == null) {
                    try {
                        this.buffer = this.nextBuffer();
                    }
                    catch (final MVStoreException cause) {
                        throw new IOException(DataUtils.formatMessage(50, "Block not found in id {0}", Arrays.toString(this.idBuffer.array())), cause);
                    }
                    if (this.buffer == null) {
                        return -1;
                    }
                }
                final int read = this.buffer.read(b, off, len);
                if (read > 0) {
                    this.pos += read;
                    return read;
                }
                this.buffer = null;
            }
        }
        
        private ByteArrayInputStream nextBuffer() {
            while (this.idBuffer.hasRemaining()) {
                switch (this.idBuffer.get()) {
                    case 0: {
                        final int varInt = DataUtils.readVarInt(this.idBuffer);
                        if (this.skip >= varInt) {
                            this.skip -= varInt;
                            this.idBuffer.position();
                            continue;
                        }
                        final int offset = (int)(this.idBuffer.position() + this.skip);
                        final int length = (int)(varInt - this.skip);
                        this.idBuffer.position();
                        return new ByteArrayInputStream(this.idBuffer.array(), offset, length);
                    }
                    case 1: {
                        final int varInt2 = DataUtils.readVarInt(this.idBuffer);
                        final long varLong = DataUtils.readVarLong(this.idBuffer);
                        if (this.skip >= varInt2) {
                            this.skip -= varInt2;
                            continue;
                        }
                        final byte[] block = this.store.getBlock(varLong);
                        final int offset2 = (int)this.skip;
                        this.skip = 0L;
                        return new ByteArrayInputStream(block, offset2, block.length - offset2);
                    }
                    case 2: {
                        final long varLong2 = DataUtils.readVarLong(this.idBuffer);
                        final long varLong3 = DataUtils.readVarLong(this.idBuffer);
                        if (this.skip >= varLong2) {
                            this.skip -= varLong2;
                            continue;
                        }
                        final byte[] block2 = this.store.getBlock(varLong3);
                        final ByteBuffer allocate = ByteBuffer.allocate(block2.length + this.idBuffer.limit() - this.idBuffer.position());
                        allocate.put(block2);
                        allocate.put(this.idBuffer);
                        allocate.flip();
                        this.idBuffer = allocate;
                        return this.nextBuffer();
                    }
                    default: {
                        throw DataUtils.newIllegalArgumentException("Unsupported id {0}", Arrays.toString(this.idBuffer.array()));
                    }
                }
            }
            return null;
        }
    }
}
