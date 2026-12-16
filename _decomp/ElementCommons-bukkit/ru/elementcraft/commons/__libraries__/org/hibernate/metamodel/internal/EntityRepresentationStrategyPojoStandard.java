// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.BuiltInPropertyAccessStrategies;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyIndexBackRefImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexBackref;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBackRefImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Backref;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.lang.reflect.Method;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo.ProxyFactoryHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Subclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.LinkedHashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.CompositeTypeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.classic.Lifecycle;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.ProxyFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EntityRepresentationStrategy;

public class EntityRepresentationStrategyPojoStandard implements EntityRepresentationStrategy
{
    private static final CoreMessageLogger LOG;
    private final JavaType<?> mappedJtd;
    private final JavaType<?> proxyJtd;
    private final boolean isBytecodeEnhanced;
    private final boolean lifecycleImplementor;
    private final ReflectionOptimizer reflectionOptimizer;
    private final ProxyFactory proxyFactory;
    private final EntityInstantiator instantiator;
    private final StrategySelector strategySelector;
    private final String identifierPropertyName;
    private final PropertyAccess identifierPropertyAccess;
    private final Map<String, PropertyAccess> propertyAccessMap;
    private final EmbeddableRepresentationStrategyPojo mapsIdRepresentationStrategy;
    
    public EntityRepresentationStrategyPojoStandard(final PersistentClass bootDescriptor, final EntityPersister runtimeDescriptor, final RuntimeModelCreationContext creationContext) {
        final JavaTypeRegistry jtdRegistry = creationContext.getTypeConfiguration().getJavaTypeRegistry();
        final Class<?> mappedJavaType = bootDescriptor.getMappedClass();
        this.mappedJtd = jtdRegistry.resolveEntityTypeDescriptor(mappedJavaType);
        final Class<?> proxyJavaType = bootDescriptor.getProxyInterface();
        if (proxyJavaType != null) {
            this.proxyJtd = jtdRegistry.getDescriptor(proxyJavaType);
        }
        else {
            this.proxyJtd = null;
        }
        this.lifecycleImplementor = Lifecycle.class.isAssignableFrom(mappedJavaType);
        this.isBytecodeEnhanced = ManagedTypeHelper.isPersistentAttributeInterceptableType(mappedJavaType);
        final Property identifierProperty = bootDescriptor.getIdentifierProperty();
        if (identifierProperty == null) {
            this.identifierPropertyName = null;
            this.identifierPropertyAccess = null;
            final KeyValue bootDescriptorIdentifier = bootDescriptor.getIdentifier();
            if (bootDescriptorIdentifier instanceof Component) {
                if (bootDescriptor.getIdentifierMapper() != null) {
                    this.mapsIdRepresentationStrategy = new EmbeddableRepresentationStrategyPojo(bootDescriptor.getIdentifierMapper(), () -> ((CompositeTypeImplementor)bootDescriptor.getIdentifierMapper().getType()).getMappingModelPart().getEmbeddableTypeDescriptor(), null, null, creationContext);
                }
                else if (bootDescriptorIdentifier != null) {
                    this.mapsIdRepresentationStrategy = new EmbeddableRepresentationStrategyPojo((Component)bootDescriptorIdentifier, () -> ((CompositeTypeImplementor)bootDescriptor.getIdentifierMapper().getType()).getMappingModelPart().getEmbeddableTypeDescriptor(), null, null, creationContext);
                }
                else {
                    this.mapsIdRepresentationStrategy = null;
                }
            }
            else {
                this.mapsIdRepresentationStrategy = null;
            }
        }
        else {
            this.mapsIdRepresentationStrategy = null;
            this.identifierPropertyName = identifierProperty.getName();
            this.identifierPropertyAccess = this.makePropertyAccess(identifierProperty);
        }
        this.strategySelector = creationContext.getServiceRegistry().getService(StrategySelector.class);
        final BytecodeProvider bytecodeProvider = creationContext.getBootstrapContext().getServiceRegistry().requireService(BytecodeProvider.class);
        this.proxyFactory = this.resolveProxyFactory(bootDescriptor, runtimeDescriptor, this.proxyJtd, bytecodeProvider, creationContext);
        this.propertyAccessMap = this.buildPropertyAccessMap(bootDescriptor);
        this.reflectionOptimizer = this.resolveReflectionOptimizer(bytecodeProvider);
        this.instantiator = this.determineInstantiator(bootDescriptor, runtimeDescriptor.getEntityMetamodel());
    }
    
