// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableDoubleToLongFunction<E extends Throwable>
{
    public static final FailableDoubleToLongFunction NOP = t -> 0;
    
    default <E extends Throwable> FailableDoubleToLongFunction<E> nop() {
        return FailableDoubleToLongFunction.NOP;
    }
    
    int applyAsLong(final double p0) throws E, Throwable;
}
