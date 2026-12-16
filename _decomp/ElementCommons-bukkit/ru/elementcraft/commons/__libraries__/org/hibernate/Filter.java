// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;

public interface Filter
{
    String getName();
    
    @Deprecated(since = "6.2")
    FilterDefinition getFilterDefinition();
    
    Filter setParameter(final String p0, final Object p1);
    
    Filter setParameterList(final String p0, final Collection<?> p1);
    
    Filter setParameterList(final String p0, final Object[] p1);
    
    void validate() throws HibernateException;
    
    boolean isAutoEnabled();
    
    boolean isAppliedToLoadByKey();
}
