// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionIdType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyType;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.DynamicParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SerializableToBlobType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.InFlightMetadataCollector;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Version;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.PartitionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TimeZoneColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TimeZoneStorage;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Target;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.Immutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.AnyKeyJdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.AnyKeyJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.AnyKeyJavaClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.AnyKeyJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.AnyDiscriminator;
import java.lang.reflect.ParameterizedType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Enumerated;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Temporal;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ListIndexJdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ListIndexJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ListIndexJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyMutability;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyJdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyJdbcType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyEnumerated;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Immutable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Mutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionIdMutability;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionIdJdbcTypeCode;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionIdJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionIdJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionId;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Parameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Nationalized;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.NationalizationSupport;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Lob;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TimeZoneStorageType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.function.Function;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;

public class BasicValueBinder implements JdbcTypeIndicators
{
    private static final CoreMessageLogger LOG;
    private final Kind kind;
    private final Component aggregateComponent;
    private final MetadataBuildingContext buildingContext;
    private String explicitBasicTypeName;
    private Class<? extends UserType<?>> explicitCustomType;
    private Map<String, String> explicitLocalTypeParams;
    private Function<TypeConfiguration, JdbcType> explicitJdbcTypeAccess;
    private Function<TypeConfiguration, BasicJavaType> explicitJavaTypeAccess;
    private Function<TypeConfiguration, MutabilityPlan> explicitMutabilityAccess;
    private Function<TypeConfiguration, Type> implicitJavaTypeAccess;
    private XProperty xproperty;
    private AccessType accessType;
    private ConverterDescriptor converterDescriptor;
    private boolean isNationalized;
    private boolean isLob;
    private EnumType enumType;
    private TemporalType temporalPrecision;
    private TimeZoneStorageType timeZoneStorageType;
    private boolean partitionKey;
    private Integer jdbcTypeCode;
    private Table table;
    private AnnotatedColumns columns;
    private BasicValue basicValue;
    private String timeStampVersionType;
    private String persistentClassName;
    private String propertyName;
    private String returnedClassName;
    private String referencedEntityName;
    
    public BasicValueBinder(final Kind kind, final MetadataBuildingContext buildingContext) {
        this(kind, null, buildingContext);
    }
    
    public BasicValueBinder(final Kind kind, final Component aggregateComponent, final MetadataBuildingContext buildingContext) {
        assert kind != null;
        assert buildingContext != null;
        this.kind = kind;
        this.aggregateComponent = aggregateComponent;
        this.buildingContext = buildingContext;
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.buildingContext.getBootstrapContext().getTypeConfiguration();
    }
    
    @Override
    public TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy() {
        return BasicValue.timeZoneStorageStrategy(this.timeZoneStorageType, this.buildingContext);
    }
    
    @Override
    public EnumType getEnumeratedType() {
        return this.enumType;
    }
    
    @Override
    public boolean isLob() {
        if (this.isLob) {
            return true;
        }
        if (this.explicitJdbcTypeAccess != null) {
            final JdbcType type = this.explicitJdbcTypeAccess.apply(this.getTypeConfiguration());
            if (type != null) {
                return type.isLob();
            }
        }
        return false;
    }
    
    @Override
    public TemporalType getTemporalPrecision() {
        return this.temporalPrecision;
    }
    
    @Override
    public boolean isPreferJavaTimeJdbcTypesEnabled() {
        return this.buildingContext.isPreferJavaTimeJdbcTypesEnabled();
    }
    
    @Override
    public boolean isPreferNativeEnumTypesEnabled() {
        return this.buildingContext.isPreferNativeEnumTypesEnabled();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.resolveJdbcTypeCode(this.buildingContext.getPreferredSqlTypeCodeForBoolean());
    }
    
    @Override
    public int getPreferredSqlTypeCodeForDuration() {
        return this.resolveJdbcTypeCode(this.buildingContext.getPreferredSqlTypeCodeForDuration());
    }
    
    @Override
    public int getPreferredSqlTypeCodeForUuid() {
        return this.resolveJdbcTypeCode(this.buildingContext.getPreferredSqlTypeCodeForUuid());
    }
    
    @Override
    public int getPreferredSqlTypeCodeForInstant() {
        return this.resolveJdbcTypeCode(this.buildingContext.getPreferredSqlTypeCodeForInstant());
    }
    
    @Override
    public int getPreferredSqlTypeCodeForArray() {
        return this.resolveJdbcTypeCode(this.buildingContext.getPreferredSqlTypeCodeForArray());
    }
    
    @Override
    public int resolveJdbcTypeCode(final int jdbcTypeCode) {
        return (this.aggregateComponent == null) ? jdbcTypeCode : this.buildingContext.getMetadataCollector().getDatabase().getDialect().getAggregateSupport().aggregateComponentSqlTypeCode(this.aggregateComponent.getAggregateColumn().getSqlTypeCode(), jdbcTypeCode);
    }
    
    @Override
    public boolean isNationalized() {
        if (this.isNationalized) {
            return true;
        }
        if (this.explicitJdbcTypeAccess != null) {
            final JdbcType type = this.explicitJdbcTypeAccess.apply(this.getTypeConfiguration());
            if (type != null) {
                return type.isNationalized();
            }
        }
        return false;
    }
    
    public void setVersion(final boolean isVersion) {
        if (isVersion && this.basicValue != null) {
            this.basicValue.makeVersion();
        }
    }
    
    public void setTimestampVersionType(final String versionType) {
        this.timeStampVersionType = versionType;
    }
    
    public void setReferencedEntityName(final String referencedEntityName) {
        this.referencedEntityName = referencedEntityName;
    }
    
    public void setPropertyName(final String propertyName) {
        this.propertyName = propertyName;
    }
    
    public void setReturnedClassName(final String returnedClassName) {
        this.returnedClassName = returnedClassName;
    }
    
    public void setTable(final Table table) {
        this.table = table;
    }
    
    public void setColumns(final AnnotatedColumns columns) {
        this.columns = columns;
    }
    
    public void setPersistentClassName(final String persistentClassName) {
        this.persistentClassName = persistentClassName;
    }
    
    public void setAccessType(final AccessType accessType) {
        this.accessType = accessType;
    }
    
