// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.CustomMutabilityConvertedPrimitiveBasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.CustomMutabilityConvertedBasicTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.AttributeConverterMutabilityPlanImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Immutable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ClassBasedConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.JpaAttributeConverterCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;

public class NamedConverterResolution<J> implements BasicValue.Resolution<J>
{
    private final JavaType<J> domainJtd;
    private final JavaType<?> relationalJtd;
    private final JdbcType jdbcType;
    private final JpaAttributeConverter<J, ?> valueConverter;
    private final MutabilityPlan<J> mutabilityPlan;
    private final JdbcMapping jdbcMapping;
    private final BasicType<J> legacyResolvedType;
    
    public static <T> NamedConverterResolution<T> from(final ConverterDescriptor converterDescriptor, final Function<TypeConfiguration, BasicJavaType> explicitJtdAccess, final Function<TypeConfiguration, JdbcType> explicitStdAccess, final Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess, final Type resolvedJavaType, final JdbcTypeIndicators sqlTypeIndicators, final JpaAttributeConverterCreationContext converterCreationContext, final MetadataBuildingContext context) {
        return fromInternal(explicitJtdAccess, explicitStdAccess, explicitMutabilityPlanAccess, converter(converterCreationContext, converterDescriptor), resolvedJavaType, sqlTypeIndicators, context);
    }
    
    public static <T> NamedConverterResolution<T> from(final String name, final Function<TypeConfiguration, BasicJavaType> explicitJtdAccess, final Function<TypeConfiguration, JdbcType> explicitStdAccess, final Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess, final JdbcTypeIndicators sqlTypeIndicators, final JpaAttributeConverterCreationContext converterCreationContext, final MetadataBuildingContext context) {
        assert name.startsWith("converted::");
        final String converterClassName = name.substring("converted::".length());
        final ClassBasedConverterDescriptor converterDescriptor = new ClassBasedConverterDescriptor(context.getBootstrapContext().getServiceRegistry().requireService(ClassLoaderService.class).classForName(converterClassName), context.getBootstrapContext().getClassmateContext());
        return fromInternal(explicitJtdAccess, explicitStdAccess, explicitMutabilityPlanAccess, converter(converterCreationContext, converterDescriptor), null, sqlTypeIndicators, context);
    }
    
    private static <T> JpaAttributeConverter<T, ?> converter(final JpaAttributeConverterCreationContext converterCreationContext, final ConverterDescriptor converterDescriptor) {
        return (JpaAttributeConverter<T, ?>)converterDescriptor.createJpaAttributeConverter(converterCreationContext);
    }
    
    private static <T> NamedConverterResolution<T> fromInternal(final Function<TypeConfiguration, BasicJavaType> explicitJtdAccess, final Function<TypeConfiguration, JdbcType> explicitStdAccess, final Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess, final JpaAttributeConverter<T, ?> converter, final Type resolvedJavaType, final JdbcTypeIndicators sqlTypeIndicators, final MetadataBuildingContext context) {
        final TypeConfiguration typeConfiguration = context.getBootstrapContext().getTypeConfiguration();
        final JavaType<T> explicitJtd = (explicitJtdAccess != null) ? ((JavaType)explicitJtdAccess.apply(typeConfiguration)) : null;
        final JavaType<T> domainJtd = (explicitJtd != null) ? explicitJtd : converter.getDomainJavaType();
        final JdbcType explicitJdbcType = (explicitStdAccess != null) ? explicitStdAccess.apply(typeConfiguration) : null;
        final JavaType<?> relationalJtd = converter.getRelationalJavaType();
        final JdbcType jdbcType = (explicitJdbcType != null) ? explicitJdbcType : relationalJtd.getRecommendedJdbcType(sqlTypeIndicators);
        final MutabilityPlan<T> mutabilityPlan = determineMutabilityPlan(explicitMutabilityPlanAccess, typeConfiguration, converter, domainJtd);
        final Class<T> primitiveClass = (resolvedJavaType instanceof Class && ((Class)resolvedJavaType).isPrimitive()) ? ((Class)resolvedJavaType) : null;
        return new NamedConverterResolution<T>(domainJtd, relationalJtd, jdbcType, converter, mutabilityPlan, primitiveClass, context.getBootstrapContext().getTypeConfiguration());
    }
    
