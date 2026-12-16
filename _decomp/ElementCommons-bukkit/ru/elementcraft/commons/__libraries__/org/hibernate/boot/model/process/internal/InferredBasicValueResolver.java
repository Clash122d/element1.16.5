// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AdjustableBasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SerializableType;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.SerializableJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.ObjectJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.TemporalJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.function.Supplier;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;

public class InferredBasicValueResolver
{
    public static <T> BasicValue.Resolution<T> from(final BasicJavaType<T> explicitJavaType, final JdbcType explicitJdbcType, final Type resolvedJavaType, final Supplier<JavaType<T>> reflectedJtdResolver, final Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess, final JdbcTypeIndicators stdIndicators, final Table table, final Selectable selectable, final String ownerName, final String propertyName, final MetadataBuildingContext buildingContext) {
        final Dialect dialect = buildingContext.getMetadataCollector().getDatabase().getDialect();
        final BootstrapContext bootstrapContext = buildingContext.getBootstrapContext();
        final TypeConfiguration typeConfiguration = bootstrapContext.getTypeConfiguration();
        final JavaType<T> reflectedJtd = reflectedJtdResolver.get();
        BasicType<T> jdbcMapping;
        if (explicitJavaType != null) {
            if (JavaTypeHelper.isTemporal(explicitJavaType)) {
                return fromTemporal((TemporalJavaType<T>)(TemporalJavaType)explicitJavaType, null, explicitJdbcType, explicitMutabilityPlanAccess, stdIndicators);
            }
            if (explicitJdbcType != null) {
                jdbcMapping = typeConfiguration.getBasicTypeRegistry().resolve(explicitJavaType, explicitJdbcType);
            }
            else {
                final JdbcType inferredJdbcType = explicitJavaType.getRecommendedJdbcType(stdIndicators);
                if (inferredJdbcType instanceof ObjectJdbcType && (explicitJavaType instanceof SerializableJavaType || explicitJavaType.getJavaType() instanceof Serializable)) {
                    jdbcMapping = new SerializableType<T>(explicitJavaType);
                }
                else {
                    jdbcMapping = resolveSqlTypeIndicators(stdIndicators, (BasicType<T>)typeConfiguration.getBasicTypeRegistry().resolve((JavaType<T>)explicitJavaType, inferredJdbcType), explicitJavaType);
                }
            }
        }
        else if (reflectedJtd != null) {
            if (reflectedJtd instanceof EnumJavaType) {
                return fromEnum((EnumJavaType<T>)(EnumJavaType)reflectedJtd, explicitJdbcType, stdIndicators, bootstrapContext);
            }
            if (JavaTypeHelper.isTemporal(reflectedJtd)) {
                return fromTemporal((TemporalJavaType<T>)(TemporalJavaType)reflectedJtd, null, explicitJdbcType, explicitMutabilityPlanAccess, stdIndicators);
            }
            if (explicitJdbcType != null) {
                jdbcMapping = typeConfiguration.getBasicTypeRegistry().resolve(reflectedJtd, explicitJdbcType);
            }
            else {
                BasicType registeredType;
                if (reflectedJtd instanceof BasicPluralJavaType) {
                    final BasicPluralJavaType<?> containerJtd = (BasicPluralJavaType)reflectedJtd;
                    final JavaType<?> elementJtd = containerJtd.getElementJavaType();
                    BasicType registeredElementType;
                    if (elementJtd instanceof EnumJavaType) {
                        final BasicValue.Resolution<?> resolution = fromEnum((EnumJavaType<?>)(EnumJavaType)elementJtd, explicitJdbcType, stdIndicators, bootstrapContext);
                        registeredElementType = (BasicType)resolution.getJdbcMapping();
                    }
                    else if (JavaTypeHelper.isTemporal(elementJtd)) {
                        final BasicValue.Resolution<?> resolution = fromTemporal((TemporalJavaType<?>)(TemporalJavaType)elementJtd, null, null, explicitMutabilityPlanAccess, stdIndicators);
                        registeredElementType = resolution.getLegacyResolvedBasicType();
                    }
                    else {
                        registeredElementType = typeConfiguration.getBasicTypeRegistry().getRegisteredType(elementJtd.getJavaType());
                    }
                    if (selectable instanceof ColumnTypeInformation) {
                        final ColumnTypeInformation columnTypeInformation = (ColumnTypeInformation)selectable;
                    }
                    else {
                        final ColumnTypeInformation columnTypeInformation = null;
                    }
                    ColumnTypeInformation columnTypeInformation;
                    registeredType = ((registeredElementType == null) ? null : containerJtd.resolveType(typeConfiguration, dialect, resolveSqlTypeIndicators(stdIndicators, registeredElementType, elementJtd), columnTypeInformation, stdIndicators));
                    if (registeredType instanceof BasicPluralType) {
                        typeConfiguration.getBasicTypeRegistry().register(registeredType);
                    }
                }
                else {
                    registeredType = typeConfiguration.getBasicTypeRegistry().getRegisteredType(reflectedJtd.getJavaType());
                }
                if (registeredType != null) {
                    jdbcMapping = resolveSqlTypeIndicators(stdIndicators, registeredType, reflectedJtd);
                }
                else {
                    final JdbcType recommendedJdbcType = reflectedJtd.getRecommendedJdbcType(stdIndicators);
                    if (recommendedJdbcType != null) {
                        jdbcMapping = resolveSqlTypeIndicators(stdIndicators, (BasicType<T>)typeConfiguration.getBasicTypeRegistry().resolve((JavaType<T>)reflectedJtd, recommendedJdbcType), reflectedJtd);
                    }
                    else if (reflectedJtd instanceof SerializableJavaType || Serializable.class.isAssignableFrom(reflectedJtd.getJavaTypeClass())) {
                        jdbcMapping = new SerializableType<T>(reflectedJtd);
                    }
                    else {
                        jdbcMapping = null;
                    }
                }
            }
        }
        else {
            if (explicitJdbcType == null) {
                throw new MappingException("Could not determine JavaType nor JdbcType to use for BasicValue: owner = " + ownerName + "; property = " + propertyName + "; table = " + table.getName() + "; column = " + selectable.getText());
            }
            Integer length = null;
            Integer scale = null;
            if (selectable instanceof Column) {
                final Column column = (Column)selectable;
                if (column.getPrecision() != null && column.getPrecision() > 0) {
                    length = column.getPrecision();
                    scale = column.getScale();
                }
                else if (column.getLength() != null) {
                    if (column.getLength() > 2147483647L) {
                        length = Integer.MAX_VALUE;
                    }
                    else {
                        length = column.getLength().intValue();
                    }
                }
            }
            final JavaType<T> recommendedJtd = explicitJdbcType.getJdbcRecommendedJavaTypeMapping(length, scale, typeConfiguration);
            jdbcMapping = resolveSqlTypeIndicators(stdIndicators, (BasicType<T>)typeConfiguration.getBasicTypeRegistry().resolve((JavaType<T>)recommendedJtd, explicitJdbcType), recommendedJtd);
        }
        if (jdbcMapping == null) {
            throw new MappingException("Could not determine JavaType nor JdbcType to use for " + ((BasicValue)stdIndicators).getResolvedJavaType() + "; table = " + table.getName() + "; column = " + selectable.getText());
        }
        return new InferredBasicValueResolution<T, Object>(jdbcMapping, jdbcMapping.getJavaTypeDescriptor(), jdbcMapping.getJavaTypeDescriptor(), jdbcMapping.getJdbcType(), jdbcMapping, determineMutabilityPlan(explicitMutabilityPlanAccess, jdbcMapping.getJavaTypeDescriptor(), typeConfiguration));
    }
    
