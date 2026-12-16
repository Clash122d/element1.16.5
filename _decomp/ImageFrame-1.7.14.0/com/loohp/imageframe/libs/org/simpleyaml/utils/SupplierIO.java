// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.utils;

import java.io.Reader;
import java.io.InputStream;
import java.io.IOException;
import java.io.Closeable;

@FunctionalInterface
public interface SupplierIO<T extends Closeable>
{
    T get() throws IOException;
    
    public interface InputStream extends SupplierIO<java.io.InputStream>
    {
    }
    
    public interface Reader extends SupplierIO<java.io.Reader>
    {
    }
}