    public void setType(final XProperty modelXProperty, final XClass modelPropertyTypeXClass, final String declaringClassName, final ConverterDescriptor converterDescriptor) {
        this.xproperty = modelXProperty;
        final boolean isArray = modelXProperty.isArray();
        if (modelPropertyTypeXClass == null && !isArray) {
            return;
        }
        if (this.columns == null) {
            throw new AssertionFailure("`BasicValueBinder#setColumns` should be called before `BasicValueBinder#setType`");
        }
        final XClass modelTypeXClass = isArray ? modelXProperty.getElementClass() : modelPropertyTypeXClass;
        final Type modelJavaType = this.resolveJavaType(modelTypeXClass);
        if (modelJavaType == null) {
            throw new IllegalStateException("BasicType requires Java type");
        }
        if (this.kind != Kind.LIST_INDEX && this.kind != Kind.MAP_KEY) {
            this.isLob = modelXProperty.isAnnotationPresent(Lob.class);
        }
        if (this.getDialect().getNationalizationSupport() == NationalizationSupport.EXPLICIT) {
            this.isNationalized = (HCANNHelper.findAnnotation(modelXProperty, Nationalized.class) != null || this.buildingContext.getBuildingOptions().useNationalizedCharacterData());
        }
        this.applyJpaConverter(modelXProperty, converterDescriptor);
        final Class<? extends UserType<?>> userTypeImpl = this.kind.mappingAccess.customType(modelXProperty);
        if (userTypeImpl != null) {
            this.applyExplicitType(userTypeImpl, this.kind.mappingAccess.customTypeParameters(modelXProperty));
            return;
        }
        if (modelTypeXClass != null) {
            final Class<?> basicClass = this.buildingContext.getBootstrapContext().getReflectionManager().toClass(modelTypeXClass);
            final Class<? extends UserType<?>> registeredUserTypeImpl = this.buildingContext.getMetadataCollector().findRegisteredUserType(basicClass);
            if (registeredUserTypeImpl != null) {
                this.applyExplicitType(registeredUserTypeImpl, new Parameter[0]);
                return;
            }
        }
        switch (this.kind) {
            case ATTRIBUTE: {
                this.prepareBasicAttribute(declaringClassName, modelXProperty, modelPropertyTypeXClass);
                break;
            }
            case ANY_DISCRIMINATOR: {
                this.prepareAnyDiscriminator(modelXProperty);
                break;
            }
            case ANY_KEY: {
                this.prepareAnyKey(modelXProperty);
                break;
            }
            case COLLECTION_ID: {
                this.prepareCollectionId(modelXProperty);
                break;
            }
            case LIST_INDEX: {
                this.prepareListIndex(modelXProperty);
                break;
            }
            case MAP_KEY: {
                this.prepareMapKey(modelXProperty, modelPropertyTypeXClass);
                break;
            }
            case COLLECTION_ELEMENT: {
                this.prepareCollectionElement(modelXProperty, modelPropertyTypeXClass);
                break;
            }
            default: {
                throw new IllegalArgumentException("Unexpected binder type : " + this.kind);
            }
        }
    }
    
    private void applyExplicitType(final Class<? extends UserType<?>> impl, final Parameter[] params) {
        this.explicitCustomType = impl;
        this.explicitLocalTypeParams = this.extractTypeParams(params);
    }
    
    private Map<String, String> extractTypeParams(final Parameter[] parameters) {
        if (parameters == null || parameters.length == 0) {
            return Collections.emptyMap();
        }
        if (parameters.length == 1) {
            return Collections.singletonMap(parameters[0].name(), parameters[0].value());
        }
        final Map<String, String> map = new HashMap<String, String>();
        for (final Parameter parameter : parameters) {
            map.put(parameter.name(), parameter.value());
        }
        return map;
    }
    
    private void prepareCollectionId(final XProperty modelXProperty) {
        final CollectionId collectionIdAnn = modelXProperty.getAnnotation(CollectionId.class);
        if (collectionIdAnn == null) {
            throw new MappingException("idbag mapping missing @CollectionId");
        }
        final boolean useDeferredBeanContainerAccess = !this.buildingContext.getBuildingOptions().isAllowExtensionsInCdi();
        final ManagedBeanRegistry beanRegistry = this.getManagedBeanRegistry();
        this.explicitBasicTypeName = null;
        this.implicitJavaTypeAccess = (Function<TypeConfiguration, Type>)(typeConfiguration -> null);
        this.explicitJavaTypeAccess = (Function<TypeConfiguration, BasicJavaType>)(typeConfiguration -> {
            final CollectionIdJavaType javaTypeAnn = HCANNHelper.findAnnotation(modelXProperty, CollectionIdJavaType.class);
            if (javaTypeAnn != null) {
                final Class<? extends BasicJavaType<?>> javaTypeClass = normalizeJavaType(javaTypeAnn.value());
                if (javaTypeClass != null) {
                    if (useDeferredBeanContainerAccess) {
                        return (BasicJavaType<?>)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(javaTypeClass);
                    }
                    else {
                        final ManagedBean<? extends BasicJavaType<?>> bean = beanRegistry.getBean(javaTypeClass);
                        return (BasicJavaType)bean.getBeanInstance();
                    }
                }
            }
            return null;
        });
        this.explicitJdbcTypeAccess = (Function<TypeConfiguration, JdbcType>)(typeConfiguration -> {
            final CollectionIdJdbcType jdbcTypeAnn = HCANNHelper.findAnnotation(modelXProperty, CollectionIdJdbcType.class);
            if (jdbcTypeAnn != null) {
                final Class<? extends JdbcType> jdbcTypeClass = this.normalizeJdbcType(jdbcTypeAnn.value());
                if (jdbcTypeClass != null) {
                    if (useDeferredBeanContainerAccess) {
                        return (JdbcType)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(jdbcTypeClass);
                    }
                    else {
                        final ManagedBean<? extends JdbcType> managedBean = beanRegistry.getBean(jdbcTypeClass);
                        return (JdbcType)managedBean.getBeanInstance();
                    }
                }
            }
            final CollectionIdJdbcTypeCode jdbcTypeCodeAnn = HCANNHelper.findAnnotation(modelXProperty, CollectionIdJdbcTypeCode.class);
            if (jdbcTypeCodeAnn != null && jdbcTypeCodeAnn.value() != Integer.MIN_VALUE) {
                return typeConfiguration.getJdbcTypeRegistry().getDescriptor(jdbcTypeCodeAnn.value());
            }
            else {
                return null;
            }
        });
        this.explicitMutabilityAccess = (Function<TypeConfiguration, MutabilityPlan>)(typeConfiguration -> {
            final CollectionIdMutability mutabilityAnn = HCANNHelper.findAnnotation(modelXProperty, CollectionIdMutability.class);
            if (mutabilityAnn != null) {
                final Class<? extends MutabilityPlan<?>> mutabilityClass = mutabilityAnn.value();
                if (mutabilityClass != null) {
                    return (ImmutableMutabilityPlan<Object>)this.resolveMutability(mutabilityClass);
                }
            }
            if (this.implicitJavaTypeAccess != null) {
                final Class<Object> attributeType = ReflectHelper.getClass(this.implicitJavaTypeAccess.apply(typeConfiguration));
                if (attributeType != null) {
                    final Mutability attributeTypeMutabilityAnn = attributeType.getAnnotation(Mutability.class);
                    if (attributeTypeMutabilityAnn != null) {
                        return (ImmutableMutabilityPlan<Object>)this.resolveMutability(attributeTypeMutabilityAnn.value());
                    }
                    else if (attributeType.isAnnotationPresent(Immutable.class)) {
                        return ImmutableMutabilityPlan.instance();
                    }
                }
            }
            if (this.converterDescriptor != null) {
                final Mutability converterMutabilityAnn = this.converterDescriptor.getAttributeConverterClass().getAnnotation(Mutability.class);
                if (converterMutabilityAnn != null) {
                    return (ImmutableMutabilityPlan<Object>)this.resolveMutability(converterMutabilityAnn.value());
                }
                else if (this.converterDescriptor.getAttributeConverterClass().isAnnotationPresent(Immutable.class)) {
                    return ImmutableMutabilityPlan.instance();
                }
            }
            final Class<? extends UserType<?>> customTypeImpl = Kind.ATTRIBUTE.mappingAccess.customType(modelXProperty);
            if (customTypeImpl != null) {
                final Mutability customTypeMutabilityAnn = customTypeImpl.getAnnotation(Mutability.class);
                if (customTypeMutabilityAnn != null) {
                    return (ImmutableMutabilityPlan<Object>)this.resolveMutability(customTypeMutabilityAnn.value());
                }
                else if (customTypeImpl.isAnnotationPresent(Immutable.class)) {
                    return ImmutableMutabilityPlan.instance();
                }
            }
            return null;
        });
    }
    
