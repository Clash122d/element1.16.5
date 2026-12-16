// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.lang.invoke.SerializedLambda;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;

public class H2DurationIntervalSecondJdbcType implements JdbcType
{
    public static final H2DurationIntervalSecondJdbcType INSTANCE;
    
    @Override
    public int getJdbcTypeCode() {
        return 1111;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 3100;
    }
    
    @Override
    public Class<?> getPreferredJavaTypeClass(final WrapperOptions options) {
        return Duration.class;
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return (appender, value, dialect, wrapperOptions) -> dialect.appendIntervalLiteral(appender, javaType.unwrap(value, Duration.class, wrapperOptions));
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setObject(index, javaType.unwrap(value, Duration.class, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setObject(name, javaType.unwrap(value, Duration.class, options));
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                final Object nativeValue = rs.getObject(paramIndex);
                if (nativeValue instanceof Number) {
                    return javaType.wrap(nativeValue, options);
                }
                return javaType.wrap(rs.getObject(paramIndex, Duration.class), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                final Object nativeValue = statement.getObject(index);
                if (nativeValue instanceof Number) {
                    return javaType.wrap(nativeValue, options);
                }
                return javaType.wrap(statement.getObject(index, Duration.class), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                final Object nativeValue = statement.getObject(name);
                if (nativeValue instanceof Number) {
                    return javaType.wrap(nativeValue, options);
                }
                return javaType.wrap(statement.getObject(name, Duration.class), options);
            }
        };
    }
    
    static {
        INSTANCE = new H2DurationIntervalSecondJdbcType();
    }
}
