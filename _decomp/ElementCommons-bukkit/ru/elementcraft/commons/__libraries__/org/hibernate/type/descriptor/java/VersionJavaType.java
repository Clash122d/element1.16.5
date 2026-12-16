// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface VersionJavaType<T> extends JavaType<T>
{
    T seed(final Long p0, final Integer p1, final Integer p2, final SharedSessionContractImplementor p3);
    
    T next(final T p0, final Long p1, final Integer p2, final Integer p3, final SharedSessionContractImplementor p4);
}
