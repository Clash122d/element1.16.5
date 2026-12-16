// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableToLongBiFunction<T, U, E extends Throwable>
{
    public static final FailableToLongBiFunction NOP = (t, u) -> 0L;
    
    default <T, U, E extends Throwable> FailableToLongBiFunction<T, U, E> nop() {
        return FailableToLongBiFunction.NOP;
    }
    
    long applyAsLong(final T p0, final U p1) throws E, Throwable;
}
