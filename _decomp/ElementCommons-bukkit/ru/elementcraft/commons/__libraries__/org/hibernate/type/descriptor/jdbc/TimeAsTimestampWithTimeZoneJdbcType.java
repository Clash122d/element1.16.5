// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.lang.reflect.Type;
import java.time.OffsetTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class TimeAsTimestampWithTimeZoneJdbcType extends TimestampWithTimeZoneJdbcType
{
    public static final TimeAsTimestampWithTimeZoneJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 2014;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 2013;
    }
    
    @Override
    public String getFriendlyName() {
        return "TIME_AS_TIMESTAMP_WITH_TIMEZONE";
    }
    
    @Override
    public String toString() {
        return "TimeAsTimestampWithTimeZoneDescriptor";
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(OffsetTime.class);
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return new JdbcLiteralFormatterTemporal<T>(javaType, TemporalType.TIME);
    }
    
    static {
        INSTANCE = new TimeAsTimestampWithTimeZoneJdbcType();
    }
}