    private ManagedBeanRegistry getManagedBeanRegistry() {
        return this.buildingContext.getBootstrapContext().getServiceRegistry().requireService(ManagedBeanRegistry.class);
    }
    
    private void prepareMapKey(final XProperty mapAttribute, final XClass modelPropertyTypeXClass) {
        final XClass mapKeyClass = (modelPropertyTypeXClass == null) ? mapAttribute.getMapKey() : modelPropertyTypeXClass;
        final Type javaType = this.resolveJavaType(mapKeyClass);
        this.implicitJavaTypeAccess = (Function<TypeConfiguration, Type>)(typeConfiguration -> javaType);
        final MapKeyEnumerated mapKeyEnumeratedAnn = mapAttribute.getAnnotation(MapKeyEnumerated.class);
        if (mapKeyEnumeratedAnn != null) {
            this.enumType = mapKeyEnumeratedAnn.value();
        }
        final MapKeyTemporal mapKeyTemporalAnn = mapAttribute.getAnnotation(MapKeyTemporal.class);
        if (mapKeyTemporalAnn != null) {
            this.temporalPrecision = mapKeyTemporalAnn.value();
        }
        final boolean useDeferredBeanContainerAccess = !this.buildingContext.getBuildingOptions().isAllowExtensionsInCdi();
        this.explicitJdbcTypeAccess = (Function<TypeConfiguration, JdbcType>)(typeConfiguration -> {
            final MapKeyJdbcType jdbcTypeAnn = HCANNHelper.findAnnotation(mapAttribute, MapKeyJdbcType.class);
            if (jdbcTypeAnn != null) {
                final Class<? extends JdbcType> jdbcTypeClass = this.normalizeJdbcType(jdbcTypeAnn.value());
                if (jdbcTypeClass != null) {
                    if (useDeferredBeanContainerAccess) {
                        return (JdbcType)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(jdbcTypeClass);
                    }
                    else {
                        return (JdbcType)this.getManagedBeanRegistry().getBean(jdbcTypeClass).getBeanInstance();
                    }
                }
            }
            final MapKeyJdbcTypeCode jdbcTypeCodeAnn = HCANNHelper.findAnnotation(mapAttribute, MapKeyJdbcTypeCode.class);
            if (jdbcTypeCodeAnn != null) {
                final int jdbcTypeCode = jdbcTypeCodeAnn.value();
                if (jdbcTypeCode != Integer.MIN_VALUE) {
                    return typeConfiguration.getJdbcTypeRegistry().getDescriptor(jdbcTypeCode);
                }
            }
            return null;
        });
        this.explicitJavaTypeAccess = (Function<TypeConfiguration, BasicJavaType>)(typeConfiguration -> {
            final MapKeyJavaType javaTypeAnn = HCANNHelper.findAnnotation(mapAttribute, MapKeyJavaType.class);
            if (javaTypeAnn != null) {
                final Class<? extends BasicJavaType<?>> javaTypeClass = normalizeJavaType(javaTypeAnn.value());
                if (javaTypeClass != null) {
                    if (useDeferredBeanContainerAccess) {
                        return (BasicJavaType<?>)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(javaTypeClass);
                    }
                    else {
                        return (BasicJavaType)this.getManagedBeanRegistry().getBean(javaTypeClass).getBeanInstance();
                    }
                }
            }
            final MapKeyClass mapKeyClassAnn = mapAttribute.getAnnotation(MapKeyClass.class);
            if (mapKeyClassAnn != null) {
                return (BasicJavaType)typeConfiguration.getJavaTypeRegistry().getDescriptor(mapKeyClassAnn.value());
            }
            else {
                return null;
            }
        });
        this.explicitMutabilityAccess = (Function<TypeConfiguration, MutabilityPlan>)(typeConfiguration -> {
            final MapKeyMutability mutabilityAnn = HCANNHelper.findAnnotation(mapAttribute, MapKeyMutability.class);
            if (mutabilityAnn != null) {
                final Class<? extends MutabilityPlan<?>> mutabilityClass = mutabilityAnn.value();
                if (mutabilityClass != null) {
                    return (ImmutableMutabilityPlan<Object>)this.resolveMutability(mutabilityClass);
                }
            }
            if (this.implicitJavaTypeAccess != null) {
                final Class<Object> attributeType = ReflectHelper.getClass(this.implicitJavaTypeAccess.apply(typeConfiguration));
                if (attributeType != null) {
                    final Mutability attributeTypeMutabilityAnn = attributeType.getAnnotation(Mutability.class);
                    if (attributeTypeMutabilityAnn != null) {
                        return (ImmutableMutabilityPlan<Object>)this.resolveMutability(attributeTypeMutabilityAnn.value());
                    }
                    else if (attributeType.isAnnotationPresent(Immutable.class)) {
                        return ImmutableMutabilityPlan.instance();
                    }
                }
            }
            if (this.converterDescriptor != null) {
                final Mutability converterMutabilityAnn = this.converterDescriptor.getAttributeConverterClass().getAnnotation(Mutability.class);
                if (converterMutabilityAnn != null) {
                    return (ImmutableMutabilityPlan<Object>)this.resolveMutability(converterMutabilityAnn.value());
                }
                else if (this.converterDescriptor.getAttributeConverterClass().isAnnotationPresent(Immutable.class)) {
                    return ImmutableMutabilityPlan.instance();
                }
            }
            final Class<? extends UserType<?>> customTypeImpl = Kind.MAP_KEY.mappingAccess.customType(mapAttribute);
            if (customTypeImpl != null) {
                final Mutability customTypeMutabilityAnn = customTypeImpl.getAnnotation(Mutability.class);
                if (customTypeMutabilityAnn != null) {
                    return (ImmutableMutabilityPlan<Object>)this.resolveMutability(customTypeMutabilityAnn.value());
                }
                else if (customTypeImpl.isAnnotationPresent(Immutable.class)) {
                    return ImmutableMutabilityPlan.instance();
                }
            }
            return null;
        });
    }
    
