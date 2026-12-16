// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import java.time.LocalTime;
import java.time.OffsetTime;
import java.time.ZonedDateTime;
import java.time.OffsetDateTime;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import java.lang.reflect.Type;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.TemporalJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;

public class BindingTypeHelper
{
    public static final BindingTypeHelper INSTANCE;
    
    private BindingTypeHelper() {
    }
    
    public <T> BindableType<T> resolveTemporalPrecision(final TemporalType precision, final BindableType<T> declaredParameterType, final SessionFactoryImplementor sessionFactory) {
        if (precision != null) {
            TemporalJavaType<T> temporalJtd;
            if (declaredParameterType != null) {
                final SqmExpressible<T> sqmExpressible = declaredParameterType.resolveExpressible(sessionFactory);
                if (!JavaTypeHelper.isTemporal(sqmExpressible.getExpressibleJavaType())) {
                    throw new UnsupportedOperationException("Cannot treat non-temporal parameter type with temporal precision");
                }
                temporalJtd = (TemporalJavaType)sqmExpressible.getExpressibleJavaType();
            }
            else {
                temporalJtd = null;
            }
            if (temporalJtd == null || temporalJtd.getPrecision() != precision) {
                final TypeConfiguration typeConfiguration = sessionFactory.getTypeConfiguration();
                TemporalJavaType<T> temporalTypeForPrecision;
                if (temporalJtd == null || Date.class.isAssignableFrom(temporalJtd.getJavaTypeClass())) {
                    temporalTypeForPrecision = (TemporalJavaType)typeConfiguration.getJavaTypeRegistry().getDescriptor(TemporalJavaType.resolveJavaTypeClass(precision));
                }
                else {
                    temporalTypeForPrecision = temporalJtd.resolveTypeForPrecision(precision, typeConfiguration);
                }
                return typeConfiguration.getBasicTypeRegistry().resolve(temporalTypeForPrecision, TemporalJavaType.resolveJdbcTypeCode(precision));
            }
        }
        return declaredParameterType;
    }
    
    public JdbcMapping resolveBindType(final Object value, final JdbcMapping baseType, final TypeConfiguration typeConfiguration) {
        if (value == null || !JavaTypeHelper.isTemporal(baseType.getJdbcJavaType())) {
            return baseType;
        }
        final Class<?> javaType = value.getClass();
        final TemporalType temporalType = ((TemporalJavaType)baseType.getJdbcJavaType()).getPrecision();
        switch (temporalType) {
            case TIMESTAMP: {
                return (JdbcMapping)this.resolveTimestampTemporalTypeVariant(javaType, (BindableType)baseType, typeConfiguration);
            }
            case DATE: {
                return (JdbcMapping)this.resolveDateTemporalTypeVariant(javaType, (BindableType<?>)baseType, typeConfiguration);
            }
            case TIME: {
                return (JdbcMapping)this.resolveTimeTemporalTypeVariant(javaType, (BindableType)baseType, typeConfiguration);
            }
            default: {
                throw new IllegalArgumentException("Unexpected TemporalType [" + temporalType + "]; expecting TIMESTAMP, DATE or TIME");
            }
        }
    }
    
    public BindableType resolveTimestampTemporalTypeVariant(final Class javaType, final BindableType baseType, final TypeConfiguration typeConfiguration) {
        if (baseType.getBindableJavaType().isAssignableFrom(javaType)) {
            return baseType;
        }
        if (Calendar.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.CALENDAR);
        }
        if (Date.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.TIMESTAMP);
        }
        if (Instant.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.INSTANT);
        }
        if (OffsetDateTime.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.OFFSET_DATE_TIME);
        }
        if (ZonedDateTime.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.ZONED_DATE_TIME);
        }
        if (OffsetTime.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.OFFSET_TIME);
        }
        throw new IllegalArgumentException("Unsure how to handle given Java type [" + javaType.getName() + "] as TemporalType#TIMESTAMP");
    }
    
    public BindableType<?> resolveDateTemporalTypeVariant(final Class<?> javaType, final BindableType<?> baseType, final TypeConfiguration typeConfiguration) {
        if (baseType.getBindableJavaType().isAssignableFrom(javaType)) {
            return baseType;
        }
        if (Calendar.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.CALENDAR_DATE);
        }
        if (Date.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.DATE);
        }
        if (Instant.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.INSTANT);
        }
        if (OffsetDateTime.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.OFFSET_DATE_TIME);
        }
        if (ZonedDateTime.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.ZONED_DATE_TIME);
        }
        throw new IllegalArgumentException("Unsure how to handle given Java type [" + javaType.getName() + "] as TemporalType#DATE");
    }
    
    public BindableType resolveTimeTemporalTypeVariant(final Class javaType, final BindableType baseType, final TypeConfiguration typeConfiguration) {
        if (Calendar.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.CALENDAR_TIME);
        }
        if (Date.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.TIME);
        }
        if (LocalTime.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.LOCAL_TIME);
        }
        if (OffsetTime.class.isAssignableFrom(javaType)) {
            return typeConfiguration.getBasicTypeRegistry().resolve(StandardBasicTypes.OFFSET_TIME);
        }
        throw new IllegalArgumentException("Unsure how to handle given Java type [" + javaType.getName() + "] as TemporalType#TIME");
    }
    
    static {
        INSTANCE = new BindingTypeHelper();
    }
}
