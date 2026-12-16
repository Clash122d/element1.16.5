// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableLongFunction<R, E extends Throwable>
{
    public static final FailableLongFunction NOP = t -> null;
    
    default <R, E extends Throwable> FailableLongFunction<R, E> nop() {
        return FailableLongFunction.NOP;
    }
    
    R apply(final long p0) throws E, Throwable;
}
