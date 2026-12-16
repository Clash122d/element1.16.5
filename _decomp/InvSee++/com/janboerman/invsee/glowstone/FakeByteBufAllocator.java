// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.EmptyByteBuf;
import io.netty.buffer.ByteBufAllocator;

class FakeByteBufAllocator implements ByteBufAllocator
{
    static final ByteBufAllocator INSTANCE;
    private final EmptyByteBuf buffer;
    private final CompositeByteBuf composite;
    
    private FakeByteBufAllocator() {
        this.buffer = new EmptyByteBuf(FakeByteBufAllocator.INSTANCE);
        this.composite = new CompositeByteBuf((ByteBufAllocator)this, true, 0);
    }
    
    public ByteBuf buffer() {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf buffer(final int i) {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf buffer(final int i, final int i1) {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf ioBuffer() {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf ioBuffer(final int i) {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf ioBuffer(final int i, final int i1) {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf heapBuffer() {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf heapBuffer(final int i) {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf heapBuffer(final int i, final int i1) {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf directBuffer() {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf directBuffer(final int i) {
        return (ByteBuf)this.buffer;
    }
    
    public ByteBuf directBuffer(final int i, final int i1) {
        return (ByteBuf)this.buffer;
    }
    
    public CompositeByteBuf compositeBuffer() {
        return this.composite;
    }
    
    public CompositeByteBuf compositeBuffer(final int i) {
        return this.composite;
    }
    
    public CompositeByteBuf compositeHeapBuffer() {
        return this.composite;
    }
    
    public CompositeByteBuf compositeHeapBuffer(final int i) {
        return this.composite;
    }
    
    public CompositeByteBuf compositeDirectBuffer() {
        return this.composite;
    }
    
    public CompositeByteBuf compositeDirectBuffer(final int i) {
        return this.composite;
    }
    
    public boolean isDirectBufferPooled() {
        return false;
    }
    
    public int calculateNewCapacity(final int i, final int i1) {
        return 0;
    }
    
    static {
        INSTANCE = (ByteBufAllocator)new FakeByteBufAllocator();
    }
}
