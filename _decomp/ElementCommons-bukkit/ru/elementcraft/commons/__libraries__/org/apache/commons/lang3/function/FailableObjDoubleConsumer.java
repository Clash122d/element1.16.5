// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableObjDoubleConsumer<T, E extends Throwable>
{
    public static final FailableObjDoubleConsumer NOP = (t, u) -> {};
    
    default <T, E extends Throwable> FailableObjDoubleConsumer<T, E> nop() {
        return FailableObjDoubleConsumer.NOP;
    }
    
    void accept(final T p0, final double p1) throws E, Throwable;
}
