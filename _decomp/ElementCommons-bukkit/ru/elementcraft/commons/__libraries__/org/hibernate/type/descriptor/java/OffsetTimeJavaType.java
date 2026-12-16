// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.time.ZoneOffset;
import java.time.ZoneId;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.time.Instant;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Calendar;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.sql.Time;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.LocalTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.OffsetTime;

public class OffsetTimeJavaType extends AbstractTemporalJavaType<OffsetTime>
{
    public static final OffsetTimeJavaType INSTANCE;
    
    public OffsetTimeJavaType() {
        super(OffsetTime.class, ImmutableMutabilityPlan.instance());
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.TIME;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators stdIndicators) {
        if (stdIndicators.isPreferJavaTimeJdbcTypesEnabled()) {
            return stdIndicators.getJdbcType(3013);
        }
        return stdIndicators.getJdbcType(stdIndicators.getDefaultZonedTimeSqlType());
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
    public String toString(final OffsetTime value) {
        return DateTimeFormatter.ISO_OFFSET_TIME.format(value);
    }
    
    @Override
    public OffsetTime fromString(final CharSequence string) {
        return OffsetTime.from(DateTimeFormatter.ISO_OFFSET_TIME.parse(string));
    }
    
    @Override
    public <X> X unwrap(final OffsetTime offsetTime, final Class<X> type, final WrapperOptions options) {
        if (offsetTime == null) {
            return null;
        }
        if (OffsetTime.class.isAssignableFrom(type)) {
            return (X)offsetTime;
        }
        if (LocalTime.class.isAssignableFrom(type)) {
            return (X)offsetTime.withOffsetSameInstant(getCurrentSystemOffset()).toLocalTime();
        }
        if (OffsetDateTime.class.isAssignableFrom(type)) {
            return (X)offsetTime.atDate(LocalDate.EPOCH);
        }
        final OffsetTime jdbcOffsetTime = offsetTime.withOffsetSameInstant(getCurrentJdbcOffset(options));
        if (Time.class.isAssignableFrom(type)) {
            final Time time = Time.valueOf(jdbcOffsetTime.toLocalTime());
            if (jdbcOffsetTime.getNano() == 0) {
                return (X)time;
            }
            return (X)new Time(time.getTime() + DateTimeUtils.roundToPrecision(jdbcOffsetTime.getNano(), 3) / 1000000L);
        }
        else {
            final OffsetDateTime jdbcOffsetDateTime = jdbcOffsetTime.atDate(LocalDate.EPOCH);
            if (Timestamp.class.isAssignableFrom(type)) {
                return (X)Timestamp.valueOf(jdbcOffsetDateTime.toLocalDateTime());
            }
            if (Calendar.class.isAssignableFrom(type)) {
                return (X)GregorianCalendar.from(jdbcOffsetDateTime.toZonedDateTime());
            }
            final Instant instant = offsetTime.atDate(LocalDate.EPOCH).toInstant();
            if (Long.class.isAssignableFrom(type)) {
                return (X)Long.valueOf(instant.toEpochMilli());
            }
            if (Date.class.isAssignableFrom(type)) {
                return (X)Date.from(instant);
            }
            throw this.unknownUnwrap(type);
        }
    }
    
    @Override
    public <X> OffsetTime wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof OffsetTime) {
            return (OffsetTime)value;
        }
        if (value instanceof LocalTime) {
            return ((LocalTime)value).atOffset(getCurrentSystemOffset());
        }
        if (value instanceof OffsetDateTime) {
            return ((OffsetDateTime)value).toOffsetTime();
        }
        if (value instanceof Time) {
            final Time time = (Time)value;
            final OffsetTime offsetTime = time.toLocalTime().atOffset(getCurrentJdbcOffset(options)).withOffsetSameInstant(getCurrentSystemOffset());
            long millis = time.getTime() % 1000L;
            if (millis == 0L) {
                return offsetTime;
            }
            if (millis < 0L) {
                millis += 1000L;
            }
            return offsetTime.with((TemporalField)ChronoField.NANO_OF_SECOND, millis * 1000000L);
        }
        else {
            if (value instanceof Timestamp) {
                final Timestamp ts = (Timestamp)value;
                return ts.toLocalDateTime().toLocalTime().atOffset(getCurrentJdbcOffset(options)).withOffsetSameInstant(getCurrentSystemOffset());
            }
            if (value instanceof Date) {
                final Date date = (Date)value;
                return OffsetTime.ofInstant(date.toInstant(), getCurrentSystemOffset());
            }
            if (value instanceof Long) {
                final long millis2 = (long)value;
                return OffsetTime.ofInstant(Instant.ofEpochMilli(millis2), getCurrentSystemOffset());
            }
            if (value instanceof Calendar) {
                final Calendar calendar = (Calendar)value;
                return OffsetTime.ofInstant(calendar.toInstant(), calendar.getTimeZone().toZoneId());
            }
            throw this.unknownWrap(value.getClass());
        }
    }
    
    private static ZoneOffset getCurrentJdbcOffset(final WrapperOptions options) {
        if (options.getJdbcTimeZone() != null) {
            return OffsetDateTime.now().atZoneSameInstant(options.getJdbcTimeZone().toZoneId()).getOffset();
        }
        return getCurrentSystemOffset();
    }
    
    private static ZoneOffset getCurrentSystemOffset() {
        return OffsetDateTime.now().getOffset();
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultTimestampPrecision();
    }
    
    static {
        INSTANCE = new OffsetTimeJavaType();
    }
}
