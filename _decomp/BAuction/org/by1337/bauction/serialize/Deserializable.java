// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.serialize;

import java.io.IOException;

@FunctionalInterface
public interface Deserializable<T>
{
    T deserialize(final byte[] arr) throws IOException;
}