    private void prepareListIndex(final XProperty listAttribute) {
        this.implicitJavaTypeAccess = (Function<TypeConfiguration, Type>)(typeConfiguration -> Integer.class);
        final boolean useDeferredBeanContainerAccess = !this.buildingContext.getBuildingOptions().isAllowExtensionsInCdi();
        final ManagedBeanRegistry beanRegistry = this.buildingContext.getBootstrapContext().getServiceRegistry().requireService(ManagedBeanRegistry.class);
        this.explicitJavaTypeAccess = (Function<TypeConfiguration, BasicJavaType>)(typeConfiguration -> {
            final ListIndexJavaType javaTypeAnn = HCANNHelper.findAnnotation(listAttribute, ListIndexJavaType.class);
            if (javaTypeAnn != null) {
                final Class<? extends BasicJavaType<?>> javaTypeClass = normalizeJavaType(javaTypeAnn.value());
                if (javaTypeClass != null) {
                    if (useDeferredBeanContainerAccess) {
                        return (BasicJavaType<?>)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(javaTypeClass);
                    }
                    else {
                        final ManagedBean<? extends BasicJavaType<?>> bean = beanRegistry.getBean(javaTypeClass);
                        return (BasicJavaType)bean.getBeanInstance();
                    }
                }
            }
            return null;
        });
        this.explicitJdbcTypeAccess = (Function<TypeConfiguration, JdbcType>)(typeConfiguration -> {
            final ListIndexJdbcType jdbcTypeAnn = HCANNHelper.findAnnotation(listAttribute, ListIndexJdbcType.class);
            if (jdbcTypeAnn != null) {
                final Class<? extends JdbcType> jdbcTypeClass = this.normalizeJdbcType(jdbcTypeAnn.value());
                if (jdbcTypeClass != null) {
                    if (useDeferredBeanContainerAccess) {
                        return (JdbcType)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(jdbcTypeClass);
                    }
                    else {
                        final ManagedBean<? extends JdbcType> bean2 = beanRegistry.getBean(jdbcTypeClass);
                        return (JdbcType)bean2.getBeanInstance();
                    }
                }
            }
            final ListIndexJdbcTypeCode jdbcTypeCodeAnn = HCANNHelper.findAnnotation(listAttribute, ListIndexJdbcTypeCode.class);
            if (jdbcTypeCodeAnn != null) {
                return typeConfiguration.getJdbcTypeRegistry().getDescriptor(jdbcTypeCodeAnn.value());
            }
            else {
                return null;
            }
        });
    }
    
    private void prepareCollectionElement(final XProperty attributeXProperty, final XClass elementTypeXClass) {
        final XClass xclass = (elementTypeXClass == null && attributeXProperty.isArray()) ? attributeXProperty.getElementClass() : elementTypeXClass;
        final Type javaType = this.resolveJavaType(xclass);
        final Class<Object> javaTypeClass = ReflectHelper.getClass(javaType);
        this.implicitJavaTypeAccess = (Function<TypeConfiguration, Type>)(typeConfiguration -> javaType);
        final Temporal temporalAnn = attributeXProperty.getAnnotation(Temporal.class);
        if (temporalAnn != null) {
            this.temporalPrecision = temporalAnn.value();
            if (this.temporalPrecision == null) {
                throw new IllegalStateException("No jakarta.persistence.TemporalType defined for @jakarta.persistence.Temporal associated with attribute " + attributeXProperty.getDeclaringClass().getName() + "." + attributeXProperty.getName());
            }
        }
        else {
            this.temporalPrecision = null;
        }
        if (javaTypeClass.isEnum()) {
            final Enumerated enumeratedAnn = attributeXProperty.getAnnotation(Enumerated.class);
            if (enumeratedAnn != null) {
                this.enumType = enumeratedAnn.value();
                if (this.enumType == null) {
                    throw new IllegalStateException("ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType was null on @jakarta.persistence.Enumerated  associated with attribute " + attributeXProperty.getDeclaringClass().getName() + "." + attributeXProperty.getName());
                }
            }
        }
        else {
            this.enumType = null;
        }
        this.normalSupplementalDetails(attributeXProperty);
        final ElementCollection elementCollectionAnn = attributeXProperty.getAnnotation(ElementCollection.class);
        if (elementCollectionAnn != null && elementCollectionAnn.targetClass() != null && elementCollectionAnn.targetClass() != Void.TYPE) {
            final Function<TypeConfiguration, BasicJavaType> original = this.explicitJavaTypeAccess;
            this.explicitJavaTypeAccess = (Function<TypeConfiguration, BasicJavaType>)(typeConfiguration -> {
                final BasicJavaType<?> originalResult = original.apply(typeConfiguration);
                if (originalResult != null) {
                    return originalResult;
                }
                else {
                    return (BasicJavaType)typeConfiguration.getJavaTypeRegistry().getDescriptor(elementCollectionAnn.targetClass());
                }
            });
        }
    }
    
    private void prepareBasicAttribute(final String declaringClassName, final XProperty attributeDescriptor, final XClass attributeType) {
        final Type javaType = this.resolveJavaType(attributeType);
        final Class<Object> javaTypeClass = ReflectHelper.getClass(javaType);
        this.implicitJavaTypeAccess = (Function<TypeConfiguration, Type>)(typeConfiguration -> javaType);
        final Temporal temporalAnn = attributeDescriptor.getAnnotation(Temporal.class);
        if (temporalAnn != null) {
            this.temporalPrecision = temporalAnn.value();
            if (this.temporalPrecision == null) {
                throw new IllegalStateException("No jakarta.persistence.TemporalType defined for @jakarta.persistence.Temporal associated with attribute " + attributeDescriptor.getDeclaringClass().getName() + "." + attributeDescriptor.getName());
            }
        }
        else {
            this.temporalPrecision = null;
        }
        final Enumerated enumeratedAnn = attributeDescriptor.getAnnotation(Enumerated.class);
        if (enumeratedAnn != null) {
            this.enumType = enumeratedAnn.value();
            if (!this.canUseEnumerated(javaType, javaTypeClass)) {
                throw new AnnotationException(String.format("Property '%s.%s' is annotated '@Enumerated' but its type '%s' is not an enum", declaringClassName, attributeDescriptor.getName(), attributeType.getName()));
            }
            if (this.enumType == null) {
                throw new IllegalStateException("ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType was null on @jakarta.persistence.Enumerated  associated with attribute " + attributeDescriptor.getDeclaringClass().getName() + "." + attributeDescriptor.getName());
            }
        }
        else {
            this.enumType = null;
        }
        this.normalSupplementalDetails(attributeDescriptor);
    }
    
    private boolean canUseEnumerated(final Type javaType, final Class<Object> javaTypeClass) {
        if (javaTypeClass.isEnum() || (javaTypeClass.isArray() && javaTypeClass.getComponentType().isEnum())) {
            return true;
        }
        if (Collection.class.isAssignableFrom(javaTypeClass)) {
            final Type[] typeArguments = ((ParameterizedType)javaType).getActualTypeArguments();
            if (typeArguments.length != 0) {
                return ReflectHelper.getClass(typeArguments[0]).isEnum();
            }
        }
        return false;
    }
    
