// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.time.LocalDateTime;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Date;
import java.sql.Timestamp;
import java.util.GregorianCalendar;
import java.util.Calendar;
import java.time.ZoneId;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.LocalTime;

public class LocalTimeJavaType extends AbstractTemporalJavaType<LocalTime>
{
    public static final LocalTimeJavaType INSTANCE;
    
    public LocalTimeJavaType() {
        super(LocalTime.class, ImmutableMutabilityPlan.instance());
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.TIME;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        if (context.isPreferJavaTimeJdbcTypesEnabled()) {
            return context.getJdbcType(3011);
        }
        return context.getJdbcType(92);
    }
    
    @Override
    protected <X> TemporalJavaType<X> forTimePrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)this;
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final LocalTime value) {
        return DateTimeFormatter.ISO_LOCAL_TIME.format(value);
    }
    
    @Override
    public LocalTime fromString(final CharSequence string) {
        return LocalTime.from(DateTimeFormatter.ISO_LOCAL_TIME.parse(string));
    }
    
    @Override
    public <X> X unwrap(final LocalTime value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (LocalTime.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (Time.class.isAssignableFrom(type)) {
            final Time time = Time.valueOf(value);
            if (value.getNano() == 0) {
                return (X)time;
            }
            return (X)new Time(time.getTime() + DateTimeUtils.roundToPrecision(value.getNano(), 3) / 1000000L);
        }
        else {
            final ZonedDateTime zonedDateTime = value.atDate(LocalDate.of(1970, 1, 1)).atZone(ZoneId.systemDefault());
            if (Calendar.class.isAssignableFrom(type)) {
                return (X)GregorianCalendar.from(zonedDateTime);
            }
            final Instant instant = zonedDateTime.toInstant();
            if (Timestamp.class.isAssignableFrom(type)) {
                return (X)Timestamp.from(instant);
            }
            if (Date.class.equals(type)) {
                return (X)Date.from(instant);
            }
            if (Long.class.isAssignableFrom(type)) {
                return (X)Long.valueOf(instant.toEpochMilli());
            }
            throw this.unknownUnwrap(type);
        }
    }
    
    @Override
    public <X> LocalTime wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof LocalTime) {
            return (LocalTime)value;
        }
        if (value instanceof Time) {
            final Time time = (Time)value;
            final LocalTime localTime = time.toLocalTime();
            long millis = time.getTime() % 1000L;
            if (millis == 0L) {
                return localTime;
            }
            if (millis < 0L) {
                millis += 1000L;
            }
            return localTime.with((TemporalField)ChronoField.NANO_OF_SECOND, millis * 1000000L);
        }
        else {
            if (value instanceof Timestamp) {
                final Timestamp ts = (Timestamp)value;
                return LocalDateTime.ofInstant(ts.toInstant(), ZoneId.systemDefault()).toLocalTime();
            }
            if (value instanceof Long) {
                final Instant instant = Instant.ofEpochMilli((long)value);
                return LocalDateTime.ofInstant(instant, ZoneId.systemDefault()).toLocalTime();
            }
            if (value instanceof Calendar) {
                final Calendar calendar = (Calendar)value;
                return LocalDateTime.ofInstant(calendar.toInstant(), calendar.getTimeZone().toZoneId()).toLocalTime();
            }
            if (value instanceof Date) {
                final Date ts2 = (Date)value;
                final Instant instant2 = Instant.ofEpochMilli(ts2.getTime());
                return LocalDateTime.ofInstant(instant2, ZoneId.systemDefault()).toLocalTime();
            }
            throw this.unknownWrap(value.getClass());
        }
    }
    
    @Override
    public boolean isWider(final JavaType<?> javaType) {
        final String typeName = javaType.getTypeName();
        switch (typeName) {
            case "java.sql.Time": {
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
    
    static {
        INSTANCE = new LocalTimeJavaType();
    }
}
