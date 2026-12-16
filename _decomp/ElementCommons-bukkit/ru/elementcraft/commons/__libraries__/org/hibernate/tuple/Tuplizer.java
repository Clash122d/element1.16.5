// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;

@Deprecated
public interface Tuplizer
{
    Object getPropertyValue(final Object p0, final int p1);
    
    Class<?> getMappedClass();
    
    Getter getGetter(final int p0);
}
