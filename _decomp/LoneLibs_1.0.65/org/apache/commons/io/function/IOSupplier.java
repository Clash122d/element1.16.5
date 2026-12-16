// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.io.function;

import java.io.IOException;

@FunctionalInterface
public interface IOSupplier<T>
{
    T get() throws IOException;
}
