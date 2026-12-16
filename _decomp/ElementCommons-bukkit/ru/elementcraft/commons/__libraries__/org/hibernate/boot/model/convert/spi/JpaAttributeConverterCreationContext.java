// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;

public interface JpaAttributeConverterCreationContext
{
    ManagedBeanRegistry getManagedBeanRegistry();
    
    TypeConfiguration getTypeConfiguration();
    
    default JavaTypeRegistry getJavaTypeRegistry() {
        return this.getTypeConfiguration().getJavaTypeRegistry();
    }
}
