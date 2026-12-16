// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface QueryParameterBinding<T>
{
    boolean isBound();
    
    boolean isMultiValued();
    
    QueryParameter<T> getQueryParameter();
    
    BindableType<? super T> getBindType();
    
    TemporalType getExplicitTemporalPrecision();
    
    default void setBindValue(final T value) {
        this.setBindValue(value, false);
    }
    
    void setBindValue(final T p0, final boolean p1);
    
    void setBindValue(final T p0, final BindableType<T> p1);
    
    void setBindValue(final T p0, final TemporalType p1);
    
    T getBindValue();
    
    void setBindValues(final Collection<? extends T> p0);
    
    void setBindValues(final Collection<? extends T> p0, final BindableType<T> p1);
    
    void setBindValues(final Collection<? extends T> p0, final TemporalType p1, final TypeConfiguration p2);
    
    Collection<? extends T> getBindValues();
    
    MappingModelExpressible<T> getType();
    
    boolean setType(final MappingModelExpressible<T> p0);
}
