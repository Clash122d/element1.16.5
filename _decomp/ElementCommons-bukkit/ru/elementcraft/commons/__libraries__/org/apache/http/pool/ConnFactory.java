// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.pool;

import java.io.IOException;

public interface ConnFactory<T, C>
{
    C create(final T p0) throws IOException;
}
