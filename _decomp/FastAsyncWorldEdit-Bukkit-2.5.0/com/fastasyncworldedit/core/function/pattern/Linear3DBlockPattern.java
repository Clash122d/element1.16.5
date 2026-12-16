// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class Linear3DBlockPattern extends AbstractPattern
{
    private final Pattern[] patternsArray;
    private final int xScale;
    private final int yScale;
    private final int zScale;
    
    public Linear3DBlockPattern(final Pattern[] patterns, final int xScale, final int yScale, final int zScale) {
        this.patternsArray = patterns;
        this.xScale = xScale;
        this.yScale = yScale;
        this.zScale = zScale;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        int index = (position.getBlockX() / this.xScale + position.getBlockY() / this.yScale + position.getBlockZ() / this.zScale) % this.patternsArray.length;
        if (index < 0) {
            index += this.patternsArray.length;
        }
        return this.patternsArray[index].applyBlock(position);
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        int index = (get.getBlockX() / this.xScale + get.getBlockY() / this.yScale + get.getBlockZ() / this.zScale) % this.patternsArray.length;
        if (index < 0) {
            index += this.patternsArray.length;
        }
        return this.patternsArray[index].apply(extent, get, set);
    }
}
