// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal;

import java.util.Iterator;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.BasicCollectionJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import java.util.Collection;

public class CollectionConverter<X extends Collection<Object>, Y> implements BasicValueConverter<X, Y>
{
    private final BasicValueConverter<Object, Object> elementConverter;
    private final BasicCollectionJavaType<X, ?> domainJavaType;
    private final JavaType<Y> relationalJavaType;
    
    public CollectionConverter(final BasicValueConverter<Object, Object> elementConverter, final BasicCollectionJavaType<X, ?> domainJavaType, final JavaType<Y> relationalJavaType) {
        this.elementConverter = elementConverter;
        this.domainJavaType = domainJavaType;
        this.relationalJavaType = relationalJavaType;
    }
    
    @Override
    public X toDomainValue(final Y relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        final Object[] relationalArray = (Object)relationalForm;
        final X domainForm = this.domainJavaType.getSemantics().instantiateRaw(relationalArray.length, null);
        for (int i = 0; i < relationalArray.length; ++i) {
            domainForm.add(this.elementConverter.toDomainValue(relationalArray[i]));
        }
        return domainForm;
    }
    
    @Override
    public Y toRelationalValue(final X domainForm) {
        if (domainForm == null) {
            return null;
        }
        final Object[] relationalArray = (Object[])Array.newInstance(this.elementConverter.getRelationalJavaType().getJavaTypeClass(), domainForm.size());
        int i = 0;
        for (final Object domainValue : domainForm) {
            relationalArray[i++] = this.elementConverter.toRelationalValue(domainValue);
        }
        return (Y)relationalArray;
    }
    
    @Override
    public JavaType<X> getDomainJavaType() {
        return (JavaType<X>)this.domainJavaType;
    }
    
    @Override
    public JavaType<Y> getRelationalJavaType() {
        return this.relationalJavaType;
    }
}
