// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.spi;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.BindableMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import java.util.Collection;

public interface ManagedResources
{
    Collection<ConverterDescriptor> getAttributeConverterDescriptors();
    
    Collection<Class<?>> getAnnotatedClassReferences();
    
    Collection<String> getAnnotatedClassNames();
    
    Collection<String> getAnnotatedPackageNames();
    
    Collection<Binding<BindableMappingDescriptor>> getXmlMappingBindings();
    
    Map<String, Class<?>> getExtraQueryImports();
}
