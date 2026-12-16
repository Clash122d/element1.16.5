// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FilterDefs;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ConvertedBasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.JpaAttributeConverterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.GenericsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CustomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.internal.FallbackBeanInstanceProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ParamDef;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Locale;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FilterDef;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

class FilterDefBinder
{
    private static final CoreMessageLogger LOG;
    
    public static void bindFilterDef(final FilterDef filterDef, final MetadataBuildingContext context) {
        final String name = filterDef.name();
        if (context.getMetadataCollector().getFilterDefinition(name) != null) {
            throw new AnnotationException("Multiple '@FilterDef' annotations define a filter named '" + name);
        }
        Map<String, JdbcMapping> explicitParamJaMappings;
        Map<String, ManagedBean<? extends Supplier<?>>> parameterResolvers;
        if (filterDef.parameters().length == 0) {
            explicitParamJaMappings = Collections.emptyMap();
            parameterResolvers = Collections.emptyMap();
        }
        else {
            explicitParamJaMappings = new HashMap<String, JdbcMapping>();
            parameterResolvers = new HashMap<String, ManagedBean<? extends Supplier<?>>>();
            for (final ParamDef paramDef : filterDef.parameters()) {
                final JdbcMapping jdbcMapping = resolveFilterParamType(paramDef.type(), context);
                if (jdbcMapping == null) {
                    throw new MappingException(String.format(Locale.ROOT, "Unable to resolve type specified for parameter (%s) defined for @FilterDef (%s)", paramDef.name(), name));
                }
                explicitParamJaMappings.put(paramDef.name(), jdbcMapping);
                if (paramDef.resolver() != Supplier.class) {
                    parameterResolvers.put(paramDef.name(), resolveParamResolver(paramDef, context));
                }
            }
        }
        final FilterDefinition filterDefinition = new FilterDefinition(name, filterDef.defaultCondition(), explicitParamJaMappings, parameterResolvers, filterDef.autoEnabled(), filterDef.applyToLoadByKey());
        FilterDefBinder.LOG.debugf("Binding filter definition: %s", filterDefinition.getFilterName());
        context.getMetadataCollector().addFilterDefinition(filterDefinition);
    }
    
    private static ManagedBean<? extends Supplier<?>> resolveParamResolver(final ParamDef paramDef, final MetadataBuildingContext context) {
        final Class<? extends Supplier> clazz = paramDef.resolver();
        assert clazz != Supplier.class;
        final BootstrapContext bootstrapContext = context.getBootstrapContext();
        return bootstrapContext.getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(clazz, bootstrapContext.getCustomTypeProducer());
    }
    
    private static JdbcMapping resolveFilterParamType(final Class<?> type, final MetadataBuildingContext context) {
        if (UserType.class.isAssignableFrom(type)) {
            return resolveUserType((Class<UserType<?>>)type, context);
        }
        if (AttributeConverter.class.isAssignableFrom(type)) {
            return resolveAttributeConverter((Class<AttributeConverter<?, ?>>)type, context);
        }
        if (JavaType.class.isAssignableFrom(type)) {
            return resolveJavaType((Class<JavaType<?>>)type, context);
        }
        return resolveBasicType(type, context);
    }
    
    private static BasicType<Object> resolveBasicType(final Class<?> type, final MetadataBuildingContext context) {
        final TypeConfiguration typeConfiguration = context.getBootstrapContext().getTypeConfiguration();
        final JavaType<Object> jtd = typeConfiguration.getJavaTypeRegistry().findDescriptor(type);
        if (jtd != null) {
            final JdbcType jdbcType = jtd.getRecommendedJdbcType(new JdbcTypeIndicators() {
                @Override
                public TypeConfiguration getTypeConfiguration() {
                    return typeConfiguration;
                }
                
                @Override
                public int getPreferredSqlTypeCodeForBoolean() {
                    return context.getPreferredSqlTypeCodeForBoolean();
                }
                
                @Override
                public int getPreferredSqlTypeCodeForDuration() {
                    return context.getPreferredSqlTypeCodeForDuration();
                }
                
                @Override
                public int getPreferredSqlTypeCodeForUuid() {
                    return context.getPreferredSqlTypeCodeForUuid();
                }
                
                @Override
                public int getPreferredSqlTypeCodeForInstant() {
                    return context.getPreferredSqlTypeCodeForInstant();
                }
                
                @Override
                public int getPreferredSqlTypeCodeForArray() {
                    return context.getPreferredSqlTypeCodeForArray();
                }
                
                @Override
                public Dialect getDialect() {
                    return context.getMetadataCollector().getDatabase().getDialect();
                }
            });
            return typeConfiguration.getBasicTypeRegistry().resolve(jtd, jdbcType);
        }
        return null;
    }
    
