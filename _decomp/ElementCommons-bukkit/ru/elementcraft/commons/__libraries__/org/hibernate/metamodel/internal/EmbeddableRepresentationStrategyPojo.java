// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.BuiltInPropertyAccessStrategies;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyIndexBackRefImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexBackref;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBackRefImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Backref;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ProxyFactoryFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.CompositeUserTypeJavaTypeWrapper;
import java.lang.reflect.Type;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.StrategySelector;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;

public class EmbeddableRepresentationStrategyPojo implements EmbeddableRepresentationStrategy
{
    private final JavaType<?> embeddableJavaType;
    private final PropertyAccess[] propertyAccesses;
    private final Map<String, Integer> attributeNameToPositionMap;
    private final StrategySelector strategySelector;
    private final ReflectionOptimizer reflectionOptimizer;
    private final EmbeddableInstantiator instantiator;
    private final Map<Object, EmbeddableInstantiator> instantiatorsByDiscriminator;
    private final Map<String, EmbeddableInstantiator> instantiatorsByClass;
    
    public EmbeddableRepresentationStrategyPojo(final Component bootDescriptor, final Supplier<EmbeddableMappingType> runtimeDescriptorAccess, final EmbeddableInstantiator customInstantiator, final CompositeUserType<Object> compositeUserType, final RuntimeModelCreationContext creationContext) {
        this.embeddableJavaType = resolveEmbeddableJavaType(bootDescriptor, (CompositeUserType<?>)compositeUserType, creationContext);
        final int propertySpan = bootDescriptor.getPropertySpan();
        this.propertyAccesses = new PropertyAccess[propertySpan];
        this.attributeNameToPositionMap = new HashMap<String, Integer>(propertySpan);
        final Map<String, Class<?>> subclassesByName = getSubclassesByName(bootDescriptor, creationContext);
        boolean foundCustomAccessor = false;
        for (int i = 0; i < bootDescriptor.getProperties().size(); ++i) {
            final Property property = bootDescriptor.getProperty(i);
            Class<?> embeddableClass;
            if (bootDescriptor.isPolymorphic()) {
                final Class<?> subclass = NullnessUtil.castNonNull(subclassesByName).get(bootDescriptor.getPropertyDeclaringClass(property));
                embeddableClass = ((subclass != null) ? subclass : this.getEmbeddableJavaType().getJavaTypeClass());
            }
            else {
                embeddableClass = this.getEmbeddableJavaType().getJavaTypeClass();
            }
            this.propertyAccesses[i] = this.buildPropertyAccess(property, embeddableClass, customInstantiator == null);
            this.attributeNameToPositionMap.put(property.getName(), i);
            if (!property.isBasicPropertyAccessor()) {
                foundCustomAccessor = true;
            }
        }
        final boolean hasCustomAccessors = foundCustomAccessor;
        this.strategySelector = creationContext.getServiceRegistry().getService(StrategySelector.class);
        this.reflectionOptimizer = buildReflectionOptimizer(bootDescriptor, hasCustomAccessors, this.propertyAccesses, creationContext);
        if (bootDescriptor.isPolymorphic()) {
            final int size = bootDescriptor.getDiscriminatorValues().size();
            this.instantiatorsByDiscriminator = new HashMap<Object, EmbeddableInstantiator>(size);
            this.instantiatorsByClass = new HashMap<String, EmbeddableInstantiator>(size);
            for (final Map.Entry<Object, String> discriminator : bootDescriptor.getDiscriminatorValues().entrySet()) {
                final String className = discriminator.getValue();
                final EmbeddableInstantiator instantiator = determineInstantiator(bootDescriptor, NullnessUtil.castNonNull(subclassesByName).get(className), this.reflectionOptimizer, runtimeDescriptorAccess, creationContext);
                this.instantiatorsByDiscriminator.put(discriminator.getKey(), instantiator);
                this.instantiatorsByClass.put(className, instantiator);
            }
            this.instantiator = null;
        }
        else {
            this.instantiator = ((customInstantiator != null) ? customInstantiator : determineInstantiator(bootDescriptor, bootDescriptor.getComponentClass(), this.reflectionOptimizer, runtimeDescriptorAccess, creationContext));
            this.instantiatorsByDiscriminator = null;
            this.instantiatorsByClass = null;
        }
    }
    
    private static <T> JavaType<T> resolveEmbeddableJavaType(final Component bootDescriptor, final CompositeUserType<T> compositeUserType, final RuntimeModelCreationContext creationContext) {
        final JavaTypeRegistry javaTypeRegistry = creationContext.getTypeConfiguration().getJavaTypeRegistry();
        if (compositeUserType == null) {
            return javaTypeRegistry.resolveDescriptor(bootDescriptor.getComponentClass());
        }
        return javaTypeRegistry.resolveDescriptor((Type)compositeUserType.returnedClass(), () -> new CompositeUserTypeJavaTypeWrapper(compositeUserType));
    }
    
