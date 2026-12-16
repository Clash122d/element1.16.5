// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.time.ZoneOffset;
import java.sql.Time;
import java.sql.Date;
import java.time.ZoneId;
import java.sql.Timestamp;
import java.util.GregorianCalendar;
import java.util.Calendar;
import java.time.Instant;
import java.time.OffsetDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ZonedDateTimeComparator;
import java.time.ZonedDateTime;

public class ZonedDateTimeJavaType extends AbstractTemporalJavaType<ZonedDateTime> implements VersionJavaType<ZonedDateTime>
{
    public static final ZonedDateTimeJavaType INSTANCE;
    
    public ZonedDateTimeJavaType() {
        super(ZonedDateTime.class, ImmutableMutabilityPlan.instance(), ZonedDateTimeComparator.INSTANCE);
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.TIMESTAMP;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators stdIndicators) {
        if (stdIndicators.isPreferJavaTimeJdbcTypesEnabled()) {
            return stdIndicators.getJdbcType(3014);
        }
        return stdIndicators.getJdbcType(stdIndicators.getDefaultZonedTimestampSqlType());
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
    public String toString(final ZonedDateTime value) {
        return DateTimeFormatter.ISO_ZONED_DATE_TIME.format(value);
    }
    
    @Override
    public ZonedDateTime fromString(final CharSequence string) {
        return ZonedDateTime.from(DateTimeFormatter.ISO_ZONED_DATE_TIME.parse(string));
    }
    
    @Override
    public <X> X unwrap(final ZonedDateTime zonedDateTime, final Class<X> type, final WrapperOptions options) {
        if (zonedDateTime == null) {
            return null;
        }
        if (ZonedDateTime.class.isAssignableFrom(type)) {
            return (X)zonedDateTime;
        }
        if (OffsetDateTime.class.isAssignableFrom(type)) {
            return (X)OffsetDateTime.of(zonedDateTime.toLocalDateTime(), zonedDateTime.getOffset());
        }
        if (Instant.class.isAssignableFrom(type)) {
            return (X)zonedDateTime.toInstant();
        }
        if (Calendar.class.isAssignableFrom(type)) {
            return (X)GregorianCalendar.from(zonedDateTime);
        }
        if (Timestamp.class.isAssignableFrom(type)) {
            if (zonedDateTime.getYear() < 1905) {
                return (X)Timestamp.valueOf(zonedDateTime.withZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime());
            }
            return (X)Timestamp.from(zonedDateTime.toInstant());
        }
        else {
            if (Date.class.isAssignableFrom(type)) {
                return (X)java.util.Date.from(zonedDateTime.toInstant());
            }
            if (Time.class.isAssignableFrom(type)) {
                return (X)java.util.Date.from(zonedDateTime.toInstant());
            }
            if (java.util.Date.class.isAssignableFrom(type)) {
                return (X)java.util.Date.from(zonedDateTime.toInstant());
            }
            if (Long.class.isAssignableFrom(type)) {
                return (X)Long.valueOf(zonedDateTime.toInstant().toEpochMilli());
            }
            throw this.unknownUnwrap(type);
        }
    }
    
    @Override
    public <X> ZonedDateTime wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof ZonedDateTime) {
            return (ZonedDateTime)value;
        }
        if (value instanceof OffsetDateTime) {
            final OffsetDateTime offsetDateTime = (OffsetDateTime)value;
            return offsetDateTime.toZonedDateTime();
        }
        if (value instanceof Instant) {
            final Instant instant = (Instant)value;
            return instant.atZone(ZoneOffset.UTC);
        }
        if (value instanceof Timestamp) {
            final Timestamp ts = (Timestamp)value;
            if (ts.getYear() < 5) {
                return ts.toLocalDateTime().atZone(ZoneId.systemDefault());
            }
            return ts.toInstant().atZone(ZoneId.systemDefault());
        }
        else {
            if (value instanceof java.util.Date) {
                final java.util.Date date = (java.util.Date)value;
                return ZonedDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
            }
            if (value instanceof Long) {
                return ZonedDateTime.ofInstant(Instant.ofEpochMilli((long)value), ZoneId.systemDefault());
            }
            if (value instanceof Calendar) {
                final Calendar calendar = (Calendar)value;
                return ZonedDateTime.ofInstant(calendar.toInstant(), calendar.getTimeZone().toZoneId());
            }
            throw this.unknownWrap(value.getClass());
        }
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultTimestampPrecision();
    }
    
    @Override
    public ZonedDateTime seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return ZonedDateTime.now(ClockHelper.forPrecision(precision, session));
    }
    
    @Override
    public ZonedDateTime next(final ZonedDateTime current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return ZonedDateTime.now(ClockHelper.forPrecision(precision, session));
    }
    
    static {
        INSTANCE = new ZonedDateTimeJavaType();
    }
}
