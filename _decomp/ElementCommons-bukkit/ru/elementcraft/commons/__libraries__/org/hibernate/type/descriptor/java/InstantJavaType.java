// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.time.ZonedDateTime;
import java.sql.Time;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.GregorianCalendar;
import java.time.ZoneId;
import java.util.Calendar;
import java.time.ZoneOffset;
import java.time.OffsetDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.Instant;

public class InstantJavaType extends AbstractTemporalJavaType<Instant> implements VersionJavaType<Instant>
{
    public static final InstantJavaType INSTANCE;
    
    public InstantJavaType() {
        super(Instant.class, ImmutableMutabilityPlan.instance());
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.TIMESTAMP;
    }
    
    @Override
    protected <X> TemporalJavaType<X> forDatePrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)this;
    }
    
    @Override
    protected <X> TemporalJavaType<X> forTimestampPrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)this;
    }
    
    @Override
    protected <X> TemporalJavaType<X> forTimePrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)this;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getJdbcType(context.getPreferredSqlTypeCodeForInstant());
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Instant value) {
        return DateTimeFormatter.ISO_INSTANT.format(value);
    }
    
    @Override
    public Instant fromString(final CharSequence string) {
        return Instant.from(DateTimeFormatter.ISO_INSTANT.parse(string));
    }
    
    @Override
    public <X> X unwrap(final Instant instant, final Class<X> type, final WrapperOptions options) {
        if (instant == null) {
            return null;
        }
        if (Instant.class.isAssignableFrom(type)) {
            return (X)instant;
        }
        if (OffsetDateTime.class.isAssignableFrom(type)) {
            return (X)instant.atOffset(ZoneOffset.UTC);
        }
        if (Calendar.class.isAssignableFrom(type)) {
            return (X)GregorianCalendar.from(instant.atZone(ZoneOffset.UTC));
        }
        if (Timestamp.class.isAssignableFrom(type)) {
            final ZonedDateTime zonedDateTime = instant.atZone(ZoneId.systemDefault());
            if (zonedDateTime.getYear() < 1905) {
                return (X)Timestamp.valueOf(zonedDateTime.toLocalDateTime());
            }
            return (X)Timestamp.from(instant);
        }
        else {
            if (Date.class.isAssignableFrom(type)) {
                return (X)new Date(instant.toEpochMilli());
            }
            if (Time.class.isAssignableFrom(type)) {
                return (X)new Time(instant.toEpochMilli() % 86400000L);
            }
            if (java.util.Date.class.isAssignableFrom(type)) {
                return (X)java.util.Date.from(instant);
            }
            if (Long.class.isAssignableFrom(type)) {
                return (X)Long.valueOf(instant.toEpochMilli());
            }
            throw this.unknownUnwrap(type);
        }
    }
    
    @Override
    public <X> Instant wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Instant) {
            return (Instant)value;
        }
        if (value instanceof OffsetDateTime) {
            return ((OffsetDateTime)value).toInstant();
        }
        if (value instanceof Timestamp) {
            final Timestamp ts = (Timestamp)value;
            if (ts.getYear() < 5) {
                return ts.toLocalDateTime().atZone(ZoneId.systemDefault()).toInstant();
            }
            return ts.toInstant();
        }
        else {
            if (value instanceof Long) {
                return Instant.ofEpochMilli((long)value);
            }
            if (value instanceof Calendar) {
                final Calendar calendar = (Calendar)value;
                return ZonedDateTime.ofInstant(calendar.toInstant(), calendar.getTimeZone().toZoneId()).toInstant();
            }
            if (value instanceof java.util.Date) {
                return ((java.util.Date)value).toInstant();
            }
            throw this.unknownWrap(value.getClass());
        }
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultTimestampPrecision();
    }
    
    @Override
    public Instant seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return Instant.now(ClockHelper.forPrecision(precision, session));
    }
    
    @Override
    public Instant next(final Instant current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return Instant.now(ClockHelper.forPrecision(precision, session));
    }
    
    static {
        INSTANCE = new InstantJavaType();
    }
}
