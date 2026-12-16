// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableIntToDoubleFunction<E extends Throwable>
{
    public static final FailableIntToDoubleFunction NOP = t -> 0.0;
    
    default <E extends Throwable> FailableIntToDoubleFunction<E> nop() {
        return FailableIntToDoubleFunction.NOP;
    }
    
    double applyAsDouble(final int p0) throws E, Throwable;
}
