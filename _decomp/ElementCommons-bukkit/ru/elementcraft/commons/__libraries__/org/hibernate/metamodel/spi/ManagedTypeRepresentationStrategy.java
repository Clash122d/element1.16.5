// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ManagedTypeRepresentationStrategy
{
    RepresentationMode getMode();
    
    ReflectionOptimizer getReflectionOptimizer();
    
    JavaType<?> getMappedJavaType();
    
    PropertyAccess resolvePropertyAccess(final Property p0);
}