    private void prepareAnyDiscriminator(final XProperty modelXProperty) {
        final AnyDiscriminator anyDiscriminatorAnn = HCANNHelper.findAnnotation(modelXProperty, AnyDiscriminator.class);
        this.implicitJavaTypeAccess = (Function<TypeConfiguration, Type>)(typeConfiguration -> {
            if (anyDiscriminatorAnn != null) {
                switch (anyDiscriminatorAnn.value()) {
                    case CHAR: {
                        return Character.class;
                    }
                    case INTEGER: {
                        return (Class<Character>)Integer.class;
                    }
                    default: {
                        return (Class<Character>)String.class;
                    }
                }
            }
            else {
                return (Class<Character>)String.class;
            }
        });
        this.normalJdbcTypeDetails(modelXProperty);
        this.normalMutabilityDetails(modelXProperty);
        final Function<TypeConfiguration, JdbcType> originalJdbcTypeResolution = this.explicitJdbcTypeAccess;
        this.explicitJdbcTypeAccess = (Function<TypeConfiguration, JdbcType>)(typeConfiguration -> {
            final JdbcType originalResolution = originalJdbcTypeResolution.apply(typeConfiguration);
            if (originalResolution != null) {
                return originalResolution;
            }
            else {
                final Class<?> hintedJavaType = this.implicitJavaTypeAccess.apply(typeConfiguration);
                final JavaType<Object> hintedDescriptor = typeConfiguration.getJavaTypeRegistry().getDescriptor(hintedJavaType);
                return hintedDescriptor.getRecommendedJdbcType(typeConfiguration.getCurrentBaseSqlTypeIndicators());
            }
        });
    }
    
    private void prepareAnyKey(final XProperty modelXProperty) {
        this.implicitJavaTypeAccess = (Function<TypeConfiguration, Type>)(typeConfiguration -> null);
        final boolean useDeferredBeanContainerAccess = !this.buildingContext.getBuildingOptions().isAllowExtensionsInCdi();
        this.explicitJavaTypeAccess = (Function<TypeConfiguration, BasicJavaType>)(typeConfiguration -> {
            final AnyKeyJavaType javaTypeAnn = HCANNHelper.findAnnotation(modelXProperty, AnyKeyJavaType.class);
            if (javaTypeAnn != null) {
                final Class<? extends BasicJavaType<?>> javaTypeClass = normalizeJavaType(javaTypeAnn.value());
                if (javaTypeClass != null) {
                    if (useDeferredBeanContainerAccess) {
                        return (BasicJavaType<?>)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(javaTypeClass);
                    }
                    else {
                        return (BasicJavaType)this.getManagedBeanRegistry().getBean(javaTypeClass).getBeanInstance();
                    }
                }
            }
            final AnyKeyJavaClass javaClassAnn = HCANNHelper.findAnnotation(modelXProperty, AnyKeyJavaClass.class);
            if (javaClassAnn != null) {
                return (BasicJavaType)typeConfiguration.getJavaTypeRegistry().getDescriptor(javaClassAnn.value());
            }
            else {
                throw new MappingException("Could not determine key type for '@Any' mapping (specify '@AnyKeyJavaType' or '@AnyKeyJavaClass')");
            }
        });
        this.explicitJdbcTypeAccess = (Function<TypeConfiguration, JdbcType>)(typeConfiguration -> {
            final AnyKeyJdbcType jdbcTypeAnn = HCANNHelper.findAnnotation(modelXProperty, AnyKeyJdbcType.class);
            if (jdbcTypeAnn != null) {
                final Class<? extends JdbcType> jdbcTypeClass = this.normalizeJdbcType(jdbcTypeAnn.value());
                if (jdbcTypeClass != null) {
                    if (useDeferredBeanContainerAccess) {
                        return (JdbcType)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(jdbcTypeClass);
                    }
                    else {
                        final ManagedBean<? extends JdbcType> jtdBean = this.getManagedBeanRegistry().getBean(jdbcTypeClass);
                        return (JdbcType)jtdBean.getBeanInstance();
                    }
                }
            }
            final AnyKeyJdbcTypeCode jdbcTypeCodeAnn = HCANNHelper.findAnnotation(modelXProperty, AnyKeyJdbcTypeCode.class);
            if (jdbcTypeCodeAnn != null && jdbcTypeCodeAnn.value() != Integer.MIN_VALUE) {
                return typeConfiguration.getJdbcTypeRegistry().getDescriptor(jdbcTypeCodeAnn.value());
            }
            else {
                return null;
            }
        });
    }
    
    private void normalJdbcTypeDetails(final XProperty attributeXProperty) {
        this.explicitJdbcTypeAccess = (Function<TypeConfiguration, JdbcType>)(typeConfiguration -> {
            final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JdbcType jdbcTypeAnn = HCANNHelper.findAnnotation(attributeXProperty, ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JdbcType.class);
            if (jdbcTypeAnn != null) {
                final Class<? extends JdbcType> jdbcTypeClass = this.normalizeJdbcType(jdbcTypeAnn.value());
                if (jdbcTypeClass != null) {
                    if (!this.buildingContext.getBuildingOptions().isAllowExtensionsInCdi()) {
                        return (JdbcType)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(jdbcTypeClass);
                    }
                    else {
                        return (JdbcType)this.getManagedBeanRegistry().getBean(jdbcTypeClass).getBeanInstance();
                    }
                }
            }
            final JdbcTypeCode jdbcTypeCodeAnn = HCANNHelper.findAnnotation(attributeXProperty, JdbcTypeCode.class);
            if (jdbcTypeCodeAnn != null) {
                final int jdbcTypeCode = jdbcTypeCodeAnn.value();
                if (jdbcTypeCode != Integer.MIN_VALUE) {
                    final JdbcTypeRegistry jdbcTypeRegistry = typeConfiguration.getJdbcTypeRegistry();
                    if (jdbcTypeRegistry.getConstructor(jdbcTypeCode) != null) {
                        return null;
                    }
                    else {
                        return jdbcTypeRegistry.getDescriptor(jdbcTypeCode);
                    }
                }
            }
            return null;
        });
    }
    
