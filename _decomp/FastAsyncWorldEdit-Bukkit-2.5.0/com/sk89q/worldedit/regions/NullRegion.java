// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions;

import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.Set;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;

public class NullRegion implements Region
{
    private World world;
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return BlockVector3.ZERO;
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return BlockVector3.ZERO;
    }
    
    @Override
    public Vector3 getCenter() {
        return Vector3.ZERO;
    }
    
    @Override
    public long getVolume() {
        return 0L;
    }
    
    @Override
    public int getWidth() {
        return 0;
    }
    
    @Override
    public int getHeight() {
        return 0;
    }
    
    @Override
    public int getLength() {
        return 0;
    }
    
    @Override
    public void expand(final BlockVector3... changes) throws RegionOperationException {
        throw new RegionOperationException(Caption.of("worldedit.selection.null.error.immutable", new Object[0]));
    }
    
    @Override
    public void contract(final BlockVector3... changes) throws RegionOperationException {
        throw new RegionOperationException(Caption.of("worldedit.selection.null.error.immutable", new Object[0]));
    }
    
    @Override
    public void shift(final BlockVector3 change) throws RegionOperationException {
        throw new RegionOperationException(Caption.of("worldedit.selection.null.error.immutable", new Object[0]));
    }
    
    @Override
    public boolean contains(final BlockVector3 position) {
        return false;
    }
    
    @Override
    public Set<BlockVector2> getChunks() {
        return Collections.emptySet();
    }
    
    @Override
    public Set<BlockVector3> getChunkCubes() {
        return Collections.emptySet();
    }
    
    @Override
    public World getWorld() {
        return this.world;
    }
    
    @Override
    public void setWorld(final World world) {
        this.world = world;
    }
    
    @Override
    public NullRegion clone() {
        return new NullRegion();
    }
    
    @Override
    public List<BlockVector2> polygonize(final int maxPoints) {
        return Collections.emptyList();
    }
    
    @Override
    public Iterator<BlockVector3> iterator() {
        return new Iterator<BlockVector3>() {
            @Override
            public boolean hasNext() {
                return false;
            }
            
            @Override
            public BlockVector3 next() {
                throw new NoSuchElementException();
            }
        };
    }
}
