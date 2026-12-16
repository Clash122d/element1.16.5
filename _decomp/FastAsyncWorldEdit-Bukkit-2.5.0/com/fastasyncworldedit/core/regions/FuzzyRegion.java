// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.regions;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.regions.RegionOperationException;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.math.BlockVectorSet;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.regions.AbstractRegion;

public class FuzzyRegion extends AbstractRegion
{
    private final Mask mask;
    private final BlockVectorSet set;
    private int minX;
    private int minY;
    private int minZ;
    private int maxX;
    private int maxY;
    private int maxZ;
    private Extent extent;
    
    public FuzzyRegion(final World world, final Extent editSession, final Mask mask) {
        super(world);
        this.set = new BlockVectorSet();
        final int minX = Integer.MAX_VALUE;
        this.minZ = minX;
        this.minY = minX;
        this.minX = minX;
        final int maxX = Integer.MIN_VALUE;
        this.maxZ = maxX;
        this.maxY = maxX;
        this.maxX = maxX;
        this.extent = editSession;
        this.mask = mask;
    }
    
    public Mask getMask() {
        return this.mask;
    }
    
    @Override
    public int getArea() {
        return this.set.size();
    }
    
    public void select(final BlockVector3 position) {
        final RecursiveVisitor search = new RecursiveVisitor(this.mask, p -> {
            this.setMinMax(p.getBlockX(), p.getBlockY(), p.getBlockZ());
            return true;
        }, 256, this.extent.getMinY(), this.extent.getMaxY(), this.extent);
        search.setVisited(this.set);
        this.mask.test(position);
        search.visit(position);
        Operations.completeBlindly(search);
    }
    
    @Nonnull
    @Override
    public Iterator<BlockVector3> iterator() {
        return this.set.iterator();
    }
    
    private void setMinMax(final int x, final int y, final int z) {
        if (x > this.maxX) {
            this.maxX = x;
        }
        if (x < this.minX) {
            this.minX = x;
        }
        if (z > this.maxZ) {
            this.maxZ = z;
        }
        if (z < this.minZ) {
            this.minZ = z;
        }
        if (y > this.maxY) {
            this.maxY = y;
        }
        if (y < this.minY) {
            this.minY = y;
        }
    }
    
    public final void set(final int x, final int y, final int z) throws RegionOperationException {
        this.set.add(x, y, z);
        this.setMinMax(x, y, z);
    }
    
    @Override
    public boolean contains(final int x, final int y, final int z) {
        return this.set.contains(x, y, z);
    }
    
    @Override
    public BlockVector3 getMinimumPoint() {
        return BlockVector3.at(this.minX, this.minY, this.minZ);
    }
    
    @Override
    public BlockVector3 getMaximumPoint() {
        return BlockVector3.at(this.maxX, this.maxY, this.maxZ);
    }
    
    @Override
    public void expand(final BlockVector3... changes) throws RegionOperationException {
        throw new RegionOperationException(Caption.of("fawe.error.selection-expand", new Object[0]));
    }
    
    @Override
    public void contract(final BlockVector3... changes) throws RegionOperationException {
        throw new RegionOperationException(Caption.of("fawe.error.selection-contract", new Object[0]));
    }
    
    @Override
    public boolean contains(final BlockVector3 position) {
        return this.contains(position.getBlockX(), position.getBlockY(), position.getBlockZ());
    }
    
    @Override
    public void shift(final BlockVector3 change) throws RegionOperationException {
        throw new RegionOperationException(Caption.of("fawe.error.selection-shift", new Object[0]));
    }
    
    public void setExtent(final EditSession extent) {
        this.extent = extent;
    }
    
    @Override
    public boolean containsEntireCuboid(final int bx, final int tx, final int by, final int ty, final int bz, final int tz) {
        return false;
    }
}
