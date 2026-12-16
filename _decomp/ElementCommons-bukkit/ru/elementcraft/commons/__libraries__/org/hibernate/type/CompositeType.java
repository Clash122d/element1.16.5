// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.FetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadeStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface CompositeType extends Type
{
    Type[] getSubtypes();
    
    String[] getPropertyNames();
    
    boolean[] getPropertyNullability();
    
    Object[] getPropertyValues(final Object p0, final SharedSessionContractImplementor p1) throws HibernateException;
    
    Object[] getPropertyValues(final Object p0) throws HibernateException;
    
    Object getPropertyValue(final Object p0, final int p1, final SharedSessionContractImplementor p2) throws HibernateException;
    
    void setPropertyValues(final Object p0, final Object[] p1) throws HibernateException;
    
    default Object replacePropertyValues(final Object component, final Object[] values, final SharedSessionContractImplementor session) throws HibernateException {
        this.setPropertyValues(component, values);
        return component;
    }
    
    CascadeStyle getCascadeStyle(final int p0);
    
    FetchMode getFetchMode(final int p0);
    
    boolean isMethodOf(final Method p0);
    
    boolean isEmbedded();
    
    boolean hasNotNullProperty();
    
    default boolean hasNullProperty() {
        final boolean[] propertyNullability = this.getPropertyNullability();
        for (int i = 0; i < propertyNullability.length; ++i) {
            if (propertyNullability[i]) {
                return true;
            }
        }
        return false;
    }
    
    int getPropertyIndex(final String p0);
}
