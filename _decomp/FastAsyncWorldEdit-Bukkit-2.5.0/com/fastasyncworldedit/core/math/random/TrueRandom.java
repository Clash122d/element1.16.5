// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.random;

import java.util.SplittableRandom;

public class TrueRandom implements SimpleRandom
{
    private final SplittableRandom random;
    
    public TrueRandom() {
        this.random = new SplittableRandom();
    }
    
    @Override
    public double nextDouble(final int x, final int y, final int z) {
        return this.random.nextDouble();
    }
    
    @Override
    public int nextInt(final int x, final int y, final int z, final int len) {
        return this.random.nextInt(len);
    }
}
