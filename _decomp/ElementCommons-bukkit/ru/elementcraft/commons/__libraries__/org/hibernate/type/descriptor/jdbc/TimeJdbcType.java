// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.util.Calendar;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.lang.reflect.Type;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class TimeJdbcType implements JdbcType
{
    public static final TimeJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 92;
    }
    
    @Override
    public String getFriendlyName() {
        return "TIME";
    }
    
    @Override
    public String toString() {
        return "TimeTypeDescriptor";
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(Time.class);
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return new JdbcLiteralFormatterTemporal<T>(javaType, TemporalType.TIME);
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return Time.class;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                final Time time = javaType.unwrap(value, Time.class, options);
                if (value instanceof Calendar) {
                    st.setTime(index, time, (Calendar)value);
                }
                else if (options.getJdbcTimeZone() != null) {
                    st.setTime(index, time, Calendar.getInstance(options.getJdbcTimeZone()));
                }
                else {
                    st.setTime(index, time);
                }
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final Time time = javaType.unwrap(value, Time.class, options);
                if (value instanceof Calendar) {
                    st.setTime(name, time, (Calendar)value);
                }
                else if (options.getJdbcTimeZone() != null) {
                    st.setTime(name, time, Calendar.getInstance(options.getJdbcTimeZone()));
                }
                else {
                    st.setTime(name, time);
                }
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return (options.getJdbcTimeZone() != null) ? javaType.wrap(rs.getTime(paramIndex, Calendar.getInstance(options.getJdbcTimeZone())), options) : javaType.wrap(rs.getTime(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return (options.getJdbcTimeZone() != null) ? javaType.wrap(statement.getTime(index, Calendar.getInstance(options.getJdbcTimeZone())), options) : javaType.wrap(statement.getTime(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return (options.getJdbcTimeZone() != null) ? javaType.wrap(statement.getTime(name, Calendar.getInstance(options.getJdbcTimeZone())), options) : javaType.wrap(statement.getTime(name), options);
            }
        };
    }
    
    static {
        INSTANCE = new TimeJdbcType();
    }
}
