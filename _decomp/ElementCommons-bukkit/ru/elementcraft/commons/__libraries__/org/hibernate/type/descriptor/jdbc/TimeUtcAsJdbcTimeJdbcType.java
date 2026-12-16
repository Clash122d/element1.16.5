// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.util.TimeZone;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Time;
import java.time.ZoneOffset;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.lang.reflect.Type;
import java.time.OffsetTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.Calendar;

public class TimeUtcAsJdbcTimeJdbcType implements JdbcType
{
    public static final TimeUtcAsJdbcTimeJdbcType INSTANCE;
    private static final Calendar UTC_CALENDAR;
    
    @Override
    public int getJdbcTypeCode() {
        return 92;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 3007;
    }
    
    @Override
    public String getFriendlyName() {
        return "TIME_UTC";
    }
    
    @Override
    public String toString() {
        return "TimeUtcDescriptor";
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(OffsetTime.class);
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return OffsetTime.class;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return new JdbcLiteralFormatterTemporal<T>(javaType, TemporalType.TIME);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                final OffsetTime offsetTime = javaType.unwrap(value, OffsetTime.class, options);
                st.setTime(index, Time.valueOf(offsetTime.withOffsetSameInstant(ZoneOffset.UTC).toLocalTime()), TimeUtcAsJdbcTimeJdbcType.UTC_CALENDAR);
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final OffsetTime offsetTime = javaType.unwrap(value, OffsetTime.class, options);
                st.setTime(name, Time.valueOf(offsetTime.withOffsetSameInstant(ZoneOffset.UTC).toLocalTime()), TimeUtcAsJdbcTimeJdbcType.UTC_CALENDAR);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                final Time time = rs.getTime(paramIndex, TimeUtcAsJdbcTimeJdbcType.UTC_CALENDAR);
                return javaType.wrap((time == null) ? null : time.toLocalTime().atOffset(ZoneOffset.UTC), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                final Time time = statement.getTime(index, TimeUtcAsJdbcTimeJdbcType.UTC_CALENDAR);
                return javaType.wrap((time == null) ? null : time.toLocalTime().atOffset(ZoneOffset.UTC), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                final Time time = statement.getTime(name, TimeUtcAsJdbcTimeJdbcType.UTC_CALENDAR);
                return javaType.wrap((time == null) ? null : time.toLocalTime().atOffset(ZoneOffset.UTC), options);
            }
        };
    }
    
    static {
        INSTANCE = new TimeUtcAsJdbcTimeJdbcType();
        UTC_CALENDAR = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
    }
}
