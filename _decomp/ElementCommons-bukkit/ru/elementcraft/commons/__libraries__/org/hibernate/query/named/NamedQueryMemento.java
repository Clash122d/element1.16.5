// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.named;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;

public interface NamedQueryMemento
{
    String getRegistrationName();
    
    Boolean getCacheable();
    
    String getCacheRegion();
    
    CacheMode getCacheMode();
    
    FlushMode getFlushMode();
    
    Boolean getReadOnly();
    
    Integer getTimeout();
    
    Integer getFetchSize();
    
    String getComment();
    
    Map<String, Object> getHints();
    
    void validate(final QueryEngine p0);
    
    NamedQueryMemento makeCopy(final String p0);
    
     <T> QueryImplementor<T> toQuery(final SharedSessionContractImplementor p0);
    
     <T> QueryImplementor<T> toQuery(final SharedSessionContractImplementor p0, final Class<T> p1);
    
    public interface ParameterMemento
    {
        QueryParameterImplementor resolve(final SharedSessionContractImplementor p0);
    }
}
