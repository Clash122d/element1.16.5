// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.time.Instant;
import java.util.GregorianCalendar;
import java.util.Calendar;
import java.sql.Time;
import java.time.ZoneId;
import java.sql.Date;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.LocalDateTime;

public class LocalDateTimeJavaType extends AbstractTemporalJavaType<LocalDateTime> implements VersionJavaType<LocalDateTime>
{
    public static final LocalDateTimeJavaType INSTANCE;
    
    public LocalDateTimeJavaType() {
        super(LocalDateTime.class, ImmutableMutabilityPlan.instance());
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.TIMESTAMP;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        if (context.isPreferJavaTimeJdbcTypesEnabled()) {
            return context.getJdbcType(3009);
        }
        return context.getJdbcType(93);
    }
    
    @Override
    protected <X> TemporalJavaType<X> forTimestampPrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)this;
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final LocalDateTime value) {
        return DateTimeFormatter.ISO_DATE_TIME.format(value);
    }
    
    @Override
    public LocalDateTime fromString(final CharSequence string) {
        return LocalDateTime.from(DateTimeFormatter.ISO_DATE_TIME.parse(string));
    }
    
    @Override
    public <X> X unwrap(final LocalDateTime value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (LocalDateTime.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (Timestamp.class.isAssignableFrom(type)) {
            return (X)Timestamp.valueOf(value);
        }
        if (Date.class.isAssignableFrom(type)) {
            final Instant instant = value.atZone(ZoneId.systemDefault()).toInstant();
            return (X)java.util.Date.from(instant);
        }
        if (Time.class.isAssignableFrom(type)) {
            final Instant instant = value.atZone(ZoneId.systemDefault()).toInstant();
            return (X)java.util.Date.from(instant);
        }
        if (java.util.Date.class.isAssignableFrom(type)) {
            final Instant instant = value.atZone(ZoneId.systemDefault()).toInstant();
            return (X)java.util.Date.from(instant);
        }
        if (Calendar.class.isAssignableFrom(type)) {
            return (X)GregorianCalendar.from(value.atZone(ZoneId.systemDefault()));
        }
        if (Long.class.isAssignableFrom(type)) {
            final Instant instant = value.atZone(ZoneId.systemDefault()).toInstant();
            return (X)Long.valueOf(instant.toEpochMilli());
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> LocalDateTime wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof LocalDateTime) {
            return (LocalDateTime)value;
        }
        if (value instanceof Timestamp) {
            final Timestamp ts = (Timestamp)value;
            return ts.toLocalDateTime();
        }
        if (value instanceof Long) {
            final Instant instant = Instant.ofEpochMilli((long)value);
            return LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        }
        if (value instanceof Calendar) {
            final Calendar calendar = (Calendar)value;
            return LocalDateTime.ofInstant(calendar.toInstant(), calendar.getTimeZone().toZoneId());
        }
        if (value instanceof java.util.Date) {
            final java.util.Date ts2 = (java.util.Date)value;
            final Instant instant2 = ts2.toInstant();
            return LocalDateTime.ofInstant(instant2, ZoneId.systemDefault());
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public boolean isWider(final JavaType<?> javaType) {
        final String typeName = javaType.getTypeName();
        switch (typeName) {
            case "java.sql.Date":
            case "java.sql.Timestamp":
            case "java.util.Date":
            case "java.util.Calendar": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultTimestampPrecision();
    }
    
    @Override
    public LocalDateTime seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return LocalDateTime.now(ClockHelper.forPrecision(precision, session));
    }
    
    @Override
    public LocalDateTime next(final LocalDateTime current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return LocalDateTime.now(ClockHelper.forPrecision(precision, session));
    }
    
    static {
        INSTANCE = new LocalDateTimeJavaType();
    }
}
