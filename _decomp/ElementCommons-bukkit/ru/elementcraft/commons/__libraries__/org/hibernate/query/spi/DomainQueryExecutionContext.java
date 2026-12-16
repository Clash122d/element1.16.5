// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;

public interface DomainQueryExecutionContext
{
    QueryOptions getQueryOptions();
    
    QueryParameterBindings getQueryParameterBindings();
    
    Callback getCallback();
    
    default boolean hasCallbackActions() {
        final Callback callback = this.getCallback();
        return callback != null && callback.hasAfterLoadActions();
    }
    
    SharedSessionContractImplementor getSession();
    
    default Class<?> getResultType() {
        return null;
    }
}
