// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.lang.invoke.SerializedLambda;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import org.postgresql.util.PGInterval;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AdjustableJdbcType;

public class PostgreSQLIntervalSecondJdbcType implements AdjustableJdbcType
{
    private static final long SECONDS_PER_DAY = 86400L;
    private static final long SECONDS_PER_HOUR = 3600L;
    private static final long SECONDS_PER_MINUTE = 60L;
    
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
    public JdbcType resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<?> domainJtd) {
        int scale;
        if (indicators.getColumnScale() == -1) {
            scale = domainJtd.getDefaultSqlScale(indicators.getDialect(), this);
        }
        else {
            scale = indicators.getColumnScale();
        }
        if (scale > 6) {
            return indicators.getJdbcType(indicators.resolveJdbcTypeCode(2));
        }
        return this;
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
                final Duration duration = this.getJavaType().unwrap(value, Duration.class, options);
                st.setObject(index, this.constructInterval(duration));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                final Duration duration = this.getJavaType().unwrap(value, Duration.class, options);
                st.setObject(name, this.constructInterval(duration));
            }
            
            private Object constructInterval(final Duration d) {
                final long secondsLong = d.getSeconds();
                final long minutesLong = secondsLong / 60L;
                final long hoursLong = minutesLong / 60L;
                final long daysLong = hoursLong / 24L;
                final int days = Math.toIntExact(daysLong);
                final int hours = (int)(hoursLong - daysLong * 24L);
                final int minutes = (int)(minutesLong - hoursLong * 60L);
                final double seconds = secondsLong - minutesLong * 60L + d.getNano() / 1.0E9;
                return new PGInterval(0, 0, days, hours, minutes, seconds);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap(this.getValue(rs.getObject(paramIndex)), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap(this.getValue(statement.getObject(index)), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getJavaType().wrap(this.getValue(statement.getObject(name)), options);
            }
            
            private Object getValue(final Object value) {
                if (value instanceof PGInterval) {
                    final PGInterval interval = (PGInterval)value;
                    final long seconds = (long)interval.getSeconds() + 86400L * interval.getDays() + 3600L * interval.getHours() + 60L * interval.getMinutes();
                    final long nanos = 1000L * interval.getMicroSeconds();
                    return Duration.ofSeconds(seconds, nanos);
                }
                return value;
            }
        };
    }
}