    private void normalMutabilityDetails(final XProperty attributeXProperty) {
        this.explicitMutabilityAccess = (Function<TypeConfiguration, MutabilityPlan>)(typeConfiguration -> {
            final Mutability mutabilityAnn = HCANNHelper.findAnnotation(attributeXProperty, Mutability.class);
            if (mutabilityAnn != null) {
                final Class<? extends MutabilityPlan<?>> mutability = mutabilityAnn.value();
                if (mutability != null) {
                    return (ImmutableMutabilityPlan<Object>)this.resolveMutability(mutability);
                }
            }
            final Immutable immutableAnn = attributeXProperty.getAnnotation(Immutable.class);
            if (immutableAnn != null) {
                return ImmutableMutabilityPlan.instance();
            }
            else {
                if (this.explicitJavaTypeAccess != null || this.implicitJavaTypeAccess != null) {
                    Class<?> attributeType = null;
                    if (this.explicitJavaTypeAccess != null) {
                        final BasicJavaType<?> jtd = this.explicitJavaTypeAccess.apply(typeConfiguration);
                        if (jtd != null) {
                            attributeType = jtd.getJavaTypeClass();
                        }
                    }
                    if (attributeType == null) {
                        final Type javaType = this.implicitJavaTypeAccess.apply(typeConfiguration);
                        if (javaType != null) {
                            attributeType = ReflectHelper.getClass(javaType);
                        }
                    }
                    if (attributeType != null) {
                        final Mutability classMutability = attributeType.getAnnotation(Mutability.class);
                        if (classMutability != null) {
                            final Class<? extends MutabilityPlan<?>> mutability2 = classMutability.value();
                            if (mutability2 != null) {
                                return (ImmutableMutabilityPlan<Object>)this.resolveMutability(mutability2);
                            }
                        }
                        final Immutable classImmutable = attributeType.getAnnotation(Immutable.class);
                        if (classImmutable != null) {
                            return ImmutableMutabilityPlan.instance();
                        }
                    }
                }
                if (this.converterDescriptor != null) {
                    final Mutability converterMutabilityAnn = this.converterDescriptor.getAttributeConverterClass().getAnnotation(Mutability.class);
                    if (converterMutabilityAnn != null) {
                        final Class<? extends MutabilityPlan<?>> mutability3 = converterMutabilityAnn.value();
                        return (ImmutableMutabilityPlan<Object>)this.resolveMutability(mutability3);
                    }
                    else {
                        final Immutable converterImmutableAnn = this.converterDescriptor.getAttributeConverterClass().getAnnotation(Immutable.class);
                        if (converterImmutableAnn != null) {
                            return ImmutableMutabilityPlan.instance();
                        }
                    }
                }
                final Class<? extends UserType<?>> customTypeImpl = Kind.ATTRIBUTE.mappingAccess.customType(attributeXProperty);
                if (customTypeImpl != null) {
                    final Mutability customTypeMutabilityAnn = customTypeImpl.getAnnotation(Mutability.class);
                    if (customTypeMutabilityAnn != null) {
                        final Class<? extends MutabilityPlan<?>> mutability4 = customTypeMutabilityAnn.value();
                        return (ImmutableMutabilityPlan<Object>)this.resolveMutability(mutability4);
                    }
                    else {
                        final Immutable customTypeImmutableAnn = customTypeImpl.getAnnotation(Immutable.class);
                        if (customTypeImmutableAnn != null) {
                            return ImmutableMutabilityPlan.instance();
                        }
                    }
                }
                return null;
            }
        });
    }
    
    private <T> MutabilityPlan<T> resolveMutability(final Class<? extends MutabilityPlan> mutability) {
        if (mutability.equals(Immutability.class)) {
            return Immutability.instance();
        }
        if (mutability.equals(ImmutableMutabilityPlan.class)) {
            return (MutabilityPlan<T>)ImmutableMutabilityPlan.instance();
        }
        if (!this.buildingContext.getBuildingOptions().isAllowExtensionsInCdi()) {
            return FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(mutability);
        }
        return (MutabilityPlan)this.getManagedBeanRegistry().getBean(mutability).getBeanInstance();
    }
    
    private void normalSupplementalDetails(final XProperty attributeXProperty) {
        this.explicitJavaTypeAccess = (Function<TypeConfiguration, BasicJavaType>)(typeConfiguration -> {
            final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JavaType javaType = HCANNHelper.findAnnotation(attributeXProperty, ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JavaType.class);
            if (javaType != null) {
                final Class<? extends BasicJavaType<?>> javaTypeClass = normalizeJavaType(javaType.value());
                if (javaTypeClass != null) {
                    if (!this.buildingContext.getBuildingOptions().isAllowExtensionsInCdi()) {
                        return (BasicJavaType<?>)FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(javaTypeClass);
                    }
                    else {
                        return (BasicJavaType)this.getManagedBeanRegistry().getBean(javaTypeClass).getBeanInstance();
                    }
                }
            }
            final Target targetAnn = HCANNHelper.findAnnotation(attributeXProperty, Target.class);
            if (targetAnn != null) {
                return (BasicJavaType)typeConfiguration.getJavaTypeRegistry().getDescriptor(targetAnn.value());
            }
            else {
                return null;
            }
        });
        final JdbcTypeCode jdbcType = HCANNHelper.findAnnotation(attributeXProperty, JdbcTypeCode.class);
        if (jdbcType != null) {
            this.jdbcTypeCode = jdbcType.value();
        }
        this.normalJdbcTypeDetails(attributeXProperty);
        this.normalMutabilityDetails(attributeXProperty);
        final Enumerated enumerated = attributeXProperty.getAnnotation(Enumerated.class);
        if (enumerated != null) {
            this.enumType = enumerated.value();
        }
        final Temporal temporal = attributeXProperty.getAnnotation(Temporal.class);
        if (temporal != null) {
            this.temporalPrecision = temporal.value();
        }
        final TimeZoneStorage timeZoneStorage = attributeXProperty.getAnnotation(TimeZoneStorage.class);
        if (timeZoneStorage != null) {
            this.timeZoneStorageType = timeZoneStorage.value();
            final TimeZoneColumn timeZoneColumnAnn = attributeXProperty.getAnnotation(TimeZoneColumn.class);
            if (timeZoneColumnAnn != null && this.timeZoneStorageType != TimeZoneStorageType.AUTO && this.timeZoneStorageType != TimeZoneStorageType.COLUMN) {
                throw new IllegalStateException("@TimeZoneColumn can not be used in conjunction with @TimeZoneStorage( " + this.timeZoneStorageType + " ) with attribute " + attributeXProperty.getDeclaringClass().getName() + "." + attributeXProperty.getName());
            }
        }
        final PartitionKey partitionKey = attributeXProperty.getAnnotation(PartitionKey.class);
        if (partitionKey != null) {
            this.partitionKey = true;
        }
    }
    
    private static Class<? extends UserType<?>> normalizeUserType(final Class<? extends UserType<?>> userType) {
        return userType;
    }
    
    private Class<? extends JdbcType> normalizeJdbcType(final Class<? extends JdbcType> jdbcType) {
        return jdbcType;
    }
    
    private static Class<? extends BasicJavaType<?>> normalizeJavaType(final Class<? extends BasicJavaType<?>> javaType) {
        return javaType;
    }
    
    private Type resolveJavaType(final XClass returnedClassOrElement) {
        return this.buildingContext.getBootstrapContext().getReflectionManager().toType(returnedClassOrElement);
    }
    
    @Override
    public Dialect getDialect() {
        return this.buildingContext.getMetadataCollector().getDatabase().getDialect();
    }
    
    private void applyJpaConverter(final XProperty property, final ConverterDescriptor attributeConverterDescriptor) {
        if (attributeConverterDescriptor == null) {
            return;
        }
        BasicValueBinder.LOG.debugf("Applying JPA converter [%s:%s]", this.persistentClassName, property.getName());
        if (property.isAnnotationPresent(Id.class)) {
            BasicValueBinder.LOG.debugf("Skipping AttributeConverter checks for Id attribute [%s]", property.getName());
            return;
        }
        if (property.isAnnotationPresent(Version.class)) {
            BasicValueBinder.LOG.debugf("Skipping AttributeConverter checks for version attribute [%s]", property.getName());
            return;
        }
        if (this.kind == Kind.MAP_KEY) {
            if (property.isAnnotationPresent(MapKeyTemporal.class)) {
                BasicValueBinder.LOG.debugf("Skipping AttributeConverter checks for map-key annotated as MapKeyTemporal [%s]", property.getName());
                return;
            }
            if (property.isAnnotationPresent(MapKeyEnumerated.class)) {
                BasicValueBinder.LOG.debugf("Skipping AttributeConverter checks for map-key annotated as MapKeyEnumerated [%s]", property.getName());
                return;
            }
        }
        else {
            if (property.isAnnotationPresent(Temporal.class)) {
                BasicValueBinder.LOG.debugf("Skipping AttributeConverter checks for Temporal attribute [%s]", property.getName());
                return;
            }
            if (property.isAnnotationPresent(Enumerated.class)) {
                BasicValueBinder.LOG.debugf("Skipping AttributeConverter checks for Enumerated attribute [%s]", property.getName());
                return;
            }
        }
        if (this.isAssociation()) {
            BasicValueBinder.LOG.debugf("Skipping AttributeConverter checks for association attribute [%s]", property.getName());
            return;
        }
        this.converterDescriptor = attributeConverterDescriptor;
    }
    
