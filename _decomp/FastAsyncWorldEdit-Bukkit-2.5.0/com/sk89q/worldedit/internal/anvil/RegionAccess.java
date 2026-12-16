// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.anvil;

import com.sk89q.worldedit.math.BlockVector2;
import java.io.IOException;
import java.nio.file.Path;
import java.io.RandomAccessFile;

class RegionAccess implements AutoCloseable
{
    private final RandomAccessFile raf;
    private int[] offsets;
    private int[] timestamps;
    
    RegionAccess(final Path file) throws IOException {
        this(file, false);
    }
    
    RegionAccess(final Path file, final boolean preload) throws IOException {
        this.raf = new RandomAccessFile(file.toFile(), "rw");
        if (preload) {
            this.readHeaders();
        }
    }
    
    private void readHeaders() throws IOException {
        this.offsets = new int[1024];
        this.timestamps = new int[1024];
        for (int idx = 0; idx < 1024; ++idx) {
            this.offsets[idx] = this.raf.readInt();
        }
        for (int idx = 0; idx < 1024; ++idx) {
            this.timestamps[idx] = this.raf.readInt();
        }
    }
    
    private static int indexChunk(final BlockVector2 pos) {
        final int x = pos.getBlockX() & 0x1F;
        final int z = pos.getBlockZ() & 0x1F;
        return x + z * 32;
    }
    
    int getModificationTime(final BlockVector2 pos) throws IOException {
        final int idx = indexChunk(pos);
        if (this.timestamps != null) {
            return this.timestamps[idx];
        }
        this.raf.seek(idx * 4L + 4096L);
        return this.raf.readInt();
    }
    
    int getChunkSize(final BlockVector2 pos) throws IOException {
        final int idx = indexChunk(pos);
        if (this.offsets != null) {
            return this.offsets[idx] & 0xFF;
        }
        this.raf.seek(idx * 4L);
        this.raf.read();
        this.raf.read();
        this.raf.read();
        return this.raf.read();
    }
    
    void deleteChunk(final BlockVector2 pos) throws IOException {
        final int idx = indexChunk(pos);
        this.raf.seek(idx * 4L);
        this.raf.writeInt(0);
        if (this.offsets != null) {
            this.offsets[idx] = 0;
        }
    }
    
    @Override
    public void close() throws IOException {
        this.raf.close();
    }
}
