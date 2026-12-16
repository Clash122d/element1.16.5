// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.StandardEmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.EmbeddableInstantiatorProxied;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ProxyFactoryFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;

public class VirtualIdRepresentationStrategy implements EmbeddableRepresentationStrategy
{
    private final EntityMappingType entityMappingType;
    private final EmbeddableInstantiator instantiator;
    
    public VirtualIdRepresentationStrategy(final VirtualIdEmbeddable virtualIdEmbeddable, final EntityMappingType entityMappingType, final Component bootDescriptor, final RuntimeModelCreationContext creationContext) {
        this.entityMappingType = entityMappingType;
        if (bootDescriptor.getComponentClassName() != null && ReflectHelper.isAbstractClass(bootDescriptor.getComponentClass())) {
            this.instantiator = new EmbeddableInstantiatorProxied((Class)bootDescriptor.getComponentClass(), () -> virtualIdEmbeddable, creationContext.getServiceRegistry().requireService(ProxyFactoryFactory.class).buildBasicProxyFactory(bootDescriptor.getComponentClass()));
        }
        else {
            this.instantiator = new InstantiatorAdapter(virtualIdEmbeddable, entityMappingType);
        }
    }
    
    @Override
    public EmbeddableInstantiator getInstantiator() {
        return this.instantiator;
    }
    
    @Override
    public RepresentationMode getMode() {
        return RepresentationMode.POJO;
    }
    
    @Override
    public ReflectionOptimizer getReflectionOptimizer() {
        return null;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.entityMappingType.getMappedJavaType();
    }
    
    @Override
    public PropertyAccess resolvePropertyAccess(final Property bootAttributeDescriptor) {
        return this.entityMappingType.getRepresentationStrategy().resolvePropertyAccess(bootAttributeDescriptor);
    }
    
    private static class InstantiatorAdapter implements StandardEmbeddableInstantiator
    {
        private final VirtualIdEmbeddable virtualIdEmbeddable;
        private final EntityInstantiator entityInstantiator;
        
        public InstantiatorAdapter(final VirtualIdEmbeddable virtualIdEmbeddable, final EntityMappingType entityMappingType) {
            this.virtualIdEmbeddable = virtualIdEmbeddable;
            this.entityInstantiator = entityMappingType.getRepresentationStrategy().getInstantiator();
        }
        
        @Override
        public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
            final Object instantiated = this.entityInstantiator.instantiate(sessionFactory);
            if (valuesAccess != null) {
                final Object[] values = valuesAccess.getValues();
                if (values != null) {
                    this.virtualIdEmbeddable.setValues(instantiated, values);
                }
            }
            return instantiated;
        }
        
        @Override
        public boolean isInstance(final Object object, final SessionFactoryImplementor sessionFactory) {
            return this.entityInstantiator.isInstance(object, sessionFactory);
        }
        
        @Override
        public boolean isSameClass(final Object object, final SessionFactoryImplementor sessionFactory) {
            return this.entityInstantiator.isSameClass(object, sessionFactory);
        }
    }
}