    private boolean isAssociation() {
        return this.referencedEntityName != null;
    }
    
    public void setExplicitType(final String explicitType) {
        this.explicitBasicTypeName = explicitType;
    }
    
    public BasicValue make() {
        if (this.basicValue != null) {
            return this.basicValue;
        }
        this.columns.checkPropertyConsistency();
        BasicValueBinder.LOG.debugf("building BasicValue for %s", this.propertyName);
        if (this.table == null) {
            this.table = this.columns.getTable();
        }
        this.basicValue = new BasicValue(this.buildingContext, this.table);
        if (this.columns.getPropertyHolder().isComponent()) {
            final ComponentPropertyHolder propertyHolder = (ComponentPropertyHolder)this.columns.getPropertyHolder();
            this.basicValue.setAggregateColumn(propertyHolder.getAggregateColumn());
        }
        if (this.isNationalized()) {
            this.basicValue.makeNationalized();
        }
        if (this.isLob()) {
            this.basicValue.makeLob();
        }
        if (this.enumType != null) {
            this.basicValue.setEnumerationStyle(this.enumType);
        }
        if (this.timeZoneStorageType != null) {
            this.basicValue.setTimeZoneStorageType(this.timeZoneStorageType);
        }
        this.basicValue.setPartitionKey(this.partitionKey);
        if (this.temporalPrecision != null) {
            this.basicValue.setTemporalPrecision(this.temporalPrecision);
        }
        if (this.jdbcTypeCode != null) {
            this.basicValue.setExplicitJdbcTypeCode(this.jdbcTypeCode);
        }
        this.linkWithValue();
        final boolean isInSecondPass = this.buildingContext.getMetadataCollector().isInSecondPass();
        if (!isInSecondPass) {
            this.buildingContext.getMetadataCollector().addSecondPass(new SetBasicValueTypeSecondPass(this));
        }
        else {
            this.fillSimpleValue();
        }
        return this.basicValue;
    }
    
    public void linkWithValue() {
        final InFlightMetadataCollector collector = this.buildingContext.getMetadataCollector();
        final AnnotatedColumn firstColumn = this.columns.getColumns().get(0);
        if (!collector.isInSecondPass() && firstColumn.isNameDeferred() && this.referencedEntityName != null) {
            final AnnotatedJoinColumns joinColumns = new AnnotatedJoinColumns();
            joinColumns.setBuildingContext(this.buildingContext);
            joinColumns.setPropertyHolder(this.columns.getPropertyHolder());
            joinColumns.setPropertyName(this.columns.getPropertyName());
            for (final AnnotatedColumn column : this.columns.getColumns()) {
                column.setParent(joinColumns);
            }
            collector.addSecondPass(new PkDrivenByDefaultMapsIdSecondPass(this.referencedEntityName, joinColumns, this.basicValue));
        }
        else if (this.aggregateComponent != null) {
            assert this.columns.getColumns().size() == 1;
            firstColumn.linkWithAggregateValue(this.basicValue, this.aggregateComponent);
        }
        else {
            for (final AnnotatedColumn column2 : this.columns.getColumns()) {
                column2.linkWithValue(this.basicValue);
            }
        }
    }
    
    public void fillSimpleValue() {
        BasicValueBinder.LOG.debugf("Starting `BasicValueBinder#fillSimpleValue` for %s", this.propertyName);
        final String explicitBasicTypeName = (this.explicitBasicTypeName != null) ? this.explicitBasicTypeName : this.timeStampVersionType;
        this.basicValue.setExplicitTypeName(explicitBasicTypeName);
        this.basicValue.setExplicitTypeParams(this.explicitLocalTypeParams);
        Class<?> typeClass = null;
        if (explicitBasicTypeName != null) {
            final TypeDefinition typeDefinition = this.buildingContext.getTypeDefinitionRegistry().resolve(explicitBasicTypeName);
            if (typeDefinition == null) {
                final BasicType<?> registeredType = this.getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(explicitBasicTypeName);
                if (registeredType == null) {
                    typeClass = this.buildingContext.getBootstrapContext().getClassLoaderAccess().classForName(explicitBasicTypeName);
                }
            }
            else {
                typeClass = typeDefinition.getTypeImplementorClass();
            }
        }
        else if (this.enumType != null || this.isEnum()) {
            typeClass = ru.elementcraft.commons.__libraries__.org.hibernate.type.EnumType.class;
        }
        else if (this.isLob || this.isSerializable()) {
            typeClass = SerializableToBlobType.class;
        }
        if ((this.explicitCustomType != null && DynamicParameterizedType.class.isAssignableFrom(this.explicitCustomType)) || (typeClass != null && DynamicParameterizedType.class.isAssignableFrom(typeClass))) {
            this.basicValue.setTypeParameters(this.createDynamicParameterizedTypeParameters());
        }
        if (this.converterDescriptor != null) {
            this.basicValue.setJpaAttributeConverterDescriptor(this.converterDescriptor);
        }
        if (this.implicitJavaTypeAccess != null) {
            this.basicValue.setImplicitJavaTypeAccess(this.implicitJavaTypeAccess);
        }
        if (this.explicitJavaTypeAccess != null) {
            this.basicValue.setExplicitJavaTypeAccess(this.explicitJavaTypeAccess);
        }
        if (this.explicitJdbcTypeAccess != null) {
            this.basicValue.setExplicitJdbcTypeAccess(this.explicitJdbcTypeAccess);
        }
        if (this.explicitMutabilityAccess != null) {
            this.basicValue.setExplicitMutabilityPlanAccess(this.explicitMutabilityAccess);
        }
        if (this.enumType != null) {
            this.basicValue.setEnumerationStyle(this.enumType);
        }
        if (this.timeZoneStorageType != null) {
            this.basicValue.setTimeZoneStorageType(this.timeZoneStorageType);
        }
        if (this.temporalPrecision != null) {
            this.basicValue.setTemporalPrecision(this.temporalPrecision);
        }
        if (this.isLob()) {
            this.basicValue.makeLob();
        }
        if (this.isNationalized()) {
            this.basicValue.makeNationalized();
        }
        if (this.explicitCustomType != null) {
            this.basicValue.setExplicitCustomType(this.explicitCustomType);
        }
    }
    
