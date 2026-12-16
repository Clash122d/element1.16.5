// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CacheHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface BasicValuedMapping extends ValueMapping, SqlExpressible
{
    default int getJdbcTypeCount() {
        return 1;
    }
    
    default JdbcMapping getJdbcMapping(final int index) {
        if (index != 0) {
            throw new IndexOutOfBoundsException(index);
        }
        return this.getJdbcMapping();
    }
    
    default JdbcMapping getSingleJdbcMapping() {
        return this.getJdbcMapping();
    }
    
    JdbcMapping getJdbcMapping();
    
    default Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.getJdbcMapping().convertToRelationalValue(value);
    }
    
    default void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        CacheHelper.addBasicValueToCacheKey(cacheKey, value, this.getJdbcMapping(), session);
    }
}
