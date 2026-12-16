// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.internal;

import java.util.TimeZone;
import java.sql.Time;
import java.time.temporal.TemporalAccessor;
import java.util.Calendar;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.spi.BasicJdbcLiteralFormatter;

public class JdbcLiteralFormatterTemporal<T> extends BasicJdbcLiteralFormatter<T>
{
    private final TemporalType precision;
    
    public JdbcLiteralFormatterTemporal(final JavaType<T> javaType, final TemporalType precision) {
        super(javaType);
        this.precision = precision;
    }
    
    @Override
    public void appendJdbcLiteral(final SqlAppender appender, final Object value, final Dialect dialect, final WrapperOptions options) {
        final TimeZone jdbcTimeZone = getJdbcTimeZone(options);
        if (value instanceof Date) {
            dialect.appendDateTimeLiteral(appender, (Date)value, this.precision, jdbcTimeZone);
        }
        else if (value instanceof Calendar) {
            dialect.appendDateTimeLiteral(appender, (Calendar)value, this.precision, jdbcTimeZone);
        }
        else if (value instanceof TemporalAccessor) {
            dialect.appendDateTimeLiteral(appender, (TemporalAccessor)value, this.precision, jdbcTimeZone);
        }
        else {
            switch (this.precision) {
                case DATE: {
                    dialect.appendDateTimeLiteral(appender, this.unwrap(value, java.sql.Date.class, options), this.precision, jdbcTimeZone);
                    break;
                }
                case TIME: {
                    dialect.appendDateTimeLiteral(appender, this.unwrap(value, Time.class, options), this.precision, jdbcTimeZone);
                    break;
                }
                default: {
                    dialect.appendDateTimeLiteral(appender, this.unwrap(value, Date.class, options), this.precision, jdbcTimeZone);
                    break;
                }
            }
        }
    }
    
    private static TimeZone getJdbcTimeZone(final WrapperOptions options) {
        return (options == null || options.getJdbcTimeZone() == null) ? TimeZone.getDefault() : options.getJdbcTimeZone();
    }
}
