// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableToDoubleFunction<T, E extends Throwable>
{
    public static final FailableToDoubleFunction NOP = t -> 0.0;
    
    default <T, E extends Throwable> FailableToDoubleFunction<T, E> nop() {
        return FailableToDoubleFunction.NOP;
    }
    
    double applyAsDouble(final T p0) throws E, Throwable;
}
