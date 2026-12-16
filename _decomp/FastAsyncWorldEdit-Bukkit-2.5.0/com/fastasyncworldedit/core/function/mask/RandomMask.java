// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.SplittableRandom;
import com.sk89q.worldedit.function.mask.AbstractMask;

public class RandomMask extends AbstractMask implements ResettableMask
{
    private transient SplittableRandom random;
    private final double threshold;
    
    public RandomMask(final double threshold) {
        this.random = new SplittableRandom();
        this.threshold = (threshold - 0.5) * 2.147483647E9;
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        return this.random.nextInt() <= this.threshold;
    }
    
    @Override
    public void reset() {
        this.random = new SplittableRandom();
    }
    
    @Override
    public Mask copy() {
        return new RandomMask(this.threshold);
    }
}
