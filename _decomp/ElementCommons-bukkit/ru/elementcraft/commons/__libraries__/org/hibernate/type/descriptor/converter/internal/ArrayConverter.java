// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal;

import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;

public class ArrayConverter<T, S, E, F> implements BasicValueConverter<T, S>
{
    private final BasicValueConverter<E, F> elementConverter;
    private final JavaType<T> domainJavaType;
    private final JavaType<S> relationalJavaType;
    
    public ArrayConverter(final BasicValueConverter<E, F> elementConverter, final JavaType<T> domainJavaType, final JavaType<S> relationalJavaType) {
        this.elementConverter = elementConverter;
        this.domainJavaType = domainJavaType;
        this.relationalJavaType = relationalJavaType;
    }
    
    @Override
    public T toDomainValue(final S relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        final Class<E> elementClass = this.elementConverter.getDomainJavaType().getJavaTypeClass();
        if (relationalForm.getClass().getComponentType() == elementClass) {
            return (T)relationalForm;
        }
        return this.convertTo((Object[])(Object)relationalForm, elementClass);
    }
    
    private T convertTo(final F[] relationalArray, final Class<E> elementClass) {
        final E[] domainArray = (E[])Array.newInstance(elementClass, relationalArray.length);
        for (int i = 0; i < relationalArray.length; ++i) {
            domainArray[i] = this.elementConverter.toDomainValue(relationalArray[i]);
        }
        return (T)(Object)domainArray;
    }
    
    @Override
    public S toRelationalValue(final T domainForm) {
        if (domainForm == null) {
            return null;
        }
        final Class<F> elementClass = this.elementConverter.getRelationalJavaType().getJavaTypeClass();
        if (domainForm.getClass().getComponentType() == elementClass) {
            return (S)domainForm;
        }
        return this.convertFrom((Object[])(Object)domainForm, elementClass);
    }
    
    private S convertFrom(final E[] domainArray, final Class<F> elementClass) {
        final F[] relationalArray = (F[])Array.newInstance(elementClass, domainArray.length);
        for (int i = 0; i < domainArray.length; ++i) {
            relationalArray[i] = this.elementConverter.toRelationalValue(domainArray[i]);
        }
        return (S)(Object)relationalArray;
    }
    
    @Override
    public JavaType<T> getDomainJavaType() {
        return this.domainJavaType;
    }
    
    @Override
    public JavaType<S> getRelationalJavaType() {
        return this.relationalJavaType;
    }
}
