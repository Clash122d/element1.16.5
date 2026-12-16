// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import java.nio.ByteBuffer;

public class WriteBuffer
{
    private static final int MAX_REUSE_CAPACITY = 4194304;
    private static final int MIN_GROW = 1048576;
    private ByteBuffer reuse;
    private ByteBuffer buff;
    
    public WriteBuffer(final int capacity) {
        this.reuse = ByteBuffer.allocate(capacity);
        this.buff = this.reuse;
    }
    
    public WriteBuffer() {
        this(1048576);
    }
    
    public WriteBuffer putVarInt(final int n) {
        DataUtils.writeVarInt(this.ensureCapacity(5), n);
        return this;
    }
    
    public WriteBuffer putVarLong(final long n) {
        DataUtils.writeVarLong(this.ensureCapacity(10), n);
        return this;
    }
    
    public WriteBuffer putStringData(final String s, final int n) {
        DataUtils.writeStringData(this.ensureCapacity(3 * n), s, n);
        return this;
    }
    
    public WriteBuffer put(final byte b) {
        this.ensureCapacity(1).put(b);
        return this;
    }
    
    public WriteBuffer putChar(final char c) {
        this.ensureCapacity(2).putChar(c);
        return this;
    }
    
    public WriteBuffer putShort(final short n) {
        this.ensureCapacity(2).putShort(n);
        return this;
    }
    
    public WriteBuffer putInt(final int n) {
        this.ensureCapacity(4).putInt(n);
        return this;
    }
    
    public WriteBuffer putLong(final long n) {
        this.ensureCapacity(8).putLong(n);
        return this;
    }
    
    public WriteBuffer putFloat(final float n) {
        this.ensureCapacity(4).putFloat(n);
        return this;
    }
    
    public WriteBuffer putDouble(final double n) {
        this.ensureCapacity(8).putDouble(n);
        return this;
    }
    
    public WriteBuffer put(final byte[] src) {
        this.ensureCapacity(src.length).put(src);
        return this;
    }
    
    public WriteBuffer put(final byte[] src, final int offset, final int length) {
        this.ensureCapacity(length).put(src, offset, length);
        return this;
    }
    
    public WriteBuffer put(final ByteBuffer src) {
        this.ensureCapacity(src.remaining()).put(src);
        return this;
    }
    
    public WriteBuffer limit(final int n) {
        this.ensureCapacity(n - this.buff.position()).limit();
        return this;
    }
    
    public int capacity() {
        return this.buff.capacity();
    }
    
    public WriteBuffer position(final int n) {
        this.buff.position();
        return this;
    }
    
    public int limit() {
        return this.buff.limit();
    }
    
    public int position() {
        return this.buff.position();
    }
    
    public WriteBuffer get(final byte[] dst) {
        this.buff.get(dst);
        return this;
    }
    
    public WriteBuffer putInt(final int n, final int n2) {
        this.buff.putInt(n, n2);
        return this;
    }
    
    public WriteBuffer putShort(final int n, final short n2) {
        this.buff.putShort(n, n2);
        return this;
    }
    
    public WriteBuffer clear() {
        if (this.buff.limit() > 4194304) {
            this.buff = this.reuse;
        }
        else if (this.buff != this.reuse) {
            this.reuse = this.buff;
        }
        this.buff.clear();
        return this;
    }
    
    public ByteBuffer getBuffer() {
        return this.buff;
    }
    
    private ByteBuffer ensureCapacity(final int n) {
        if (this.buff.remaining() < n) {
            this.grow(n);
        }
        return this.buff;
    }
    
    private void grow(final int n) {
        final ByteBuffer buff = this.buff;
        final int n2 = n - buff.remaining();
        final int i = (int)Math.min(2147483647L, buff.capacity() + Math.max(buff.capacity() / 2, (long)Math.max(n2, 1048576)));
        if (i < n2) {
            throw new OutOfMemoryError("Capacity: " + i + " needed: " + n2);
        }
        try {
            this.buff = ByteBuffer.allocate(i);
        }
        catch (final OutOfMemoryError outOfMemoryError) {
            throw new OutOfMemoryError("Capacity: " + i);
        }
        buff.flip();
        this.buff.put(buff);
        if (i <= 4194304) {
            this.reuse = this.buff;
        }
    }
}
