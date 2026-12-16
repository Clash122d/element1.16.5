// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.math.random.SimplexNoise;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.AbstractMask;

public class SimplexMask extends AbstractMask
{
    private final double min;
    private final double max;
    private final double scale;
    
    public SimplexMask(final double scale, final double min, final double max) {
        this.scale = scale;
        this.min = min;
        this.max = max;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        final double value = SimplexNoise.noise(vector.getBlockX() * this.scale, vector.getBlockY() * this.scale, vector.getBlockZ() * this.scale);
        return value >= this.min && value <= this.max;
    }
    
    @Override
    public Mask copy() {
        return this;
    }
}
