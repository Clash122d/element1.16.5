// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableIntFunction<R, E extends Throwable>
{
    public static final FailableIntFunction NOP = t -> null;
    
    default <R, E extends Throwable> FailableIntFunction<R, E> nop() {
        return FailableIntFunction.NOP;
    }
    
    R apply(final int p0) throws E, Throwable;
}
