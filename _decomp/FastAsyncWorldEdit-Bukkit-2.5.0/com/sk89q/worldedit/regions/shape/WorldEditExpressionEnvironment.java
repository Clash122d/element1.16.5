// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.regions.shape;

import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.internal.expression.ExpressionEnvironment;

public class WorldEditExpressionEnvironment implements ExpressionEnvironment
{
    private final Vector3 unit;
    private final Vector3 zero2;
    private Vector3 current;
    private final Extent extent;
    
    public WorldEditExpressionEnvironment(final EditSession editSession, final Vector3 unit, final Vector3 zero) {
        this((Extent)editSession, unit, zero);
    }
    
    public WorldEditExpressionEnvironment(final Extent extent, final Vector3 unit, final Vector3 zero) {
        this.current = new MutableVector3(Vector3.ZERO);
        this.extent = extent;
        this.unit = unit;
        this.zero2 = zero.add(0.5, 0.5, 0.5);
    }
    
    public BlockVector3 toWorld(final double x, final double y, final double z) {
        return Vector3.at(x, y, z).multiply(this.unit).add(this.zero2).toBlockPoint();
    }
    
    @Override
    public int getBlockType(final double x, final double y, final double z) {
        return this.extent.getBlock(this.toWorld(x, y, z)).getBlockType().getLegacyCombinedId() >> 4;
    }
    
    @Override
    public int getBlockData(final double x, final double y, final double z) {
        return this.extent.getBlock(this.toWorld(x, y, z)).getBlockType().getLegacyCombinedId() & 0xF;
    }
    
    @Override
    public int getBlockTypeAbs(final double x, final double y, final double z) {
        return this.extent.getBlock(BlockVector3.at(x, y, z)).getBlockType().getLegacyCombinedId() >> 4;
    }
    
    @Override
    public int getBlockDataAbs(final double x, final double y, final double z) {
        return this.extent.getBlock(this.toWorld(x, y, z)).getBlockType().getLegacyCombinedId() & 0xF;
    }
    
    @Override
    public int getBlockTypeRel(final double x, final double y, final double z) {
        return this.extent.getBlock(this.toWorldRel(x, y, z).toBlockPoint()).getBlockType().getLegacyCombinedId() >> 4;
    }
    
    @Override
    public int getBlockDataRel(final double x, final double y, final double z) {
        return this.extent.getBlock(this.toWorld(x, y, z)).getBlockType().getLegacyCombinedId() & 0xF;
    }
    
    public void setCurrentBlock(final int x, final int y, final int z) {
        this.current.setComponents(x, y, z);
    }
    
    public Vector3 toWorldRel(final double x, final double y, final double z) {
        return this.current.add(x, y, z);
    }
    
    public void setCurrentBlock(final Vector3 current) {
        this.current = current;
    }
}
