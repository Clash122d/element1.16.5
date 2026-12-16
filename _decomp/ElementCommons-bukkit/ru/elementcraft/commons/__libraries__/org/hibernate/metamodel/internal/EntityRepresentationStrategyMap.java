// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.EntityNameResolver;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyMapImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.lang.reflect.Method;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.map.MapProxyFactory;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyFactory;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityRepresentationStrategy;

public class EntityRepresentationStrategyMap implements EntityRepresentationStrategy
{
    private static final CoreMessageLogger LOG;
    private final JavaType<Map> mapJtd;
    private final ProxyFactory proxyFactory;
    private final EntityInstantiatorDynamicMap instantiator;
    
    public EntityRepresentationStrategyMap(final PersistentClass bootType, final RuntimeModelCreationContext creationContext) {
        this.mapJtd = (JavaType<Map>)creationContext.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(Map.class);
        this.proxyFactory = createProxyFactory(bootType);
        this.instantiator = new EntityInstantiatorDynamicMap(bootType);
        createProxyFactory(bootType);
    }
    
    private static ProxyFactory createProxyFactory(final PersistentClass bootType) {
        try {
            final ProxyFactory proxyFactory = new MapProxyFactory();
            proxyFactory.postInstantiate(bootType.getEntityName(), null, null, null, null, null);
            return proxyFactory;
        }
        catch (final HibernateException he) {
            EntityRepresentationStrategyMap.LOG.unableToCreateProxyFactory(bootType.getEntityName(), he);
            return null;
        }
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
    public PropertyAccess resolvePropertyAccess(final Property bootAttributeDescriptor) {
        return PropertyAccessStrategyMapImpl.INSTANCE.buildPropertyAccess(null, bootAttributeDescriptor.getName(), true);
    }
    
    @Override
    public EntityInstantiator getInstantiator() {
        return this.instantiator;
    }
    
    @Override
    public ProxyFactory getProxyFactory() {
        return this.proxyFactory;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.mapJtd;
    }
    
    @Override
    public JavaType<?> getProxyJavaType() {
        return null;
    }
    
    @Override
    public void visitEntityNameResolvers(final Consumer<EntityNameResolver> consumer) {
        consumer.accept(EntityInstantiatorDynamicMap.ENTITY_NAME_RESOLVER);
    }
    
    static {
        LOG = CoreLogging.messageLogger(EntityRepresentationStrategyMap.class);
    }
}
