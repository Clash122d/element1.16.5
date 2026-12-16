// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableToIntFunction<T, E extends Throwable>
{
    public static final FailableToIntFunction NOP = t -> 0;
    
    default <T, E extends Throwable> FailableToIntFunction<T, E> nop() {
        return FailableToIntFunction.NOP;
    }
    
    int applyAsInt(final T p0) throws E, Throwable;
}
