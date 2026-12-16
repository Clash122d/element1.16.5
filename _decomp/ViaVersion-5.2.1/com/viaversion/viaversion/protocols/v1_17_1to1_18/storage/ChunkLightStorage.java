// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_17_1to1_18.storage;

import com.viaversion.viaversion.api.minecraft.ChunkPosition;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;
import com.viaversion.viaversion.api.connection.StorableObject;

public final class ChunkLightStorage implements StorableObject
{
    private final Map<Long, ChunkLight> lightPackets;
    private final Set<Long> loadedChunks;
    
    public ChunkLightStorage() {
        this.lightPackets = new HashMap<Long, ChunkLight>();
        this.loadedChunks = new HashSet<Long>();
    }
    
    public void storeLight(final int x, final int z, final ChunkLight chunkLight) {
        this.lightPackets.put(ChunkPosition.chunkKey(x, z), chunkLight);
    }
    
    public ChunkLight removeLight(final int x, final int z) {
        return this.lightPackets.remove(ChunkPosition.chunkKey(x, z));
    }
    
    public ChunkLight getLight(final int x, final int z) {
        return this.lightPackets.get(ChunkPosition.chunkKey(x, z));
    }
    
    public boolean addLoadedChunk(final int x, final int z) {
        return this.loadedChunks.add(ChunkPosition.chunkKey(x, z));
    }
    
    public boolean isLoaded(final int x, final int z) {
        return this.loadedChunks.contains(ChunkPosition.chunkKey(x, z));
    }
    
    public void clear(final int x, final int z) {
        final long index = ChunkPosition.chunkKey(x, z);
        this.lightPackets.remove(index);
        this.loadedChunks.remove(index);
    }
    
    public void clear() {
        this.loadedChunks.clear();
        this.lightPackets.clear();
    }
    
    record ChunkLight(boolean trustEdges, long[] skyLightMask, long[] blockLightMask, long[] emptySkyLightMask, long[] emptyBlockLightMask, byte[][] skyLight, byte[][] blockLight) {}
}
