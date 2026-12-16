// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableLongToIntFunction<E extends Throwable>
{
    public static final FailableLongToIntFunction NOP = t -> 0;
    
    default <E extends Throwable> FailableLongToIntFunction<E> nop() {
        return FailableLongToIntFunction.NOP;
    }
    
    int applyAsInt(final long p0) throws E, Throwable;
}
