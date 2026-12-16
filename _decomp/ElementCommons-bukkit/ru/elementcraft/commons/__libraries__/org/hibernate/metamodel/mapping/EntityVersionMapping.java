// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.VersionJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.VersionValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.BasicAttributeMapping;

public interface EntityVersionMapping extends BasicValuedModelPart
{
    BasicAttributeMapping getVersionAttribute();
    
    VersionValue getUnsavedStrategy();
    
    VersionJavaType<?> getJavaType();
    
    default VersionJavaType<?> getExpressibleJavaType() {
        return (VersionJavaType)this.getMappedType().getMappedJavaType();
    }
    
    default AttributeMapping asAttributeMapping() {
        return this.getVersionAttribute();
    }
}