    public static <T> BasicType<T> resolveSqlTypeIndicators(final JdbcTypeIndicators stdIndicators, final BasicType<T> resolved, final JavaType<T> domainJtd) {
        if (resolved instanceof AdjustableBasicType) {
            final AdjustableBasicType<T> indicatorCapable = (AdjustableBasicType)resolved;
            final BasicType<T> indicatedType = indicatorCapable.resolveIndicatedType(stdIndicators, domainJtd);
            return (indicatedType != null) ? indicatedType : resolved;
        }
        return resolved;
    }
    
    public static <E extends Enum<E>> BasicValue.Resolution<E> fromEnum(final EnumJavaType<E> enumJavaType, final JdbcType explicitJdbcType, final JdbcTypeIndicators stdIndicators, final BootstrapContext bootstrapContext) {
        final JdbcType jdbcType = (explicitJdbcType == null) ? enumJavaType.getRecommendedJdbcType(stdIndicators) : explicitJdbcType;
        final BasicType<E> basicType = bootstrapContext.getTypeConfiguration().getBasicTypeRegistry().resolve(enumJavaType, jdbcType);
        bootstrapContext.registerAdHocBasicType(basicType);
        return new InferredBasicValueResolution<E, Object>(basicType, enumJavaType, enumJavaType, jdbcType, basicType, (MutabilityPlan<E>)ImmutableMutabilityPlan.instance());
    }
    
