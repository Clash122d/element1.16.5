// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ConvertedBasicType;

public interface DiscriminatorType<O> extends ConvertedBasicType<O>, BasicDomainType<O>
{
    DiscriminatorConverter<O, ?> getValueConverter();
    
    BasicType<?> getUnderlyingJdbcMapping();
    
    default JavaType<O> getJavaTypeDescriptor() {
        return super.getJavaTypeDescriptor();
    }
}
