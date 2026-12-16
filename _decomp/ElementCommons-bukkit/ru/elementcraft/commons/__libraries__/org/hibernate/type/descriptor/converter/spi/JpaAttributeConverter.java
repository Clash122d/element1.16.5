// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaAttributeConverter<O, R> extends BasicValueConverter<O, R>
{
    JavaType<? extends AttributeConverter<O, R>> getConverterJavaType();
    
    ManagedBean<? extends AttributeConverter<O, R>> getConverterBean();
}
