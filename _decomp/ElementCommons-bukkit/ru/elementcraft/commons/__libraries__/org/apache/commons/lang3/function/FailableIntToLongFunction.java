// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableIntToLongFunction<E extends Throwable>
{
    public static final FailableIntToLongFunction NOP = t -> 0L;
    
    default <E extends Throwable> FailableIntToLongFunction<E> nop() {
        return FailableIntToLongFunction.NOP;
    }
    
    long applyAsLong(final int p0) throws E, Throwable;
}
