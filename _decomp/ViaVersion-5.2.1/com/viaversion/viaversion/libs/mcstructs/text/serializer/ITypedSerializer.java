// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer;

public interface ITypedSerializer<T, O>
{
    T serialize(final O p0);
    
    O deserialize(final T p0);
}
