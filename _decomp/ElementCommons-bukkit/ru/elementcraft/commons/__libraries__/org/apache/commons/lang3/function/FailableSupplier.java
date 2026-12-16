// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableSupplier<T, E extends Throwable>
{
    public static final FailableSupplier NUL = () -> null;
    
    default <T, E extends Exception> FailableSupplier<T, E> nul() {
        return FailableSupplier.NUL;
    }
    
    T get() throws E, Throwable;
}
