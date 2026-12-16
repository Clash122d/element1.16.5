// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.io.function;

import java.io.IOException;

@FunctionalInterface
public interface IOSupplier<T>
{
    T get() throws IOException;
}
