// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface BasicValueConverter<D, R>
{
    D toDomainValue(final R p0);
    
    R toRelationalValue(final D p0);
    
    JavaType<D> getDomainJavaType();
    
    JavaType<R> getRelationalJavaType();
}
