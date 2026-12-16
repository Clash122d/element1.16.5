// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;

public interface JavaTypedExpressible<T>
{
    JavaType<T> getExpressibleJavaType();
    
    void addToCacheKey(final MutableCacheKeyBuilder p0, final Object p1, final SharedSessionContractImplementor p2);
}
