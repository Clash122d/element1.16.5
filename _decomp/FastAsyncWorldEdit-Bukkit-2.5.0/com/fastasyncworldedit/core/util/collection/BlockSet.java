// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import com.sk89q.worldedit.regions.RegionOperationException;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Set;
import java.util.Iterator;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.regions.AbstractRegion;

public abstract class BlockSet extends AbstractRegion
{
    private final int chunkOffsetX;
    private final int chunkOffsetZ;
    private final int blockOffsetX;
    private final int blockOffsetZ;
    
    public BlockSet(final int offsetX, final int offsetZ) {
        super(null);
        this.chunkOffsetX = offsetX;
        this.chunkOffsetZ = offsetZ;
        this.blockOffsetX = offsetX << 4;
        this.blockOffsetZ = offsetZ << 4;
    }
    
    @Override
    public boolean contains(final Object o) {
        try {
            return this.contains((BlockVector3)o);
        }
        catch (final ClassCastException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean contains(final BlockVector3 obj) {
        return this.contains(obj.getX(), obj.getY(), obj.getZ());
    }
    
    protected final int lowestBit(final long bitBuffer) {
        final long lowBit = Long.lowestOneBit(bitBuffer);
        return Long.bitCount(lowBit - 1L);
    }
    
    protected final int highestBit(final long bitBuffer) {
        final long lowBit = Long.highestOneBit(bitBuffer);
        return Long.bitCount(lowBit - 1L);
    }
    
    @Override
    public boolean isGlobal() {
        return false;
    }
    
    public final int getBlockOffsetX() {
        return this.blockOffsetX;
    }
    
    public int getBlockOffsetZ() {
        return this.blockOffsetZ;
    }
    
    public int getChunkOffsetX() {
        return this.chunkOffsetX;
    }
    
    public int getChunkOffsetZ() {
        return this.chunkOffsetZ;
    }
    
    @Override
    public boolean add(final BlockVector3 p) {
        return this.add(p.getX(), p.getY(), p.getZ());
    }
    
    public boolean remove(final BlockVector3 p) {
        return this.remove(p.getX(), p.getY(), p.getZ());
    }
    
    @Override
    public boolean remove(final Object o) {
        try {
            return this.remove((BlockVector3)o);
        }
        catch (final ClassCastException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public abstract boolean contains(final int x, final int y, final int z);
    
    public abstract boolean add(final int x, final int y, final int z);
    
    public abstract void set(final int x, final int y, final int z);
    
    public abstract void clear(final int x, final int y, final int z);
    
    public abstract boolean remove(final int x, final int y, final int z);
    
    @Override
    public abstract Iterator<BlockVector3> iterator();
    
    @Override
    public abstract Set<BlockVector2> getChunks();
    
    @Override
    public abstract Set<BlockVector3> getChunkCubes();
    
    @Override
    public void expand(final BlockVector3... changes) throws RegionOperationException {
    }
    
    @Override
    public void contract(final BlockVector3... changes) throws RegionOperationException {
    }
}
