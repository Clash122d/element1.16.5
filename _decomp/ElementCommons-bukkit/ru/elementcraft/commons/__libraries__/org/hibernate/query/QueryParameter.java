// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Parameter;

@Incubating
public interface QueryParameter<T> extends Parameter<T>
{
    boolean allowsMultiValuedBinding();
    
    BindableType<T> getHibernateType();
}
