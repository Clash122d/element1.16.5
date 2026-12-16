// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;

public interface JdbcTypeIndicators
{
    public static final int NO_COLUMN_LENGTH = -1;
    public static final int NO_COLUMN_PRECISION = -1;
    public static final int NO_COLUMN_SCALE = -1;
    
    default boolean isNationalized() {
        return false;
    }
    
    default boolean isLob() {
        return false;
    }
    
    default EnumType getEnumeratedType() {
        return EnumType.ORDINAL;
    }
    
    default TemporalType getTemporalPrecision() {
        return null;
    }
    
    default boolean isPreferJavaTimeJdbcTypesEnabled() {
        return this.getCurrentBaseSqlTypeIndicators().isPreferJavaTimeJdbcTypesEnabled();
    }
    
    default boolean isPreferNativeEnumTypesEnabled() {
        return this.getCurrentBaseSqlTypeIndicators().isPreferNativeEnumTypesEnabled();
    }
    
    default int getPreferredSqlTypeCodeForBoolean() {
        return this.resolveJdbcTypeCode(this.getCurrentBaseSqlTypeIndicators().getPreferredSqlTypeCodeForBoolean());
    }
    
    default int getPreferredSqlTypeCodeForDuration() {
        return this.resolveJdbcTypeCode(this.getCurrentBaseSqlTypeIndicators().getPreferredSqlTypeCodeForDuration());
    }
    
    default int getPreferredSqlTypeCodeForUuid() {
        return this.resolveJdbcTypeCode(this.getCurrentBaseSqlTypeIndicators().getPreferredSqlTypeCodeForUuid());
    }
    
    default int getPreferredSqlTypeCodeForInstant() {
        return this.resolveJdbcTypeCode(this.getCurrentBaseSqlTypeIndicators().getPreferredSqlTypeCodeForInstant());
    }
    
    default int getPreferredSqlTypeCodeForArray() {
        return this.resolveJdbcTypeCode(this.getCurrentBaseSqlTypeIndicators().getPreferredSqlTypeCodeForArray());
    }
    
    default long getColumnLength() {
        return -1L;
    }
    
    default int getColumnPrecision() {
        return -1;
    }
    
    default int getColumnScale() {
        return -1;
    }
    
    @Incubating
    default Integer getExplicitJdbcTypeCode() {
        return this.getPreferredSqlTypeCodeForArray();
    }
    
    default TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy() {
        return this.getCurrentBaseSqlTypeIndicators().getDefaultTimeZoneStorageStrategy();
    }
    
    default JdbcType getJdbcType(final int jdbcTypeCode) {
        return this.getTypeConfiguration().getJdbcTypeRegistry().getDescriptor(jdbcTypeCode);
    }
    
    default int resolveJdbcTypeCode(final int jdbcTypeCode) {
        return jdbcTypeCode;
    }
    
    TypeConfiguration getTypeConfiguration();
    
    default JdbcTypeIndicators getCurrentBaseSqlTypeIndicators() {
        return this.getTypeConfiguration().getCurrentBaseSqlTypeIndicators();
    }
    
    default int getZonedTimeSqlType(final TimeZoneStorageStrategy storageStrategy) {
        switch (storageStrategy) {
            case NATIVE: {
                return 2013;
            }
            case COLUMN:
            case NORMALIZE: {
                return 92;
            }
            case NORMALIZE_UTC: {
                return 3007;
            }
            default: {
                throw new AssertionFailure("unknown time zone storage strategy");
            }
        }
    }
    
    default int getZonedTimestampSqlType(final TimeZoneStorageStrategy storageStrategy) {
        switch (storageStrategy) {
            case NATIVE: {
                return 2014;
            }
            case COLUMN:
            case NORMALIZE: {
                return 93;
            }
            case NORMALIZE_UTC: {
                return 3003;
            }
            default: {
                throw new AssertionFailure("unknown time zone storage strategy");
            }
        }
    }
    
    default int getDefaultZonedTimeSqlType() {
        return getZonedTimeSqlType(this.getDefaultTimeZoneStorageStrategy());
    }
    
    default int getDefaultZonedTimestampSqlType() {
        final TemporalType temporalPrecision = this.getTemporalPrecision();
        switch ((temporalPrecision == null) ? TemporalType.TIMESTAMP : temporalPrecision) {
            case TIME: {
                return getZonedTimeSqlType(this.getDefaultTimeZoneStorageStrategy());
            }
            case DATE: {
                return 91;
            }
            case TIMESTAMP: {
                return getZonedTimestampSqlType(this.getDefaultTimeZoneStorageStrategy());
            }
            default: {
                throw new IllegalArgumentException("Unexpected jakarta.persistence.TemporalType : " + temporalPrecision);
            }
        }
    }
    
    Dialect getDialect();
}
