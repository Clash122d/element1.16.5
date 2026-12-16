// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import java.io.IOException;
import java.io.InputStream;

@FunctionalInterface
public interface InputStreamSupplier
{
    InputStream get() throws IOException;
}
