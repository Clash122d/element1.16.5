// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

@Deprecated(since = "6.0")
public interface Mapping
{
    Type getIdentifierType(final String p0) throws MappingException;
    
    String getIdentifierPropertyName(final String p0) throws MappingException;
    
    Type getReferencedPropertyType(final String p0, final String p1) throws MappingException;
}
