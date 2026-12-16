// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.time.format.DateTimeFormatterBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.sql.Time;
import java.sql.Date;
import java.time.ZoneId;
import java.sql.Timestamp;
import java.util.GregorianCalendar;
import java.util.Calendar;
import java.time.Instant;
import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.time.ZoneOffset;
import java.time.LocalDateTime;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.CharSequenceHelper;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.util.Comparator;
import java.time.format.DateTimeFormatter;
import java.time.OffsetDateTime;

public class OffsetDateTimeJavaType extends AbstractTemporalJavaType<OffsetDateTime> implements VersionJavaType<OffsetDateTime>
{
    public static final OffsetDateTimeJavaType INSTANCE;
    private static final DateTimeFormatter PARSE_FORMATTER;
    
    public OffsetDateTimeJavaType() {
        super(OffsetDateTime.class, ImmutableMutabilityPlan.instance(), OffsetDateTime.timeLineOrder());
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.TIMESTAMP;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators stdIndicators) {
        if (stdIndicators.isPreferJavaTimeJdbcTypesEnabled()) {
            return stdIndicators.getJdbcType(3012);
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
    public String toString(final OffsetDateTime value) {
        return DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(value);
    }
    
    @Override
    public OffsetDateTime fromString(final CharSequence string) {
        return OffsetDateTime.from(DateTimeFormatter.ISO_OFFSET_DATE_TIME.parse(string));
    }
    
    @Override
    public OffsetDateTime fromEncodedString(final CharSequence string, final int start, final int end) {
        final TemporalAccessor temporalAccessor = OffsetDateTimeJavaType.PARSE_FORMATTER.parse(CharSequenceHelper.subSequence(string, start, end));
        if (temporalAccessor.isSupported(ChronoField.OFFSET_SECONDS)) {
            return OffsetDateTime.from(temporalAccessor);
        }
        return LocalDateTime.from(temporalAccessor).atOffset(ZoneOffset.UTC);
    }
    
    @Override
    public <X> X unwrap(final OffsetDateTime offsetDateTime, final Class<X> type, final WrapperOptions options) {
        if (offsetDateTime == null) {
            return null;
        }
        if (OffsetDateTime.class.isAssignableFrom(type)) {
            return (X)offsetDateTime;
        }
        if (ZonedDateTime.class.isAssignableFrom(type)) {
            return (X)offsetDateTime.toZonedDateTime();
        }
        if (Instant.class.isAssignableFrom(type)) {
            return (X)offsetDateTime.toInstant();
        }
        if (Calendar.class.isAssignableFrom(type)) {
            return (X)GregorianCalendar.from(offsetDateTime.toZonedDateTime());
        }
        if (Timestamp.class.isAssignableFrom(type)) {
            if (offsetDateTime.getYear() < 1905) {
                return (X)Timestamp.valueOf(offsetDateTime.atZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime());
            }
            return (X)Timestamp.from(offsetDateTime.toInstant());
        }
        else {
            if (Date.class.isAssignableFrom(type)) {
                return (X)java.util.Date.from(offsetDateTime.toInstant());
            }
            if (Time.class.isAssignableFrom(type)) {
                return (X)java.util.Date.from(offsetDateTime.toInstant());
            }
            if (java.util.Date.class.isAssignableFrom(type)) {
                return (X)java.util.Date.from(offsetDateTime.toInstant());
            }
            if (Long.class.isAssignableFrom(type)) {
                return (X)Long.valueOf(offsetDateTime.toInstant().toEpochMilli());
            }
            throw this.unknownUnwrap(type);
        }
    }
    
    @Override
    public <X> OffsetDateTime wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof OffsetDateTime) {
            return (OffsetDateTime)value;
        }
        if (value instanceof ZonedDateTime) {
            final ZonedDateTime zonedDateTime = (ZonedDateTime)value;
            return OffsetDateTime.of(zonedDateTime.toLocalDateTime(), zonedDateTime.getOffset());
        }
        if (value instanceof Instant) {
            final Instant instant = (Instant)value;
            return instant.atOffset(ZoneOffset.UTC);
        }
        if (value instanceof Timestamp) {
            final Timestamp ts = (Timestamp)value;
            if (ts.getYear() < 5) {
                return ts.toLocalDateTime().atZone(ZoneId.systemDefault()).toOffsetDateTime();
            }
            return OffsetDateTime.ofInstant(ts.toInstant(), ZoneId.systemDefault());
        }
        else {
            if (value instanceof java.util.Date) {
                final java.util.Date date = (java.util.Date)value;
                return OffsetDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
            }
            if (value instanceof Long) {
                return OffsetDateTime.ofInstant(Instant.ofEpochMilli((long)value), ZoneId.systemDefault());
            }
            if (value instanceof Calendar) {
                final Calendar calendar = (Calendar)value;
                return OffsetDateTime.ofInstant(calendar.toInstant(), calendar.getTimeZone().toZoneId());
            }
            throw this.unknownWrap(value.getClass());
        }
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultTimestampPrecision();
    }
    
    @Override
    public OffsetDateTime seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return OffsetDateTime.now(ClockHelper.forPrecision(precision, session));
    }
    
    @Override
    public OffsetDateTime next(final OffsetDateTime current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return OffsetDateTime.now(ClockHelper.forPrecision(precision, session));
    }
    
    static {
        INSTANCE = new OffsetDateTimeJavaType();
        PARSE_FORMATTER = new DateTimeFormatterBuilder().parseCaseInsensitive().append(DateTimeFormatter.ISO_LOCAL_DATE_TIME).optionalStart().parseLenient().appendOffset("+HH:MM:ss", "Z").parseStrict().toFormatter();
    }
}
