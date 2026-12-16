// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.util;

@FunctionalInterface
public interface ThrowableFunction<T, R>
{
    R apply(final T p0) throws Throwable;
}
