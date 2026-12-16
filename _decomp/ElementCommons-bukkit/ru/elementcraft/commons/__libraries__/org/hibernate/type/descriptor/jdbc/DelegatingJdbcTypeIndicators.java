// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.TimeZoneStorageStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;

public class DelegatingJdbcTypeIndicators implements JdbcTypeIndicators
{
    private final JdbcTypeIndicators delegate;
    
    public DelegatingJdbcTypeIndicators(final JdbcTypeIndicators delegate) {
        this.delegate = delegate;
    }
    
    @Override
    public boolean isNationalized() {
        return this.delegate.isNationalized();
    }
    
    @Override
    public boolean isLob() {
        return this.delegate.isLob();
    }
    
    @Override
    public EnumType getEnumeratedType() {
        return this.delegate.getEnumeratedType();
    }
    
    @Override
    public TemporalType getTemporalPrecision() {
        return this.delegate.getTemporalPrecision();
    }
    
    @Override
    public boolean isPreferJavaTimeJdbcTypesEnabled() {
        return this.delegate.isPreferJavaTimeJdbcTypesEnabled();
    }
    
    @Override
    public boolean isPreferNativeEnumTypesEnabled() {
        return this.delegate.isPreferNativeEnumTypesEnabled();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForBoolean() {
        return this.delegate.getPreferredSqlTypeCodeForBoolean();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForDuration() {
        return this.delegate.getPreferredSqlTypeCodeForDuration();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForUuid() {
        return this.delegate.getPreferredSqlTypeCodeForUuid();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForInstant() {
        return this.delegate.getPreferredSqlTypeCodeForInstant();
    }
    
    @Override
    public int getPreferredSqlTypeCodeForArray() {
        return this.delegate.getPreferredSqlTypeCodeForArray();
    }
    
    @Override
    public long getColumnLength() {
        return this.delegate.getColumnLength();
    }
    
    @Override
    public int getColumnPrecision() {
        return this.delegate.getColumnPrecision();
    }
    
    @Override
    public int getColumnScale() {
        return this.delegate.getColumnScale();
    }
    
    @Incubating
    @Override
    public Integer getExplicitJdbcTypeCode() {
        return this.delegate.getExplicitJdbcTypeCode();
    }
    
    @Override
    public TimeZoneStorageStrategy getDefaultTimeZoneStorageStrategy() {
        return this.delegate.getDefaultTimeZoneStorageStrategy();
    }
    
    @Override
    public JdbcType getJdbcType(final int jdbcTypeCode) {
        return this.delegate.getJdbcType(jdbcTypeCode);
    }
    
    @Override
    public int resolveJdbcTypeCode(final int jdbcTypeCode) {
        return this.delegate.resolveJdbcTypeCode(jdbcTypeCode);
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.delegate.getTypeConfiguration();
    }
    
    public static int getZonedTimeSqlType(final TimeZoneStorageStrategy storageStrategy) {
        return JdbcTypeIndicators.getZonedTimeSqlType(storageStrategy);
    }
    
    public static int getZonedTimestampSqlType(final TimeZoneStorageStrategy storageStrategy) {
        return JdbcTypeIndicators.getZonedTimestampSqlType(storageStrategy);
    }
    
    @Override
    public int getDefaultZonedTimeSqlType() {
        return this.delegate.getDefaultZonedTimeSqlType();
    }
    
    @Override
    public int getDefaultZonedTimestampSqlType() {
        return this.delegate.getDefaultZonedTimestampSqlType();
    }
    
    @Override
    public Dialect getDialect() {
        return this.delegate.getDialect();
    }
}
