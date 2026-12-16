// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.function;

@FunctionalInterface
public interface FailableDoubleSupplier<E extends Throwable>
{
    double getAsDouble() throws E, Throwable;
}
