// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.JdbcTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;

public class EnumJavaType<T extends Enum<T>> extends AbstractClassJavaType<T>
{
    public EnumJavaType(final Class<T> type) {
        super(type, ImmutableMutabilityPlan.instance());
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        final JdbcTypeRegistry jdbcTypeRegistry = context.getTypeConfiguration().getJdbcTypeRegistry();
        final EnumType type = context.getEnumeratedType();
        final boolean preferNativeEnumTypesEnabled = context.isPreferNativeEnumTypesEnabled();
        int sqlType = 0;
        switch ((type == null) ? EnumType.ORDINAL : type) {
            case ORDINAL: {
                if (preferNativeEnumTypesEnabled && jdbcTypeRegistry.hasRegisteredDescriptor(6002)) {
                    sqlType = 6002;
                    break;
                }
                if (preferNativeEnumTypesEnabled && jdbcTypeRegistry.hasRegisteredDescriptor(6003)) {
                    sqlType = 6003;
                    break;
                }
                sqlType = (this.hasManyValues() ? 5 : -6);
                break;
            }
            case STRING: {
                if (jdbcTypeRegistry.hasRegisteredDescriptor(6000)) {
                    sqlType = 6000;
                    break;
                }
                if (preferNativeEnumTypesEnabled && jdbcTypeRegistry.hasRegisteredDescriptor(6001)) {
                    sqlType = 6001;
                    break;
                }
                if (context.getColumnLength() == 1L) {
                    sqlType = (context.isNationalized() ? -15 : 1);
                    break;
                }
                sqlType = (context.isNationalized() ? -9 : 12);
                break;
            }
            default: {
                throw new AssertionFailure("unknown EnumType");
            }
        }
        return jdbcTypeRegistry.getDescriptor(sqlType);
    }
    
    public boolean hasManyValues() {
        return this.getJavaTypeClass().getEnumConstants().length > 128;
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final T value) {
        return (value == null) ? "<null>" : value.name();
    }
    
    @Override
    public T fromString(final CharSequence string) {
        return (T)((string == null) ? null : Enum.valueOf(this.getJavaTypeClass(), string.toString()));
    }
    
    @Override
    public <X> X unwrap(final T value, final Class<X> type, final WrapperOptions options) {
        if (String.class.equals(type)) {
            return (X)this.toName(value);
        }
        if (Long.class.equals(type)) {
            return (X)this.toLong(value);
        }
        if (Integer.class.equals(type)) {
            return (X)this.toInteger(value);
        }
        if (Short.class.equals(type)) {
            return (X)this.toShort(value);
        }
        if (Byte.class.equals(type)) {
            return (X)this.toByte(value);
        }
        return (X)value;
    }
    
    @Override
    public <X> T wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof String) {
            return this.fromName((String)value);
        }
        if (value instanceof Long) {
            return this.fromLong((Long)value);
        }
        if (value instanceof Integer) {
            return this.fromInteger((Integer)value);
        }
        if (value instanceof Short) {
            return this.fromShort((Short)value);
        }
        if (value instanceof Byte) {
            return this.fromByte((Byte)value);
        }
        if (value instanceof Number) {
            return this.fromLong(((Number)value).longValue());
        }
        return (T)value;
    }
    
    public Byte toByte(final T domainForm) {
        if (domainForm == null) {
            return null;
        }
        return (byte)domainForm.ordinal();
    }
    
    public Short toShort(final T domainForm) {
        if (domainForm == null) {
            return null;
        }
        return (short)domainForm.ordinal();
    }
    
    public Integer toInteger(final T domainForm) {
        if (domainForm == null) {
            return null;
        }
        return domainForm.ordinal();
    }
    
    public Long toLong(final T domainForm) {
        if (domainForm == null) {
            return null;
        }
        return (long)domainForm.ordinal();
    }
    
    public Integer toOrdinal(final T domainForm) {
        return this.toInteger(domainForm);
    }
    
    public T fromByte(final Byte relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        return this.getJavaTypeClass().getEnumConstants()[relationalForm];
    }
    
    public T fromShort(final Short relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        return this.getJavaTypeClass().getEnumConstants()[relationalForm];
    }
    
    public T fromInteger(final Integer relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        return this.getJavaTypeClass().getEnumConstants()[relationalForm];
    }
    
    public T fromLong(final Long relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        return this.getJavaTypeClass().getEnumConstants()[relationalForm.intValue()];
    }
    
    public T fromOrdinal(final Integer relationalForm) {
        return this.fromInteger(relationalForm);
    }
    
    public String toName(final T domainForm) {
        if (domainForm == null) {
            return null;
        }
        return domainForm.name();
    }
    
    public T fromName(final String relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        return Enum.valueOf(this.getJavaTypeClass(), relationalForm.trim());
    }
    
    @Override
    public String getCheckCondition(final String columnName, final JdbcType jdbcType, final BasicValueConverter<?, ?> converter, final Dialect dialect) {
        if (converter != null) {
            return null;
        }
        if (jdbcType.isInteger()) {
            final int max = this.getJavaTypeClass().getEnumConstants().length - 1;
            return dialect.getCheckCondition(columnName, 0L, max);
        }
        if (jdbcType.isString()) {
            return dialect.getCheckCondition(columnName, this.getJavaTypeClass());
        }
        return null;
    }
}
