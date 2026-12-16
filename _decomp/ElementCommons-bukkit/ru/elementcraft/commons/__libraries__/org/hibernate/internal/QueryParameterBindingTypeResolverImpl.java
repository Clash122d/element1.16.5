// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindingTypeResolver;

public abstract class QueryParameterBindingTypeResolverImpl implements QueryParameterBindingTypeResolver
{
    @Override
    public <T> BindableType<T> resolveParameterBindType(final Class<T> javaType) {
        return this.getMappingMetamodel().resolveQueryParameterType(javaType);
    }
    
    @Override
    public <T> BindableType<? super T> resolveParameterBindType(final T bindValue) {
        if (bindValue == null) {
            return null;
        }
        Class<? super T> c;
        final Class<T> clazz = (Class<T>)(c = unproxiedClass(bindValue));
        do {
            final BindableType<? super T> type = this.resolveParameterBindType(c);
            if (type != null) {
                return type;
            }
            c = c.getSuperclass();
        } while (c != Object.class);
        if (clazz.isEnum()) {
            return null;
        }
        if (Serializable.class.isAssignableFrom(clazz)) {
            return this.resolveParameterBindType((Class<? super T>)Serializable.class);
        }
        return null;
    }
    
    private static <T> Class<T> unproxiedClass(final T bindValue) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(bindValue);
        final Class<?> result = (lazyInitializer != null) ? lazyInitializer.getPersistentClass() : bindValue.getClass();
        return (Class<T>)result;
    }
}