    private ProxyFactory resolveProxyFactory(final PersistentClass bootDescriptor, final EntityPersister entityPersister, final JavaType<?> proxyJtd, final BytecodeProvider bytecodeProvider, final RuntimeModelCreationContext creationContext) {
        final EntityMetamodel entityMetamodel = entityPersister.getEntityMetamodel();
        final boolean enhancedForLazyLoading = entityPersister.getBytecodeEnhancementMetadata().isEnhancedForLazyLoading();
        if (enhancedForLazyLoading && bootDescriptor.getRootClass() == bootDescriptor && !bootDescriptor.hasSubclasses()) {
            return null;
        }
        if (proxyJtd != null && entityMetamodel.isLazy()) {
            final ProxyFactory proxyFactory = this.createProxyFactory(bootDescriptor, bytecodeProvider, creationContext);
            if (proxyFactory == null) {
                entityMetamodel.setLazy(false);
            }
            return proxyFactory;
        }
        return null;
    }
    
    private Map<String, PropertyAccess> buildPropertyAccessMap(final PersistentClass bootDescriptor) {
        final Map<String, PropertyAccess> propertyAccessMap = new LinkedHashMap<String, PropertyAccess>();
        for (final Property property : bootDescriptor.getPropertyClosure()) {
            propertyAccessMap.put(property.getName(), this.makePropertyAccess(property));
        }
        return propertyAccessMap;
    }
    
    private EntityInstantiator determineInstantiator(final PersistentClass bootDescriptor, final EntityMetamodel entityMetamodel) {
        if (this.reflectionOptimizer != null && this.reflectionOptimizer.getInstantiationOptimizer() != null) {
            final ReflectionOptimizer.InstantiationOptimizer instantiationOptimizer = this.reflectionOptimizer.getInstantiationOptimizer();
            return new EntityInstantiatorPojoOptimized(entityMetamodel, bootDescriptor, this.mappedJtd, instantiationOptimizer);
        }
        return new EntityInstantiatorPojoStandard(entityMetamodel, bootDescriptor, this.mappedJtd);
    }
    
    private ProxyFactory createProxyFactory(final PersistentClass bootDescriptor, final BytecodeProvider bytecodeProvider, final RuntimeModelCreationContext creationContext) {
        final Set<Class<?>> proxyInterfaces = new LinkedHashSet<Class<?>>();
        final Class<?> mappedClass = this.mappedJtd.getJavaTypeClass();
        Class<?> proxyInterface;
        if (this.proxyJtd != null) {
            proxyInterface = this.proxyJtd.getJavaTypeClass();
        }
        else {
            proxyInterface = null;
        }
        if (proxyInterface != null && !mappedClass.equals(proxyInterface)) {
            if (!proxyInterface.isInterface()) {
                throw new MappingException("proxy must be either an interface, or the class itself: " + bootDescriptor.getEntityName());
            }
            proxyInterfaces.add(proxyInterface);
        }
        if (mappedClass.isInterface()) {
            proxyInterfaces.add(mappedClass);
        }
        for (final Subclass subclass : bootDescriptor.getSubclasses()) {
            final Class<?> subclassProxy = subclass.getProxyInterface();
            final Class<?> subclassClass = subclass.getMappedClass();
            if (subclassProxy != null && !subclassClass.equals(subclassProxy)) {
                if (!subclassProxy.isInterface()) {
                    throw new MappingException("proxy must be either an interface, or the class itself: " + subclass.getEntityName());
                }
                proxyInterfaces.add(subclassProxy);
            }
        }
        proxyInterfaces.add(HibernateProxy.class);
        final Class<?> clazz = bootDescriptor.getMappedClass();
        Method idGetterMethod;
        Method idSetterMethod;
        try {
            for (final Property property : bootDescriptor.getProperties()) {
                ProxyFactoryHelper.validateGetterSetterMethodProxyability("Getter", property.getGetter(clazz).getMethod());
                ProxyFactoryHelper.validateGetterSetterMethodProxyability("Setter", property.getSetter(clazz).getMethod());
            }
            if (this.identifierPropertyAccess != null) {
                idGetterMethod = this.identifierPropertyAccess.getGetter().getMethod();
                idSetterMethod = this.identifierPropertyAccess.getSetter().getMethod();
                ProxyFactoryHelper.validateGetterSetterMethodProxyability("Getter", idGetterMethod);
                ProxyFactoryHelper.validateGetterSetterMethodProxyability("Setter", idSetterMethod);
            }
            else {
                idGetterMethod = null;
                idSetterMethod = null;
            }
        }
        catch (final HibernateException he) {
            EntityRepresentationStrategyPojoStandard.LOG.unableToCreateProxyFactory(clazz.getName(), he);
            return null;
        }
        final Method proxyGetIdentifierMethod = (idGetterMethod == null || proxyInterface == null) ? null : ReflectHelper.getMethod(proxyInterface, idGetterMethod);
        final Method proxySetIdentifierMethod = (idSetterMethod == null || proxyInterface == null) ? null : ReflectHelper.getMethod(proxyInterface, idSetterMethod);
        final ProxyFactory proxyFactory = bytecodeProvider.getProxyFactoryFactory().buildProxyFactory(creationContext.getSessionFactory());
        try {
            proxyFactory.postInstantiate(bootDescriptor.getEntityName(), mappedClass, proxyInterfaces, proxyGetIdentifierMethod, proxySetIdentifierMethod, bootDescriptor.hasEmbeddedIdentifier() ? ((CompositeType)bootDescriptor.getIdentifier().getType()) : null);
            return proxyFactory;
        }
        catch (final HibernateException he2) {
            EntityRepresentationStrategyPojoStandard.LOG.unableToCreateProxyFactory(bootDescriptor.getEntityName(), he2);
            return null;
        }
    }
    
