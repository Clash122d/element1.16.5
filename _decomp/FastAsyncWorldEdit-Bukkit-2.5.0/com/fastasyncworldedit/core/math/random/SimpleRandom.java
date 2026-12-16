// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.random;

public interface SimpleRandom
{
    double nextDouble(final int x, final int y, final int z);
    
    default int nextInt(final int x, final int y, final int z, final int bound) {
        final double val = this.nextDouble(x, y, z);
        return (int)(val * bound);
    }
}
