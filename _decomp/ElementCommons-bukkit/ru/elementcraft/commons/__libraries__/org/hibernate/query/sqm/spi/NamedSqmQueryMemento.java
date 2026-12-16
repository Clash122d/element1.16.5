// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmSelectionQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmQueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;

public interface NamedSqmQueryMemento extends NamedQueryMemento
{
     <T> SqmQueryImplementor<T> toQuery(final SharedSessionContractImplementor p0, final Class<T> p1);
    
     <T> SqmQueryImplementor<T> toQuery(final SharedSessionContractImplementor p0);
    
     <T> SqmSelectionQuery<T> toSelectionQuery(final Class<T> p0, final SharedSessionContractImplementor p1);
    
    String getHqlString();
    
    SqmStatement<?> getSqmStatement();
    
    Integer getFirstResult();
    
    Integer getMaxResults();
    
    LockOptions getLockOptions();
    
    Map<String, String> getParameterTypes();
    
    NamedSqmQueryMemento makeCopy(final String p0);
}
