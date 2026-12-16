// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.util.function.BinaryOperator;

@FunctionalInterface
public interface LongBinaryOperator extends BinaryOperator<Long>, java.util.function.LongBinaryOperator
{
    long apply(final long p0, final long p1);
    
    @Deprecated
    default long applyAsLong(final long x, final long y) {
        return this.apply(x, y);
    }
    
    @Deprecated
    default Long apply(final Long x, final Long y) {
        return this.apply((long)x, (long)y);
    }
}