    private static JdbcMapping resolveUserType(final Class<UserType<?>> userTypeClass, final MetadataBuildingContext context) {
        final BootstrapContext bootstrapContext = context.getBootstrapContext();
        final UserType<?> userType = context.getBuildingOptions().isAllowExtensionsInCdi() ? bootstrapContext.getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(userTypeClass).getBeanInstance() : FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(userTypeClass);
        return new CustomType<Object>(userType, bootstrapContext.getTypeConfiguration());
    }
    
    private static JdbcMapping resolveAttributeConverter(final Class<AttributeConverter<?, ?>> type, final MetadataBuildingContext context) {
        final BootstrapContext bootstrapContext = context.getBootstrapContext();
        final ManagedBean<AttributeConverter<?, ?>> bean = bootstrapContext.getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(type);
        final TypeConfiguration typeConfiguration = bootstrapContext.getTypeConfiguration();
        final JavaTypeRegistry jtdRegistry = typeConfiguration.getJavaTypeRegistry();
        final ParameterizedType converterParameterizedType = GenericsHelper.extractParameterizedType(bean.getBeanClass());
        final Class<?> domainJavaClass = GenericsHelper.extractClass(converterParameterizedType.getActualTypeArguments()[0]);
        final Class<?> relationalJavaClass = GenericsHelper.extractClass(converterParameterizedType.getActualTypeArguments()[1]);
        final JavaType<?> domainJtd = jtdRegistry.resolveDescriptor(domainJavaClass);
        final JavaType<?> relationalJtd = jtdRegistry.resolveDescriptor(relationalJavaClass);
        final JavaType<? extends AttributeConverter<?, ?>> converterJtd = jtdRegistry.resolveDescriptor(bean.getBeanClass());
        final JpaAttributeConverterImpl<?, ?> valueConverter = new JpaAttributeConverterImpl<Object, Object>(bean, converterJtd, domainJtd, relationalJtd);
        return new ConvertedBasicTypeImpl<Object>("converted::" + valueConverter.getConverterJavaType().getTypeName(), String.format("BasicType adapter for AttributeConverter<%s,%s>", domainJtd.getTypeName(), relationalJtd.getTypeName()), relationalJtd.getRecommendedJdbcType(typeConfiguration.getCurrentBaseSqlTypeIndicators()), (BasicValueConverter<?, ?>)valueConverter);
    }
    
    private static JdbcMapping resolveJavaType(final Class<JavaType<?>> type, final MetadataBuildingContext context) {
        final TypeConfiguration typeConfiguration = context.getBootstrapContext().getTypeConfiguration();
        final JavaType<?> jtd = getJavaType(type, context, typeConfiguration);
        final JdbcType jdbcType = jtd.getRecommendedJdbcType(typeConfiguration.getCurrentBaseSqlTypeIndicators());
        return typeConfiguration.getBasicTypeRegistry().resolve(jtd, jdbcType);
    }
    
    private static JavaType<?> getJavaType(final Class<JavaType<?>> javaTypeClass, final MetadataBuildingContext context, final TypeConfiguration typeConfiguration) {
        final JavaType<?> registeredJtd = typeConfiguration.getJavaTypeRegistry().findDescriptor(javaTypeClass);
        if (registeredJtd != null) {
            return registeredJtd;
        }
        if (!context.getBuildingOptions().isAllowExtensionsInCdi()) {
            return FallbackBeanInstanceProducer.INSTANCE.produceBeanInstance(javaTypeClass);
        }
        return context.getBootstrapContext().getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(javaTypeClass).getBeanInstance();
    }
    
    public static void bindFilterDefs(final XAnnotatedElement annotatedElement, final MetadataBuildingContext context) {
        final FilterDef filterDef = annotatedElement.getAnnotation(FilterDef.class);
        final FilterDefs filterDefs = BinderHelper.getOverridableAnnotation(annotatedElement, FilterDefs.class, context);
        if (filterDef != null) {
            bindFilterDef(filterDef, context);
        }
        if (filterDefs != null) {
            for (final FilterDef def : filterDefs.value()) {
                bindFilterDef(def, context);
            }
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(FilterDefBinder.class);
    }
}