    public static <T> BasicValue.Resolution<T> fromTemporal(final TemporalJavaType<T> reflectedJtd, final BasicJavaType<?> explicitJavaType, final JdbcType explicitJdbcType, final Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess, final JdbcTypeIndicators stdIndicators) {
        final TypeConfiguration typeConfiguration = stdIndicators.getTypeConfiguration();
        final TemporalType requestedTemporalPrecision = stdIndicators.getTemporalPrecision();
        if (explicitJavaType != null) {
            if (!JavaTypeHelper.isTemporal(explicitJavaType)) {
                throw new MappingException("Explicit JavaType [" + explicitJavaType + "] defined for temporal value must implement TemporalJavaType");
            }
            final TemporalJavaType<T> explicitTemporalJtd = (TemporalJavaType)explicitJavaType;
            if (requestedTemporalPrecision != null && explicitTemporalJtd.getPrecision() != requestedTemporalPrecision) {
                throw new MappingException("Temporal precision (`jakarta.persistence.TemporalType`) mismatch... requested precision = " + requestedTemporalPrecision + "; explicit JavaType (`" + explicitTemporalJtd + "`) precision = " + explicitTemporalJtd.getPrecision());
            }
            final JdbcType jdbcType = (explicitJdbcType != null) ? explicitJdbcType : explicitTemporalJtd.getRecommendedJdbcType(stdIndicators);
            final BasicType<T> jdbcMapping = typeConfiguration.getBasicTypeRegistry().resolve(explicitTemporalJtd, jdbcType);
            final MutabilityPlan<T> mutabilityPlan = determineMutabilityPlan(explicitMutabilityPlanAccess, explicitTemporalJtd, typeConfiguration);
            return new InferredBasicValueResolution<T, Object>(jdbcMapping, explicitTemporalJtd, explicitTemporalJtd, jdbcType, jdbcMapping, mutabilityPlan);
        }
        else {
            if (explicitJdbcType != null) {
                TemporalJavaType<T> jtd;
                if (requestedTemporalPrecision != null) {
                    jtd = reflectedJtd.resolveTypeForPrecision(requestedTemporalPrecision, typeConfiguration);
                }
                else {
                    jtd = reflectedJtd.resolveTypeForPrecision(reflectedJtd.getPrecision(), typeConfiguration);
                }
                final BasicType<T> jdbcMapping2 = typeConfiguration.getBasicTypeRegistry().resolve(jtd, explicitJdbcType);
                return new InferredBasicValueResolution<T, Object>(jdbcMapping2, jtd, jtd, explicitJdbcType, jdbcMapping2, jtd.getMutabilityPlan());
            }
            BasicType<T> basicType;
            if (requestedTemporalPrecision != null && requestedTemporalPrecision != reflectedJtd.getPrecision()) {
                basicType = typeConfiguration.getBasicTypeRegistry().resolve((JavaType<T>)reflectedJtd.resolveTypeForPrecision(requestedTemporalPrecision, typeConfiguration), TemporalJavaType.resolveJdbcTypeCode(requestedTemporalPrecision));
            }
            else {
                basicType = typeConfiguration.getBasicTypeRegistry().resolve((JavaType<T>)reflectedJtd.resolveTypeForPrecision(reflectedJtd.getPrecision(), typeConfiguration), reflectedJtd.getRecommendedJdbcType(stdIndicators));
            }
            return new InferredBasicValueResolution<T, Object>(basicType, basicType.getJavaTypeDescriptor(), basicType.getJavaTypeDescriptor(), basicType.getJdbcType(), basicType, determineMutabilityPlan(explicitMutabilityPlanAccess, reflectedJtd, typeConfiguration));
        }
    }
    
    private static <T> MutabilityPlan<T> determineMutabilityPlan(final Function<TypeConfiguration, MutabilityPlan> explicitMutabilityPlanAccess, final JavaType<T> jtd, final TypeConfiguration typeConfiguration) {
        if (explicitMutabilityPlanAccess != null) {
            final MutabilityPlan<T> mutabilityPlan = explicitMutabilityPlanAccess.apply(typeConfiguration);
            if (mutabilityPlan != null) {
                return mutabilityPlan;
            }
        }
        return jtd.getMutabilityPlan();
    }
}
