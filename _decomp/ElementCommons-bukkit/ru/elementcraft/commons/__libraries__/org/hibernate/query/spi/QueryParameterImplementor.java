// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedQueryMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;

public interface QueryParameterImplementor<T> extends QueryParameter<T>
{
    void disallowMultiValuedBinding();
    
    void applyAnticipatedType(final BindableType<?> p0);
    
    NamedQueryMemento.ParameterMemento toMemento();
}
