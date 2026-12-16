// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.caching;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface QueryCachePutManager
{
    void registerJdbcRow(final Object p0);
    
    @Deprecated(forRemoval = true, since = "6.6")
    void finishUp(final SharedSessionContractImplementor p0);
    
    default void finishUp(final int resultCount, final SharedSessionContractImplementor session) {
        this.finishUp(session);
    }
}
