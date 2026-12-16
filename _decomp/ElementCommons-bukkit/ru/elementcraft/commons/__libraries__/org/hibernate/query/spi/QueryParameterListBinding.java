// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface QueryParameterListBinding<T>
{
    void setBindValues(final Collection<T> p0);
    
    void setBindValues(final Collection<T> p0, final BindableType p1);
    
    void setBindValues(final Collection<T> p0, final TemporalType p1);
    
    Collection<T> getBindValues();
    
    Type getBindType();
}