    private static <T> MutabilityPlan<T> determineMutabilityPlan(final Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess, final TypeConfiguration typeConfiguration, final JpaAttributeConverter<T, ?> converter, final JavaType<T> domainJtd) {
        final MutabilityPlan<T> explicitMutabilityPlan = (explicitMutabilityPlanAccess != null) ? explicitMutabilityPlanAccess.apply(typeConfiguration) : null;
        if (explicitMutabilityPlan != null) {
            return explicitMutabilityPlan;
        }
        if (converter.getConverterJavaType().getJavaTypeClass().isAnnotationPresent(Immutable.class)) {
            return (MutabilityPlan<T>)ImmutableMutabilityPlan.instance();
        }
        if (!domainJtd.getMutabilityPlan().isMutable() && !isCollection(domainJtd.getJavaTypeClass())) {
            return (MutabilityPlan<T>)ImmutableMutabilityPlan.instance();
        }
        return new AttributeConverterMutabilityPlanImpl<T>(converter, true);
    }
    
    private static boolean isCollection(final Class<?> javaType) {
        return Collection.class.isAssignableFrom(javaType) || Map.class.isAssignableFrom(javaType);
    }
    
    public NamedConverterResolution(final JavaType<J> domainJtd, final JavaType<?> relationalJtd, final JdbcType jdbcType, final JpaAttributeConverter<J, ?> valueConverter, final MutabilityPlan<J> mutabilityPlan, final Class<J> primitiveClass, final TypeConfiguration typeConfiguration) {
        assert domainJtd != null;
        this.domainJtd = domainJtd;
        assert relationalJtd != null;
        this.relationalJtd = relationalJtd;
        assert jdbcType != null;
        this.jdbcType = jdbcType;
        assert valueConverter != null;
        this.valueConverter = valueConverter;
        assert mutabilityPlan != null;
        this.mutabilityPlan = mutabilityPlan;
        this.legacyResolvedType = legacyResolvedType("converted::" + valueConverter.getConverterJavaType().getTypeName(), String.format("BasicType adapter for AttributeConverter<%s,%s>", domainJtd.getTypeName(), relationalJtd.getTypeName()), jdbcType, (BasicValueConverter<J, ?>)valueConverter, primitiveClass, mutabilityPlan);
        this.jdbcMapping = this.legacyResolvedType;
    }
    
    private static <J> BasicType<J> legacyResolvedType(final String name, final String description, final JdbcType jdbcType, final BasicValueConverter<J, ?> converter, final Class<J> primitiveClass, final MutabilityPlan<J> mutabilityPlan) {
        if (primitiveClass == null) {
            return new CustomMutabilityConvertedBasicTypeImpl<J>(name, description, jdbcType, converter, mutabilityPlan);
        }
        assert primitiveClass.isPrimitive();
        return new CustomMutabilityConvertedPrimitiveBasicTypeImpl<J>(name, description, jdbcType, converter, primitiveClass, mutabilityPlan);
    }
    
    @Override
    public BasicType<J> getLegacyResolvedBasicType() {
        return this.legacyResolvedType;
    }
    
    @Override
    public JavaType<J> getDomainJavaType() {
        return this.domainJtd;
    }
    
    @Override
    public JavaType<?> getRelationalJavaType() {
        return this.relationalJtd;
    }
    
    @Override
    public JdbcType getJdbcType() {
        return this.jdbcType;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
    
    @Override
    public JpaAttributeConverter<J, ?> getValueConverter() {
        return this.valueConverter;
    }
    
    @Override
    public MutabilityPlan<J> getMutabilityPlan() {
        return this.mutabilityPlan;
    }
    
    @Override
    public String toString() {
        return "NamedConverterResolution(" + this.valueConverter.getConverterBean().getBeanClass().getName();
    }
}
