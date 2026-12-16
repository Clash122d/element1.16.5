// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.util.Calendar;
import java.sql.Timestamp;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.lang.reflect.Type;
import java.time.OffsetDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class TimestampWithTimeZoneJdbcType implements JdbcType
{
    public static final TimestampWithTimeZoneJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 2014;
    }
    
    @Override
    public String getFriendlyName() {
        return "TIMESTAMP_WITH_TIMEZONE";
    }
    
    @Override
    public String toString() {
        return "TimestampWithTimeZoneDescriptor";
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(OffsetDateTime.class);
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return new JdbcLiteralFormatterTemporal<T>(javaType, TemporalType.TIMESTAMP);
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return OffsetDateTime.class;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                try {
                    final OffsetDateTime dateTime = javaType.unwrap(value, OffsetDateTime.class, options);
                    st.setObject(index, dateTime, 2014);
                }
                catch (final SQLException | AbstractMethodError e) {
                    final Timestamp timestamp = javaType.unwrap(value, Timestamp.class, options);
                    if (value instanceof Calendar) {
                        st.setTimestamp(index, timestamp, (Calendar)value);
                    }
                    else if (options.getJdbcTimeZone() != null) {
                        st.setTimestamp(index, timestamp, Calendar.getInstance(options.getJdbcTimeZone()));
                    }
                    else {
                        st.setTimestamp(index, timestamp);
                    }
                }
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                try {
                    final OffsetDateTime dateTime = javaType.unwrap(value, OffsetDateTime.class, options);
                    st.setObject(name, dateTime, 2014);
                }
                catch (final SQLException | AbstractMethodError e) {
                    final Timestamp timestamp = javaType.unwrap(value, Timestamp.class, options);
                    if (value instanceof Calendar) {
                        st.setTimestamp(name, timestamp, (Calendar)value);
                    }
                    else if (options.getJdbcTimeZone() != null) {
                        st.setTimestamp(name, timestamp, Calendar.getInstance(options.getJdbcTimeZone()));
                    }
                    else {
                        st.setTimestamp(name, timestamp);
                    }
                }
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int position, final WrapperOptions options) throws SQLException {
                try {
                    return javaType.wrap(rs.getObject(position, OffsetDateTime.class), options);
                }
                catch (final SQLException | AbstractMethodError e) {
                    return (options.getJdbcTimeZone() != null) ? javaType.wrap(rs.getTimestamp(position, Calendar.getInstance(options.getJdbcTimeZone())), options) : javaType.wrap(rs.getTimestamp(position), options);
                }
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int position, final WrapperOptions options) throws SQLException {
                try {
                    return javaType.wrap(statement.getObject(position, OffsetDateTime.class), options);
                }
                catch (final SQLException | AbstractMethodError e) {
                    return (options.getJdbcTimeZone() != null) ? javaType.wrap(statement.getTimestamp(position, Calendar.getInstance(options.getJdbcTimeZone())), options) : javaType.wrap(statement.getTimestamp(position), options);
                }
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                try {
                    return javaType.wrap(statement.getObject(name, OffsetDateTime.class), options);
                }
                catch (final SQLException | AbstractMethodError e) {
                    return (options.getJdbcTimeZone() != null) ? javaType.wrap(statement.getTimestamp(name, Calendar.getInstance(options.getJdbcTimeZone())), options) : javaType.wrap(statement.getTimestamp(name), options);
                }
            }
        };
    }
    
    static {
        INSTANCE = new TimestampWithTimeZoneJdbcType();
    }
}
