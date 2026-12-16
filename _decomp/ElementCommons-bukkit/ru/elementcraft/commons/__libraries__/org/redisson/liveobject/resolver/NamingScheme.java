// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface NamingScheme
{
    String getNamePattern(final Class<?> p0);
    
    String getName(final Class<?> p0, final Object p1);
    
    String getIndexName(final Class<?> p0, final String p1);
    
    String getFieldReferenceName(final Class<?> p0, final Object p1, final Class<?> p2, final String p3);
    
    Object resolveId(final String p0);
    
    Codec getCodec();
}
