// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.api;

public interface JavaObjectSerializer
{
    byte[] serialize(final Object p0) throws Exception;
    
    Object deserialize(final byte[] p0) throws Exception;
}
