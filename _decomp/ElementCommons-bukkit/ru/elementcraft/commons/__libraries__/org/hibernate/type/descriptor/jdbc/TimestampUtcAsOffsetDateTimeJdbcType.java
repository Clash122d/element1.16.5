// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.time.ZoneOffset;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal.JdbcLiteralFormatterTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.OffsetDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.lang.reflect.Type;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;

public class TimestampUtcAsOffsetDateTimeJdbcType implements JdbcType
{
    public static final TimestampUtcAsOffsetDateTimeJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 2014;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 3003;
    }
    
    @Override
    public String getFriendlyName() {
        return "TIMESTAMP_UTC";
    }
    
    @Override
    public String toString() {
        return "TimestampUtcDescriptor";
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer length, final Integer scale, final TypeConfiguration typeConfiguration) {
        return typeConfiguration.getJavaTypeRegistry().getDescriptor(Instant.class);
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return OffsetDateTime.class;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return new JdbcLiteralFormatterTemporal<T>(javaType, TemporalType.TIMESTAMP);
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions wrapperOptions) throws SQLException {
                final OffsetDateTime dateTime = javaType.unwrap(value, OffsetDateTime.class, wrapperOptions);
                st.setObject(index, dateTime.withOffsetSameInstant(ZoneOffset.UTC), 2014);
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions wrapperOptions) throws SQLException {
                final OffsetDateTime dateTime = javaType.unwrap(value, OffsetDateTime.class, wrapperOptions);
                st.setObject(name, dateTime.withOffsetSameInstant(ZoneOffset.UTC), 2014);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int position, final WrapperOptions wrapperOptions) throws SQLException {
                return javaType.wrap(rs.getObject(position, OffsetDateTime.class), wrapperOptions);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int position, final WrapperOptions wrapperOptions) throws SQLException {
                return javaType.wrap(statement.getObject(position, OffsetDateTime.class), wrapperOptions);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions wrapperOptions) throws SQLException {
                return javaType.wrap(statement.getObject(name, OffsetDateTime.class), wrapperOptions);
            }
        };
    }
    
    static {
        INSTANCE = new TimestampUtcAsOffsetDateTimeJdbcType();
    }
}
