// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.generator;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.concurrent.ThreadLocalRandom;

public abstract class GenBase
{
    private final int checkAreaSize;
    private final long seed;
    private final long worldSeed1;
    private final long worldSeed2;
    
    public GenBase(final int area) {
        this.checkAreaSize = area;
        this.seed = ThreadLocalRandom.current().nextLong();
        this.worldSeed1 = ThreadLocalRandom.current().nextLong();
        this.worldSeed2 = ThreadLocalRandom.current().nextLong();
    }
    
    public int getCheckAreaSize() {
        return this.checkAreaSize;
    }
    
    public void generate(final BlockVector2 chunkPos, final Extent chunk) throws WorldEditException {
        final int i = this.checkAreaSize;
        final int chunkX = chunkPos.getBlockX();
        final int chunkZ = chunkPos.getBlockZ();
        for (int x = chunkX - i; x <= chunkX + i; ++x) {
            for (int z = chunkZ - i; z <= chunkZ + i; ++z) {
                this.generateChunk(x, z, chunkPos, chunk);
            }
        }
    }
    
    public abstract void generateChunk(final int x, final int z, final BlockVector2 originChunk, final Extent chunk) throws WorldEditException;
}
