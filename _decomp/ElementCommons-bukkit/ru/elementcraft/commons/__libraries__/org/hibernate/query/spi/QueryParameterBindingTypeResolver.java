// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface QueryParameterBindingTypeResolver
{
     <T> BindableType<? super T> resolveParameterBindType(final T p0);
    
     <T> BindableType<T> resolveParameterBindType(final Class<T> p0);
    
    TypeConfiguration getTypeConfiguration();
    
    MappingMetamodel getMappingMetamodel();
}
