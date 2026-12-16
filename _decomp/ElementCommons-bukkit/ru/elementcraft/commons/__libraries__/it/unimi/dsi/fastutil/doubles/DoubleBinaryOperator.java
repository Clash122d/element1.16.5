// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.function.BinaryOperator;

@FunctionalInterface
public interface DoubleBinaryOperator extends BinaryOperator<Double>, java.util.function.DoubleBinaryOperator
{
    double apply(final double p0, final double p1);
    
    @Deprecated
    default double applyAsDouble(final double x, final double y) {
        return this.apply(x, y);
    }
    
    @Deprecated
    default Double apply(final Double x, final Double y) {
        return this.apply((double)x, (double)y);
    }
}
