// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyMapImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import java.lang.reflect.Type;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;

public class EmbeddableRepresentationStrategyMap implements EmbeddableRepresentationStrategy
{
    private final JavaType<?> mapJtd;
    private final EmbeddableInstantiator instantiator;
    
    public EmbeddableRepresentationStrategyMap(final Component bootDescriptor, final Supplier<EmbeddableMappingType> runtimeDescriptorAccess, final EmbeddableInstantiator customInstantiator, final RuntimeModelCreationContext creationContext) {
        this.mapJtd = creationContext.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Map.class);
        this.instantiator = ((customInstantiator != null) ? customInstantiator : new EmbeddableInstantiatorDynamicMap(bootDescriptor, runtimeDescriptorAccess));
    }
    
    @Override
    public RepresentationMode getMode() {
        return RepresentationMode.MAP;
    }
    
    @Override
    public ReflectionOptimizer getReflectionOptimizer() {
        return null;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.mapJtd;
    }
    
    @Override
    public PropertyAccess resolvePropertyAccess(final Property bootAttributeDescriptor) {
        return PropertyAccessStrategyMapImpl.INSTANCE.buildPropertyAccess(null, bootAttributeDescriptor.getName(), true);
    }
    
    @Override
    public EmbeddableInstantiator getInstantiator() {
        return this.instantiator;
    }
}