    private Map<String, Object> createDynamicParameterizedTypeParameters() {
        final Map<String, Object> parameters = new HashMap<String, Object>();
        if (this.returnedClassName == null) {
            throw new MappingException("Returned class name not specified for basic mapping: " + this.xproperty.getName());
        }
        parameters.put("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.returnedClass", this.returnedClassName);
        parameters.put("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.xproperty", this.xproperty);
        parameters.put("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.propertyName", this.xproperty.getName());
        parameters.put("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.dynamic", Boolean.toString(true));
        parameters.put("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.primaryKey", Boolean.toString(this.kind == Kind.MAP_KEY));
        if (this.persistentClassName != null) {
            parameters.put("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.entityClass", this.persistentClassName);
        }
        if (this.returnedClassName != null) {
            parameters.put("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.returnedClass", this.returnedClassName);
        }
        if (this.accessType != null) {
            parameters.put("ru.elementcraft.commons.__libraries__.org.hibernate.type.ParameterType.accessType", this.accessType.getType());
        }
        if (this.explicitLocalTypeParams != null) {
            parameters.putAll(this.explicitLocalTypeParams);
        }
        return parameters;
    }
    
    private boolean isEnum() {
        Class<?> clazz = null;
        if (this.implicitJavaTypeAccess != null) {
            Type type = this.implicitJavaTypeAccess.apply(this.getTypeConfiguration());
            if (type instanceof ParameterizedType) {
                type = ((ParameterizedType)type).getRawType();
            }
            if (type instanceof Class) {
                clazz = (Class)type;
            }
        }
        return clazz != null && clazz.isEnum();
    }
    
    private boolean isSerializable() {
        Class<?> clazz = null;
        if (this.implicitJavaTypeAccess != null) {
            Type type = this.implicitJavaTypeAccess.apply(this.getTypeConfiguration());
            if (type instanceof ParameterizedType) {
                type = ((ParameterizedType)type).getRawType();
            }
            if (type instanceof Class) {
                clazz = (Class)type;
            }
        }
        return clazz != null && Serializable.class.isAssignableFrom(clazz);
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, BasicValueBinder.class.getName());
    }
    
    public enum Kind
    {
        ATTRIBUTE((BasicMappingAccess)ValueMappingAccess.INSTANCE), 
        ANY_DISCRIMINATOR((BasicMappingAccess)AnyDiscriminatorMappingAccess.INSTANCE), 
        ANY_KEY((BasicMappingAccess)AnyKeyMappingAccess.INSTANCE), 
        MAP_KEY((BasicMappingAccess)MapKeyMappingAccess.INSTANCE), 
        COLLECTION_ELEMENT((BasicMappingAccess)ValueMappingAccess.INSTANCE), 
        COLLECTION_ID((BasicMappingAccess)CollectionIdMappingAccess.INSTANCE), 
        LIST_INDEX((BasicMappingAccess)ListIndexMappingAccess.INSTANCE);
        
        private final BasicMappingAccess mappingAccess;
        
        private Kind(final BasicMappingAccess mappingAccess) {
            this.mappingAccess = mappingAccess;
        }
    }
    
    private static class ValueMappingAccess implements BasicMappingAccess
    {
        public static final ValueMappingAccess INSTANCE;
        
        @Override
        public Class<? extends UserType<?>> customType(final XProperty xProperty) {
            final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Type customType = HCANNHelper.findAnnotation(xProperty, ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Type.class);
            if (customType == null) {
                return null;
            }
            return BasicValueBinder.normalizeUserType(customType.value());
        }
        
        @Override
        public Parameter[] customTypeParameters(final XProperty xProperty) {
            final ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Type customType = HCANNHelper.findAnnotation(xProperty, ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Type.class);
            if (customType == null) {
                return null;
            }
            return customType.parameters();
        }
        
        static {
            INSTANCE = new ValueMappingAccess();
        }
    }
    
    private static class AnyDiscriminatorMappingAccess implements BasicMappingAccess
    {
        public static final AnyDiscriminatorMappingAccess INSTANCE;
        private static final Parameter[] EMPTY_PARAMS;
        
        @Override
        public Class<? extends UserType<?>> customType(final XProperty xProperty) {
            return null;
        }
        
        @Override
        public Parameter[] customTypeParameters(final XProperty xProperty) {
            return AnyDiscriminatorMappingAccess.EMPTY_PARAMS;
        }
        
        static {
            INSTANCE = new AnyDiscriminatorMappingAccess();
            EMPTY_PARAMS = new Parameter[0];
        }
    }
    
    private static class AnyKeyMappingAccess implements BasicMappingAccess
    {
        public static final AnyKeyMappingAccess INSTANCE;
        private static final Parameter[] EMPTY_PARAMS;
        
        @Override
        public Class<? extends UserType<?>> customType(final XProperty xProperty) {
            return null;
        }
        
        @Override
        public Parameter[] customTypeParameters(final XProperty xProperty) {
            return AnyKeyMappingAccess.EMPTY_PARAMS;
        }
        
        static {
            INSTANCE = new AnyKeyMappingAccess();
            EMPTY_PARAMS = new Parameter[0];
        }
    }
    
    private static class MapKeyMappingAccess implements BasicMappingAccess
    {
        public static final MapKeyMappingAccess INSTANCE;
        
        @Override
        public Class<? extends UserType<?>> customType(final XProperty xProperty) {
            final MapKeyType customType = HCANNHelper.findAnnotation(xProperty, MapKeyType.class);
            if (customType == null) {
                return null;
            }
            return BasicValueBinder.normalizeUserType(customType.value());
        }
        
        @Override
        public Parameter[] customTypeParameters(final XProperty xProperty) {
            final MapKeyType customType = HCANNHelper.findAnnotation(xProperty, MapKeyType.class);
            if (customType == null) {
                return null;
            }
            return customType.parameters();
        }
        
        static {
            INSTANCE = new MapKeyMappingAccess();
        }
    }
    
    private static class CollectionIdMappingAccess implements BasicMappingAccess
    {
        public static final CollectionIdMappingAccess INSTANCE;
        
        @Override
        public Class<? extends UserType<?>> customType(final XProperty xProperty) {
            final CollectionIdType customType = HCANNHelper.findAnnotation(xProperty, CollectionIdType.class);
            if (customType == null) {
                return null;
            }
            return BasicValueBinder.normalizeUserType(customType.value());
        }
        
        @Override
        public Parameter[] customTypeParameters(final XProperty xProperty) {
            final CollectionIdType customType = HCANNHelper.findAnnotation(xProperty, CollectionIdType.class);
            if (customType == null) {
                return null;
            }
            return customType.parameters();
        }
        
        static {
            INSTANCE = new CollectionIdMappingAccess();
        }
    }
    
    private static class ListIndexMappingAccess implements BasicMappingAccess
    {
        public static final ListIndexMappingAccess INSTANCE;
        
        @Override
        public Class<? extends UserType<?>> customType(final XProperty xProperty) {
            return null;
        }
        
        @Override
        public Parameter[] customTypeParameters(final XProperty xProperty) {
            return null;
        }
        
        static {
            INSTANCE = new ListIndexMappingAccess();
        }
    }
    
    private interface BasicMappingAccess
    {
        Class<? extends UserType<?>> customType(final XProperty p0);
        
        Parameter[] customTypeParameters(final XProperty p0);
    }
}
