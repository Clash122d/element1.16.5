// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.TimeZoneStorageType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.BasicValue;

public class VersionResolution<E> implements BasicValue.Resolution<E>
{
    private final JavaType javaType;
    private final JdbcType jdbcType;
    private final JdbcMapping jdbcMapping;
    private final BasicType legacyType;
    
    public static <E> VersionResolution<E> from(final Function<TypeConfiguration, Type> implicitJavaTypeAccess, final TimeZoneStorageType timeZoneStorageType, final MetadataBuildingContext context) {
        final TypeConfiguration typeConfiguration = context.getBootstrapContext().getTypeConfiguration();
        final Type implicitJavaType = implicitJavaTypeAccess.apply(typeConfiguration);
        final JavaType registered = typeConfiguration.getJavaTypeRegistry().resolveDescriptor(implicitJavaType);
        final BasicJavaType jtd = (BasicJavaType)registered;
        final JdbcType recommendedJdbcType = jtd.getRecommendedJdbcType(new JdbcTypeIndicators() {
            @Override
            public TypeConfiguration getTypeConfiguration() {
                return typeConfiguration;
            }
            
            @Override
            public TemporalType getTemporalPrecision() {
                return TemporalType.TIMESTAMP;
            }
            
            @Override
            public boolean isPreferJavaTimeJdbcTypesEnabled() {
                return context.isPreferJavaTimeJdbcTypesEnabled();
            }
            
            @Override
            public boolean isPreferNativeEnumTypesEnabled() {
                return context.isPreferNativeEnumTypesEnabled();
            }
            
            @Override
            public TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy() {
                return BasicValue.timeZoneStorageStrategy(timeZoneStorageType, context);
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
        final BasicType<?> basicType = typeConfiguration.getBasicTypeRegistry().resolve((JavaType<?>)jtd, recommendedJdbcType);
        final BasicType legacyType = typeConfiguration.getBasicTypeRegistry().getRegisteredType(jtd.getJavaType());
        assert legacyType.getJdbcType().getDefaultSqlTypeCode() == recommendedJdbcType.getDefaultSqlTypeCode();
        return new VersionResolution<E>(jtd, recommendedJdbcType, basicType, legacyType);
    }
    
    public VersionResolution(final JavaType javaType, final JdbcType jdbcType, final JdbcMapping jdbcMapping, final BasicType legacyType) {
        this.javaType = javaType;
        this.jdbcType = jdbcType;
        this.jdbcMapping = jdbcMapping;
        this.legacyType = legacyType;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
    
    @Override
    public BasicType getLegacyResolvedBasicType() {
        return this.legacyType;
    }
    
    @Override
    public JavaType<E> getDomainJavaType() {
        return this.javaType;
    }
    
    @Override
    public JavaType<?> getRelationalJavaType() {
        return this.javaType;
    }
    
    @Override
    public JdbcType getJdbcType() {
        return this.jdbcType;
    }
    
    @Override
    public BasicValueConverter<E, E> getValueConverter() {
        return (BasicValueConverter<E, E>)this.legacyType.getValueConverter();
    }
    
    @Override
    public MutabilityPlan<E> getMutabilityPlan() {
        return (MutabilityPlan<E>)ImmutableMutabilityPlan.instance();
    }
}
