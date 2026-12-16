// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation.packet;

import com.sk89q.jnbt.Tag;
import java.io.OutputStream;
import com.fastasyncworldedit.core.internal.io.FaweOutputStream;
import com.fastasyncworldedit.core.internal.io.FastByteArrayOutputStream;
import java.util.Map;
import java.util.HashMap;
import com.sk89q.jnbt.CompoundTag;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.FaweCache;
import com.fastasyncworldedit.core.queue.IBlocks;
import java.util.function.Supplier;
import java.util.function.Function;

public class ChunkPacket implements Function<byte[], byte[]>, Supplier<byte[]>
{
    private final boolean full;
    private final Supplier<IBlocks> chunkSupplier;
    private IBlocks chunk;
    private int chunkX;
    private int chunkZ;
    private byte[] sectionBytes;
    private Object nativePacket;
    
    public ChunkPacket(final int chunkX, final int chunkZ, final Supplier<IBlocks> chunkSupplier, final boolean replaceAllSections) {
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.chunkSupplier = chunkSupplier;
        this.full = replaceAllSections;
    }
    
    public int getChunkX() {
        return this.chunkX;
    }
    
    public int getChunkZ() {
        return this.chunkZ;
    }
    
    public synchronized void setPosition(final int chunkX, final int chunkZ) {
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.nativePacket = null;
    }
    
    public boolean isFull() {
        return this.full;
    }
    
    public IBlocks getChunk() {
        if (this.chunk == null) {
            synchronized (this) {
                if (this.chunk == null) {
                    this.chunk = this.chunkSupplier.get();
                }
            }
        }
        return this.chunk;
    }
    
    public byte[] getSectionBytes() {
        byte[] tmp = this.sectionBytes;
        if (tmp == null) {
            synchronized (this) {
                if (this.sectionBytes == null) {
                    final IBlocks tmpChunk = this.getChunk();
                    final byte[] buf = FaweCache.INSTANCE.BYTE_BUFFER_8192.get();
                    this.sectionBytes = tmpChunk.toByteArray(buf, tmpChunk.getBitMask(), this.full, Fawe.platform().isChunksStretched());
                }
                tmp = this.sectionBytes;
            }
        }
        return tmp;
    }
    
    public Object getNativePacket() {
        return this.nativePacket;
    }
    
    public void setNativePacket(final Object nativePacket) {
        this.nativePacket = nativePacket;
    }
    
    @Deprecated
    @Override
    public byte[] get() {
        return this.apply((byte[])FaweCache.INSTANCE.BYTE_BUFFER_8192.get());
    }
    
    public CompoundTag getHeightMap() {
        final HashMap<String, Object> map = new HashMap<String, Object>();
        map.put("MOTION_BLOCKING", new long[36]);
        return FaweCache.INSTANCE.asTag(map);
    }
    
    @Override
    public byte[] apply(final byte[] buffer) {
        try {
            final byte[] sectionBytes = this.getSectionBytes();
            final FastByteArrayOutputStream baos = new FastByteArrayOutputStream(buffer);
            final FaweOutputStream fos = new FaweOutputStream(baos);
            fos.writeInt(this.chunkX);
            fos.writeInt(this.chunkZ);
            fos.writeBoolean(this.full);
            fos.writeVarInt(this.getChunk().getBitMask());
            fos.writeNBT("", this.getHeightMap());
            fos.writeVarInt(sectionBytes.length);
            fos.write(sectionBytes);
            fos.writeVarInt(0);
            return baos.toByteArray();
        }
        catch (final Throwable e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
