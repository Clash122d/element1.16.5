// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.InferredBasicValueResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.JavaObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SerializableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.BeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal.UserTypeResolution;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CustomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappingHelper;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfigurationAware;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.io.Serializable;

public class TypeDefinition implements Serializable
{
    public static final AtomicInteger NAME_COUNTER;
    private final String name;
    private final Class<?> typeImplementorClass;
    private final String[] registrationKeys;
    private final Map<String, String> parameters;
    private BasicValue.Resolution<?> reusableResolution;
    
    public TypeDefinition(final String name, final Class<?> typeImplementorClass, final String[] registrationKeys, final Map<String, String> parameters) {
        this.name = name;
        this.typeImplementorClass = typeImplementorClass;
        this.registrationKeys = registrationKeys;
        this.parameters = parameters;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Class<?> getTypeImplementorClass() {
        return this.typeImplementorClass;
    }
    
    public String[] getRegistrationKeys() {
        return this.registrationKeys;
    }
    
    public Map<String, String> getParameters() {
        return this.parameters;
    }
    
    public BasicValue.Resolution<?> resolve(final Map<?, ?> localConfigParameters, final MutabilityPlan<?> explicitMutabilityPlan, final MetadataBuildingContext context, final JdbcTypeIndicators indicators) {
        if (CollectionHelper.isEmpty(localConfigParameters)) {
            if (this.reusableResolution == null) {
                this.reusableResolution = this.createResolution(this.name, Collections.emptyMap(), indicators, context);
            }
            return this.reusableResolution;
        }
        final String name = this.name + ":" + TypeDefinition.NAME_COUNTER.getAndIncrement();
        return this.createResolution(name, localConfigParameters, indicators, context);
    }
    
    private BasicValue.Resolution<?> createResolution(final String name, final Map<?, ?> usageSiteProperties, final JdbcTypeIndicators indicators, final MetadataBuildingContext context) {
        return createResolution(name, this.typeImplementorClass, this.parameters, usageSiteProperties, indicators, context);
    }
    
    private static <T> BasicValue.Resolution<T> createResolution(final String name, final Class<T> typeImplementorClass, final Map<?, ?> parameters, final Map<?, ?> usageSiteProperties, final JdbcTypeIndicators indicators, final MetadataBuildingContext context) {
        final BootstrapContext bootstrapContext = context.getBootstrapContext();
        final TypeConfiguration typeConfiguration = bootstrapContext.getTypeConfiguration();
        final BeanInstanceProducer instanceProducer = bootstrapContext.getCustomTypeProducer();
        final boolean isKnownType = Type.class.isAssignableFrom(typeImplementorClass) || UserType.class.isAssignableFrom(typeImplementorClass);
        if (isKnownType) {
            final T typeInstance = instantiateType(bootstrapContext.getServiceRegistry(), context.getBuildingOptions(), name, typeImplementorClass, instanceProducer);
            if (typeInstance instanceof TypeConfigurationAware) {
                final TypeConfigurationAware configurationAware = (TypeConfigurationAware)typeInstance;
                configurationAware.setTypeConfiguration(typeConfiguration);
            }
            final Properties combinedTypeParameters = new Properties();
            if (parameters != null) {
                combinedTypeParameters.putAll(parameters);
            }
            if (usageSiteProperties != null) {
                combinedTypeParameters.putAll(usageSiteProperties);
            }
            MappingHelper.injectParameters(typeInstance, combinedTypeParameters);
            if (typeInstance instanceof UserType) {
                final UserType<T> userType = (UserType<T>)typeInstance;
                final CustomType<T> customType = new CustomType<T>(userType, typeConfiguration);
                return new UserTypeResolution<T>(customType, null, combinedTypeParameters);
            }
            if (typeInstance instanceof BasicType) {
                final BasicType<T> resolvedBasicType = (BasicType<T>)typeInstance;
                return new BasicValue.Resolution<T>() {
                    @Override
                    public JdbcMapping getJdbcMapping() {
                        return resolvedBasicType;
                    }
                    
                    @Override
                    public BasicType<T> getLegacyResolvedBasicType() {
                        return resolvedBasicType;
                    }
                    
                    @Override
                    public Properties getCombinedTypeParameters() {
                        return combinedTypeParameters;
                    }
                    
                    @Override
                    public JavaType<T> getDomainJavaType() {
                        return resolvedBasicType.getMappedJavaType();
                    }
                    
                    @Override
                    public JavaType<?> getRelationalJavaType() {
                        return resolvedBasicType.getMappedJavaType();
                    }
                    
                    @Override
                    public JdbcType getJdbcType() {
                        return resolvedBasicType.getJdbcType();
                    }
                    
                    @Override
                    public BasicValueConverter<T, ?> getValueConverter() {
                        return resolvedBasicType.getValueConverter();
                    }
                    
                    @Override
                    public MutabilityPlan<T> getMutabilityPlan() {
                        return (MutabilityPlan<T>)(resolvedBasicType.isMutable() ? this.getDomainJavaType().getMutabilityPlan() : ImmutableMutabilityPlan.instance());
                    }
                };
            }
        }
        return resolveLegacyCases(typeImplementorClass, indicators, typeConfiguration);
    }
    
    private static <T> BasicValue.Resolution<T> resolveLegacyCases(final Class<T> typeImplementorClass, final JdbcTypeIndicators indicators, final TypeConfiguration typeConfiguration) {
        BasicType<T> legacyType;
        if (Serializable.class.isAssignableFrom(typeImplementorClass)) {
            legacyType = new SerializableType<T>(typeImplementorClass);
        }
        else {
            if (!typeImplementorClass.isInterface()) {
                throw new IllegalArgumentException("Named type [" + typeImplementorClass + "] did not implement BasicType nor UserType");
            }
            legacyType = (BasicType<T>)new JavaObjectType();
        }
        return createBasicTypeResolution(legacyType, (Class<? extends T>)typeImplementorClass, indicators, typeConfiguration);
    }
    
    private static <T> BasicValue.Resolution<T> createBasicTypeResolution(final BasicType<T> type, final Class<? extends T> typeImplementorClass, final JdbcTypeIndicators indicators, final TypeConfiguration typeConfiguration) {
        final JavaType<T> jtd = typeConfiguration.getJavaTypeRegistry().resolveDescriptor(typeImplementorClass);
        final JdbcType jdbcType = typeConfiguration.getJdbcTypeRegistry().getDescriptor(-3);
        final BasicType<T> basicType = typeConfiguration.getBasicTypeRegistry().resolve(jtd, jdbcType);
        final BasicType<T> resolved = InferredBasicValueResolver.resolveSqlTypeIndicators(indicators, basicType, jtd);
        return new BasicValue.Resolution<T>() {
            @Override
            public JdbcMapping getJdbcMapping() {
                return resolved;
            }
            
            @Override
            public BasicType<T> getLegacyResolvedBasicType() {
                return type;
            }
            
            @Override
            public JavaType<T> getDomainJavaType() {
                return resolved.getMappedJavaType();
            }
            
            @Override
            public JavaType<?> getRelationalJavaType() {
                return resolved.getMappedJavaType();
            }
            
            @Override
            public JdbcType getJdbcType() {
                return resolved.getJdbcType();
            }
            
            @Override
            public BasicValueConverter<T, ?> getValueConverter() {
                return resolved.getValueConverter();
            }
            
            @Override
            public MutabilityPlan<T> getMutabilityPlan() {
                return (MutabilityPlan<T>)(resolved.isMutable() ? this.getDomainJavaType().getMutabilityPlan() : ImmutableMutabilityPlan.instance());
            }
        };
    }
    
    private static <T> T instantiateType(final StandardServiceRegistry serviceRegistry, final MetadataBuildingOptions buildingOptions, final String name, final Class<T> typeImplementorClass, final BeanInstanceProducer instanceProducer) {
        if (!buildingOptions.isAllowExtensionsInCdi()) {
            return (name != null) ? instanceProducer.produceBeanInstance(name, typeImplementorClass) : instanceProducer.produceBeanInstance(typeImplementorClass);
        }
        final ManagedBeanRegistry beanRegistry = serviceRegistry.requireService(ManagedBeanRegistry.class);
        final ManagedBean<T> typeBean = (name != null) ? beanRegistry.getBean(name, typeImplementorClass, instanceProducer) : beanRegistry.getBean(typeImplementorClass, instanceProducer);
        return typeBean.getBeanInstance();
    }
    
    public static BasicValue.Resolution<?> createLocalResolution(final String name, final Class<?> typeImplementorClass, final Map<?, ?> localTypeParams, final MetadataBuildingContext buildingContext) {
        return createResolution(name + ":" + TypeDefinition.NAME_COUNTER.getAndIncrement(), typeImplementorClass, localTypeParams, (Map<?, ?>)null, buildingContext.getBootstrapContext().getTypeConfiguration().getCurrentBaseSqlTypeIndicators(), buildingContext);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TypeDefinition)) {
            return false;
        }
        final TypeDefinition that = (TypeDefinition)o;
        return Objects.equals(this.name, that.name) && Objects.equals(this.typeImplementorClass, that.typeImplementorClass) && Arrays.equals(this.registrationKeys, that.registrationKeys) && Objects.equals(this.parameters, that.parameters);
    }
    
    @Override
    public int hashCode() {
        int result = (this.name != null) ? this.name.hashCode() : 0;
        result = 31 * result + ((this.typeImplementorClass != null) ? this.typeImplementorClass.hashCode() : 0);
        result = 31 * result + ((this.registrationKeys != null) ? Arrays.hashCode(this.registrationKeys) : 0);
        result = 31 * result + ((this.parameters != null) ? this.parameters.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "TypeDefinition{name='" + this.name + "', typeImplementorClass=" + this.typeImplementorClass + ", registrationKeys=" + Arrays.toString(this.registrationKeys) + ", parameters=" + this.parameters;
    }
    
    static {
        NAME_COUNTER = new AtomicInteger();
    }
}
