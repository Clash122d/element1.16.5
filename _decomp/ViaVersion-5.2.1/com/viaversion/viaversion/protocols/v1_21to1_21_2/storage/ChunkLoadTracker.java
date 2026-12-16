// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21to1_21_2.storage;

import com.viaversion.viaversion.api.minecraft.ChunkPosition;
import java.util.HashSet;
import java.util.Set;
import com.viaversion.viaversion.api.connection.StorableObject;

public class ChunkLoadTracker implements StorableObject
{
    private final Set<Long> loadedChunks;
    
    public ChunkLoadTracker() {
        this.loadedChunks = new HashSet<Long>();
    }
    
    public void addChunk(final int x, final int z) {
        this.loadedChunks.add(ChunkPosition.chunkKey(x, z));
    }
    
    public void removeChunk(final int x, final int z) {
        this.loadedChunks.remove(ChunkPosition.chunkKey(x, z));
    }
    
    public boolean isChunkLoaded(final int x, final int z) {
        return this.loadedChunks.contains(ChunkPosition.chunkKey(x, z));
    }
    
    public void clear() {
        this.loadedChunks.clear();
    }
}