    private static EmbeddableInstantiator determineInstantiator(final Component bootDescriptor, final Class<?> embeddableClass, final ReflectionOptimizer reflectionOptimizer, final Supplier<EmbeddableMappingType> runtimeDescriptorAccess, final RuntimeModelCreationContext creationContext) {
        if (reflectionOptimizer != null && reflectionOptimizer.getInstantiationOptimizer() != null) {
            final ReflectionOptimizer.InstantiationOptimizer instantiationOptimizer = reflectionOptimizer.getInstantiationOptimizer();
            return new EmbeddableInstantiatorPojoOptimized(embeddableClass, runtimeDescriptorAccess, instantiationOptimizer);
        }
        if (bootDescriptor.isEmbedded() && ReflectHelper.isAbstractClass(embeddableClass)) {
            return new EmbeddableInstantiatorProxied(embeddableClass, runtimeDescriptorAccess, creationContext.getServiceRegistry().requireService(ProxyFactoryFactory.class).buildBasicProxyFactory(embeddableClass));
        }
        return new EmbeddableInstantiatorPojoStandard(embeddableClass, runtimeDescriptorAccess);
    }
    
    private PropertyAccess buildPropertyAccess(final Property bootAttributeDescriptor, final Class<?> embeddableClass, final boolean requireSetters) {
        PropertyAccessStrategy strategy = bootAttributeDescriptor.getPropertyAccessStrategy(embeddableClass);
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
            throw new HibernateException(String.format(Locale.ROOT, "Could not resolve PropertyAccess for attribute `%s#%s`", this.getEmbeddableJavaType().getTypeName(), bootAttributeDescriptor.getName()));
        }
        return strategy.buildPropertyAccess(embeddableClass, bootAttributeDescriptor.getName(), requireSetters);
    }
    
    private static ReflectionOptimizer buildReflectionOptimizer(final Component bootDescriptor, final boolean hasCustomAccessors, final PropertyAccess[] propertyAccesses, final RuntimeModelCreationContext creationContext) {
        if (hasCustomAccessors || bootDescriptor.getCustomInstantiator() != null || bootDescriptor.getInstantiator() != null || bootDescriptor.isPolymorphic()) {
            return null;
        }
        final Map<String, PropertyAccess> propertyAccessMap = new LinkedHashMap<String, PropertyAccess>();
        int i = 0;
        for (final Property property : bootDescriptor.getProperties()) {
            propertyAccessMap.put(property.getName(), propertyAccesses[i]);
            ++i;
        }
        return creationContext.getServiceRegistry().requireService(BytecodeProvider.class).getReflectionOptimizer(bootDescriptor.getComponentClass(), propertyAccessMap);
    }
    
    private static Map<String, Class<?>> getSubclassesByName(final Component bootDescriptor, final RuntimeModelCreationContext creationContext) {
        if (bootDescriptor.isPolymorphic()) {
            final Collection<String> subclassNames = bootDescriptor.getDiscriminatorValues().values();
            final Map<String, Class<?>> result = new HashMap<String, Class<?>>(subclassNames.size());
            final ClassLoaderService classLoaderService = creationContext.getMetadata().getMetadataBuildingOptions().getServiceRegistry().requireService(ClassLoaderService.class);
            for (final String subclassName : subclassNames) {
                Class<?> embeddableClass;
                if (subclassName.equals(bootDescriptor.getComponentClassName())) {
                    embeddableClass = bootDescriptor.getComponentClass();
                }
                else {
                    embeddableClass = classLoaderService.classForName(subclassName);
                }
                result.put(subclassName, embeddableClass);
            }
            return result;
        }
        return null;
    }
    
    public JavaType<?> getEmbeddableJavaType() {
        return this.embeddableJavaType;
    }
    
    @Override
    public JavaType<?> getMappedJavaType() {
        return this.getEmbeddableJavaType();
    }
    
    @Override
    public ReflectionOptimizer getReflectionOptimizer() {
        return this.reflectionOptimizer;
    }
    
    @Override
    public PropertyAccess resolvePropertyAccess(final Property bootAttributeDescriptor) {
        return this.propertyAccesses[this.attributeNameToPositionMap.get(bootAttributeDescriptor.getName())];
    }
    
    @Override
    public RepresentationMode getMode() {
        return RepresentationMode.POJO;
    }
    
    @Override
    public EmbeddableInstantiator getInstantiator() {
        assert this.instantiator != null && this.instantiatorsByDiscriminator == null && this.instantiatorsByClass == null;
        return this.instantiator;
    }
    
    @Override
    public EmbeddableInstantiator getInstantiatorForDiscriminator(final Object discriminatorValue) {
        if (this.instantiator != null) {
            assert this.instantiatorsByDiscriminator == null;
            return this.instantiator;
        }
        else {
            assert this.instantiatorsByDiscriminator != null;
            return this.instantiatorsByDiscriminator.get(discriminatorValue);
        }
    }
    
    @Override
    public EmbeddableInstantiator getInstantiatorForClass(final String className) {
        if (this.instantiator != null) {
            assert this.instantiatorsByClass == null;
            return this.instantiator;
        }
        else {
            assert this.instantiatorsByClass != null;
            return this.instantiatorsByClass.get(className);
        }
    }
}