    private ReflectionOptimizer resolveReflectionOptimizer(final BytecodeProvider bytecodeProvider) {
        return bytecodeProvider.getReflectionOptimizer(this.mappedJtd.getJavaTypeClass(), this.propertyAccessMap);
    }
    
    private PropertyAccess makePropertyAccess(final Property bootAttributeDescriptor) {
        PropertyAccessStrategy strategy = bootAttributeDescriptor.getPropertyAccessStrategy(this.mappedJtd.getJavaTypeClass());
        if (strategy == null) {
            final String propertyAccessorName = bootAttributeDescriptor.getPropertyAccessorName();
            if (StringHelper.isNotEmpty(propertyAccessorName)) {
                strategy = this.strategySelector.resolveStrategy(PropertyAccessStrategy.class, propertyAccessorName);
            }
            else if (bootAttributeDescriptor instanceof Backref) {
                final Backref backref = (Backref)bootAttributeDescriptor;
                strategy = new PropertyAccessStrategyBackRefImpl(backref.getCollectionRole(), backref.getEntityName());
            }
            else if (bootAttributeDescriptor instanceof IndexBackref) {
                final IndexBackref indexBackref = (IndexBackref)bootAttributeDescriptor;
                strategy = new PropertyAccessStrategyIndexBackRefImpl(indexBackref.getCollectionRole(), indexBackref.getEntityName());
            }
            else {
                strategy = BuiltInPropertyAccessStrategies.MIXED.getStrategy();
            }
        }
        if (strategy == null) {
            throw new HibernateException(String.format(Locale.ROOT, "Could not resolve PropertyAccess for attribute `%s#%s`", this.mappedJtd.getTypeName(), bootAttributeDescriptor.getName()));
        }
        return strategy.buildPropertyAccess(this.mappedJtd.getJavaTypeClass(), bootAttributeDescriptor.getName(), true);
    }
    
    @Override
    public RepresentationMode getMode() {
        return RepresentationMode.POJO;
    }
    
    @Override
    public ReflectionOptimizer getReflectionOptimizer() {
        return this.reflectionOptimizer;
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
    public boolean isLifecycleImplementor() {
        return this.lifecycleImplementor;
    }
    
    @Override
    public boolean isBytecodeEnhanced() {
        return this.isBytecodeEnhanced;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.mappedJtd;
    }
    
    @Override
    public JavaType<?> getProxyJavaType() {
        return this.proxyJtd;
    }
    
    @Override
    public PropertyAccess resolvePropertyAccess(final Property bootAttributeDescriptor) {
        if (bootAttributeDescriptor.getName().equals(this.identifierPropertyName)) {
            return this.identifierPropertyAccess;
        }
        final PropertyAccess propertyAccess = this.propertyAccessMap.get(bootAttributeDescriptor.getName());
        if (propertyAccess != null) {
            return propertyAccess;
        }
        if (this.mapsIdRepresentationStrategy != null) {
            return this.mapsIdRepresentationStrategy.resolvePropertyAccess(bootAttributeDescriptor);
        }
        return null;
    }
    
    static {
        LOG = CoreLogging.messageLogger(EntityRepresentationStrategyPojoStandard.class);
    }
}
