// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableLongToDoubleFunction<E extends Throwable>
{
    public static final FailableLongToDoubleFunction NOP = t -> 0.0;
    
    default <E extends Throwable> FailableLongToDoubleFunction<E> nop() {
        return FailableLongToDoubleFunction.NOP;
    }
    
    double applyAsDouble(final long p0) throws E, Throwable;
}
