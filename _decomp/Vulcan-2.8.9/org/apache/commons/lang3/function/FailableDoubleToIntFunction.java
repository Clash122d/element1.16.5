// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableDoubleToIntFunction<E extends Throwable>
{
    public static final FailableDoubleToIntFunction NOP = t -> 0;
    
    default <E extends Throwable> FailableDoubleToIntFunction<E> nop() {
        return FailableDoubleToIntFunction.NOP;
    }
    
    int applyAsInt(final double p0) throws E, Throwable;
}
