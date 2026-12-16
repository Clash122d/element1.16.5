// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor;

import java.time.format.DateTimeFormatterBuilder;
import java.util.Locale;
import java.time.temporal.TemporalUnit;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Calendar;
import java.sql.Timestamp;
import java.util.Date;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.Instant;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.util.TimeZone;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;

public final class DateTimeUtils
{
    public static final String FORMAT_STRING_DATE = "yyyy-MM-dd";
    public static final String FORMAT_STRING_TIME_WITH_OFFSET = "HH:mm:ssXXX";
    public static final String FORMAT_STRING_TIME = "HH:mm:ss";
    public static final String FORMAT_STRING_TIMESTAMP = "yyyy-MM-dd HH:mm:ss";
    public static final String FORMAT_STRING_TIMESTAMP_WITH_MILLIS = "yyyy-MM-dd HH:mm:ss.SSS";
    public static final String FORMAT_STRING_TIMESTAMP_WITH_MICROS = "yyyy-MM-dd HH:mm:ss.SSSSSS";
    public static final String FORMAT_STRING_TIMESTAMP_WITH_NANOS = "yyyy-MM-dd HH:mm:ss.SSSSSSSSS";
    public static final String FORMAT_STRING_TIMESTAMP_WITH_MILLIS_AND_OFFSET = "yyyy-MM-dd HH:mm:ss.SSSXXX";
    public static final String FORMAT_STRING_TIMESTAMP_WITH_MICROS_AND_OFFSET = "yyyy-MM-dd HH:mm:ss.SSSSSSXXX";
    public static final String FORMAT_STRING_TIMESTAMP_WITH_NANOS_AND_OFFSET = "yyyy-MM-dd HH:mm:ss.SSSSSSSSSXXX";
    public static final String FORMAT_STRING_TIMESTAMP_WITH_MICROS_AND_OFFSET_NOZ = "yyyy-MM-dd HH:mm:ss.SSSSSSxxx";
    public static final String FORMAT_STRING_TIMESTAMP_WITH_NANOS_AND_OFFSET_NOZ = "yyyy-MM-dd HH:mm:ss.SSSSSSSSSxxx";
    public static final DateTimeFormatter DATE_TIME_FORMATTER_DATE;
    public static final DateTimeFormatter DATE_TIME_FORMATTER_TIME_WITH_OFFSET;
    public static final DateTimeFormatter DATE_TIME_FORMATTER_TIME;
    public static final DateTimeFormatter DATE_TIME_FORMATTER_TIMESTAMP_WITH_MILLIS;
    public static final DateTimeFormatter DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS;
    public static final DateTimeFormatter DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS;
    public static final DateTimeFormatter DATE_TIME_FORMATTER_TIMESTAMP_WITH_MILLIS_AND_OFFSET;
    public static final DateTimeFormatter DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS_AND_OFFSET;
    public static final DateTimeFormatter DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS_AND_OFFSET_NOZ;
    public static final DateTimeFormatter DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS_AND_OFFSET;
    public static final DateTimeFormatter DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS_AND_OFFSET_NOZ;
    public static final String JDBC_ESCAPE_START_DATE = "{d '";
    public static final String JDBC_ESCAPE_START_TIME = "{t '";
    public static final String JDBC_ESCAPE_START_TIMESTAMP = "{ts '";
    public static final String JDBC_ESCAPE_END = "'}";
    public static final DateTimeFormatter DATE_TIME;
    private static final ThreadLocal<SimpleDateFormat> LOCAL_DATE_FORMAT;
    private static final ThreadLocal<SimpleDateFormat> LOCAL_TIME_FORMAT;
    private static final ThreadLocal<SimpleDateFormat> TIME_WITH_OFFSET_FORMAT;
    private static final ThreadLocal<SimpleDateFormat> TIMESTAMP_WITH_MILLIS_FORMAT;
    public static final DateTimeFormatter OFFSET_DATE_TIME;
    
    private DateTimeUtils() {
    }
    
    public static void appendAsTimestampWithNanos(final SqlAppender appender, final TemporalAccessor temporalAccessor, final boolean supportsOffset, final TimeZone jdbcTimeZone) {
        appendAsTimestamp(appender, temporalAccessor, supportsOffset, jdbcTimeZone, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS_AND_OFFSET);
    }
    
    public static void appendAsTimestampWithNanos(final SqlAppender appender, final TemporalAccessor temporalAccessor, final boolean supportsOffset, final TimeZone jdbcTimeZone, final boolean allowZforZeroOffset) {
        appendAsTimestamp(appender, temporalAccessor, supportsOffset, jdbcTimeZone, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS, allowZforZeroOffset ? DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS_AND_OFFSET : DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS_AND_OFFSET_NOZ);
    }
    
    public static void appendAsTimestampWithMicros(final SqlAppender appender, final TemporalAccessor temporalAccessor, final boolean supportsOffset, final TimeZone jdbcTimeZone) {
        appendAsTimestamp(appender, temporalAccessor, supportsOffset, jdbcTimeZone, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS_AND_OFFSET);
    }
    
    public static void appendAsTimestampWithMicros(final SqlAppender appender, final TemporalAccessor temporalAccessor, final boolean supportsOffset, final TimeZone jdbcTimeZone, final boolean allowZforZeroOffset) {
        appendAsTimestamp(appender, temporalAccessor, supportsOffset, jdbcTimeZone, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS, allowZforZeroOffset ? DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS_AND_OFFSET : DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS_AND_OFFSET_NOZ);
    }
    
    public static void appendAsTimestampWithMillis(final SqlAppender appender, final TemporalAccessor temporalAccessor, final boolean supportsOffset, final TimeZone jdbcTimeZone) {
        appendAsTimestamp(appender, temporalAccessor, supportsOffset, jdbcTimeZone, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_MILLIS, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_MILLIS_AND_OFFSET);
    }
    
    private static void appendAsTimestamp(final SqlAppender appender, final TemporalAccessor temporalAccessor, final boolean supportsOffset, final TimeZone jdbcTimeZone, final DateTimeFormatter format, final DateTimeFormatter formatWithOffset) {
        if (temporalAccessor.isSupported(ChronoField.OFFSET_SECONDS)) {
            if (supportsOffset) {
                formatWithOffset.formatTo(temporalAccessor, appender);
            }
            else {
                format.formatTo(LocalDateTime.ofInstant(Instant.from(temporalAccessor), jdbcTimeZone.toZoneId()), appender);
            }
        }
        else if (temporalAccessor instanceof Instant) {
            if (supportsOffset) {
                formatWithOffset.formatTo(((Instant)temporalAccessor).atZone(jdbcTimeZone.toZoneId()), appender);
            }
            else {
                format.formatTo(LocalDateTime.ofInstant((Instant)temporalAccessor, jdbcTimeZone.toZoneId()), appender);
            }
        }
        else {
            format.formatTo(temporalAccessor, appender);
        }
    }
    
    public static void appendAsDate(final SqlAppender appender, final TemporalAccessor temporalAccessor) {
        DateTimeUtils.DATE_TIME_FORMATTER_DATE.formatTo(temporalAccessor, appender);
    }
    
    public static void appendAsTime(final SqlAppender appender, final TemporalAccessor temporalAccessor, final boolean supportsOffset, final TimeZone jdbcTimeZone) {
        if (temporalAccessor.isSupported(ChronoField.OFFSET_SECONDS)) {
            if (supportsOffset) {
                DateTimeUtils.DATE_TIME_FORMATTER_TIME_WITH_OFFSET.formatTo(temporalAccessor, appender);
            }
            else {
                DateTimeUtils.DATE_TIME_FORMATTER_TIME.formatTo(LocalTime.from(temporalAccessor), appender);
            }
        }
        else {
            DateTimeUtils.DATE_TIME_FORMATTER_TIME.formatTo(temporalAccessor, appender);
        }
    }
    
    public static void appendAsLocalTime(final SqlAppender appender, final TemporalAccessor temporalAccessor) {
        DateTimeUtils.DATE_TIME_FORMATTER_TIME.formatTo(temporalAccessor, appender);
    }
    
    public static void appendAsTimestampWithMillis(final SqlAppender appender, final Date date, final TimeZone jdbcTimeZone) {
        final SimpleDateFormat simpleDateFormat = DateTimeUtils.TIMESTAMP_WITH_MILLIS_FORMAT.get();
        final TimeZone originalTimeZone = simpleDateFormat.getTimeZone();
        try {
            simpleDateFormat.setTimeZone(jdbcTimeZone);
            appender.appendSql(simpleDateFormat.format(date));
        }
        finally {
            simpleDateFormat.setTimeZone(originalTimeZone);
        }
    }
    
    public static void appendAsTimestampWithMicros(final SqlAppender appender, final Date date, final TimeZone jdbcTimeZone) {
        if (date instanceof Timestamp) {
            appendAsTimestamp(appender, date.toInstant().atZone(jdbcTimeZone.toZoneId()), false, jdbcTimeZone, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS_AND_OFFSET);
        }
        else {
            final SimpleDateFormat simpleDateFormat = DateTimeUtils.TIMESTAMP_WITH_MILLIS_FORMAT.get();
            final TimeZone originalTimeZone = simpleDateFormat.getTimeZone();
            try {
                simpleDateFormat.setTimeZone(jdbcTimeZone);
                appender.appendSql(simpleDateFormat.format(date));
            }
            finally {
                simpleDateFormat.setTimeZone(originalTimeZone);
            }
        }
    }
    
    public static void appendAsTimestampWithNanos(final SqlAppender appender, final Date date, final TimeZone jdbcTimeZone) {
        if (date instanceof Timestamp) {
            appendAsTimestamp(appender, date.toInstant().atZone(jdbcTimeZone.toZoneId()), false, jdbcTimeZone, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS, DateTimeUtils.DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS_AND_OFFSET);
        }
        else {
            final SimpleDateFormat simpleDateFormat = DateTimeUtils.TIMESTAMP_WITH_MILLIS_FORMAT.get();
            final TimeZone originalTimeZone = simpleDateFormat.getTimeZone();
            try {
                simpleDateFormat.setTimeZone(jdbcTimeZone);
                appender.appendSql(simpleDateFormat.format(date));
            }
            finally {
                simpleDateFormat.setTimeZone(originalTimeZone);
            }
        }
    }
    
    public static void appendAsDate(final SqlAppender appender, final Date date) {
        appender.appendSql(DateTimeUtils.LOCAL_DATE_FORMAT.get().format(date));
    }
    
    @Deprecated
    public static void appendAsTime(final SqlAppender appender, final Date date) {
        appendAsLocalTime(appender, date);
    }
    
    public static void appendAsTime(final SqlAppender appender, final Date date, final TimeZone jdbcTimeZone) {
        final SimpleDateFormat simpleDateFormat = DateTimeUtils.TIME_WITH_OFFSET_FORMAT.get();
        final TimeZone originalTimeZone = simpleDateFormat.getTimeZone();
        try {
            simpleDateFormat.setTimeZone(jdbcTimeZone);
            appender.appendSql(simpleDateFormat.format(date));
        }
        finally {
            simpleDateFormat.setTimeZone(originalTimeZone);
        }
    }
    
    public static void appendAsLocalTime(final SqlAppender appender, final Date date) {
        appender.appendSql(DateTimeUtils.LOCAL_TIME_FORMAT.get().format(date));
    }
    
    public static void appendAsTimestampWithMillis(final SqlAppender appender, final Calendar calendar, final TimeZone jdbcTimeZone) {
        final SimpleDateFormat simpleDateFormat = DateTimeUtils.TIMESTAMP_WITH_MILLIS_FORMAT.get();
        final TimeZone originalTimeZone = simpleDateFormat.getTimeZone();
        try {
            simpleDateFormat.setTimeZone(jdbcTimeZone);
            appender.appendSql(simpleDateFormat.format(calendar.getTime()));
        }
        finally {
            simpleDateFormat.setTimeZone(originalTimeZone);
        }
    }
    
    @Deprecated(forRemoval = true)
    public static void appendAsTimestampWithMicros(final SqlAppender appender, final Calendar calendar, final TimeZone jdbcTimeZone) {
        final SimpleDateFormat simpleDateFormat = DateTimeUtils.TIMESTAMP_WITH_MILLIS_FORMAT.get();
        final TimeZone originalTimeZone = simpleDateFormat.getTimeZone();
        try {
            simpleDateFormat.setTimeZone(jdbcTimeZone);
            appender.appendSql(simpleDateFormat.format(calendar.getTime()));
        }
        finally {
            simpleDateFormat.setTimeZone(originalTimeZone);
        }
    }
    
    public static void appendAsDate(final SqlAppender appender, final Calendar calendar) {
        final SimpleDateFormat simpleDateFormat = DateTimeUtils.LOCAL_DATE_FORMAT.get();
        final TimeZone originalTimeZone = simpleDateFormat.getTimeZone();
        try {
            simpleDateFormat.setTimeZone(calendar.getTimeZone());
            appender.appendSql(simpleDateFormat.format(calendar.getTime()));
        }
        finally {
            simpleDateFormat.setTimeZone(originalTimeZone);
        }
    }
    
    @Deprecated
    public static void appendAsTime(final SqlAppender appender, final Calendar calendar) {
        appendAsLocalTime(appender, calendar);
    }
    
    public static void appendAsTime(final SqlAppender appender, final Calendar calendar, final TimeZone jdbcTimeZone) {
        final SimpleDateFormat simpleDateFormat = DateTimeUtils.TIME_WITH_OFFSET_FORMAT.get();
        final TimeZone originalTimeZone = simpleDateFormat.getTimeZone();
        try {
            simpleDateFormat.setTimeZone(jdbcTimeZone);
            appender.appendSql(simpleDateFormat.format(calendar.getTime()));
        }
        finally {
            simpleDateFormat.setTimeZone(originalTimeZone);
        }
    }
    
    public static void appendAsLocalTime(final SqlAppender appender, final Calendar calendar) {
        appender.appendSql(DateTimeUtils.LOCAL_TIME_FORMAT.get().format(calendar.getTime()));
    }
    
    public static <T extends Temporal> T adjustToDefaultPrecision(final T temporal, final Dialect d) {
        return adjustToPrecision(temporal, d.getDefaultTimestampPrecision(), d);
    }
    
    public static <T extends Temporal> T adjustToPrecision(final T temporal, final int precision, final Dialect d) {
        return d.doesRoundTemporalOnOverflow() ? roundToSecondPrecision(temporal, precision) : truncateToPrecision(temporal, precision);
    }
    
    public static <T extends Temporal> T truncateToPrecision(final T temporal, final int precision) {
        if (precision >= 9 || !temporal.isSupported(ChronoField.NANO_OF_SECOND)) {
            return temporal;
        }
        final long factor = pow10(9 - precision);
        return (T)temporal.with(ChronoField.NANO_OF_SECOND, temporal.get(ChronoField.NANO_OF_SECOND) / factor * factor);
    }
    
    @Deprecated(forRemoval = true, since = "6.6.1")
    public static <T extends Temporal> T roundToDefaultPrecision(final T temporal, final Dialect d) {
        final int defaultTimestampPrecision = d.getDefaultTimestampPrecision();
        if (defaultTimestampPrecision >= 9 || !temporal.isSupported(ChronoField.NANO_OF_SECOND)) {
            return temporal;
        }
        return (T)temporal.with(ChronoField.NANO_OF_SECOND, roundToPrecision(temporal.get(ChronoField.NANO_OF_SECOND), defaultTimestampPrecision));
    }
    
    public static <T extends Temporal> T roundToSecondPrecision(final T temporal, final int precision) {
        if (precision >= 9 || !temporal.isSupported(ChronoField.NANO_OF_SECOND)) {
            return temporal;
        }
        if (precision == 0) {
            return (T)((temporal.get(ChronoField.NANO_OF_SECOND) >= 500000000L) ? temporal.plus(1L, ChronoUnit.SECONDS).with(ChronoField.NANO_OF_SECOND, 0L) : temporal.with(ChronoField.NANO_OF_SECOND, 0L));
        }
        final long nanos = roundToPrecision(temporal.get(ChronoField.NANO_OF_SECOND), precision);
        if (nanos == 1000000000L) {
            return (T)temporal.plus(1L, ChronoUnit.SECONDS).with(ChronoField.NANO_OF_SECOND, 0L);
        }
        return (T)temporal.with(ChronoField.NANO_OF_SECOND, nanos);
    }
    
    public static long roundToPrecision(final int nano, final int precision) {
        assert precision > 0 : "Can't round fractional seconds to less-than 0";
        if (precision >= 9) {
            return nano;
        }
        final int precisionMask = pow10(9 - precision);
        final int nanosToRound = nano % precisionMask;
        return nano - nanosToRound + ((nanosToRound >= precisionMask >> 1) ? precisionMask : 0);
    }
    
    private static int pow10(final int exponent) {
        switch (exponent) {
            case 0: {
                return 1;
            }
            case 1: {
                return 10;
            }
            case 2: {
                return 100;
            }
            case 3: {
                return 1000;
            }
            case 4: {
                return 10000;
            }
            case 5: {
                return 100000;
            }
            case 6: {
                return 1000000;
            }
            case 7: {
                return 10000000;
            }
            case 8: {
                return 100000000;
            }
            default: {
                return (int)Math.pow(10.0, exponent);
            }
        }
    }
    
    static {
        DATE_TIME_FORMATTER_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.ENGLISH);
        DATE_TIME_FORMATTER_TIME_WITH_OFFSET = DateTimeFormatter.ofPattern("HH:mm:ssXXX", Locale.ENGLISH);
        DATE_TIME_FORMATTER_TIME = DateTimeFormatter.ofPattern("HH:mm:ss", Locale.ENGLISH);
        DATE_TIME_FORMATTER_TIMESTAMP_WITH_MILLIS = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS", Locale.ENGLISH);
        DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS", Locale.ENGLISH);
        DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSSSSS", Locale.ENGLISH);
        DATE_TIME_FORMATTER_TIMESTAMP_WITH_MILLIS_AND_OFFSET = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSXXX", Locale.ENGLISH);
        DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS_AND_OFFSET = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSSXXX", Locale.ENGLISH);
        DATE_TIME_FORMATTER_TIMESTAMP_WITH_MICROS_AND_OFFSET_NOZ = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSSxxx", Locale.ENGLISH);
        DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS_AND_OFFSET = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSSSSSXXX", Locale.ENGLISH);
        DATE_TIME_FORMATTER_TIMESTAMP_WITH_NANOS_AND_OFFSET_NOZ = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSSSSSxxx", Locale.ENGLISH);
        DATE_TIME = new DateTimeFormatterBuilder().parseCaseInsensitive().append(DateTimeFormatter.ISO_LOCAL_DATE).optionalStart().appendLiteral(' ').optionalEnd().optionalStart().appendLiteral('T').optionalEnd().append(DateTimeFormatter.ISO_LOCAL_TIME).optionalStart().appendLiteral(' ').optionalEnd().optionalStart().appendZoneOrOffsetId().optionalEnd().toFormatter();
        LOCAL_DATE_FORMAT = ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH));
        LOCAL_TIME_FORMAT = ThreadLocal.withInitial(() -> new SimpleDateFormat("HH:mm:ss", Locale.ENGLISH));
        TIME_WITH_OFFSET_FORMAT = ThreadLocal.withInitial(() -> new SimpleDateFormat("HH:mm:ssXXX", Locale.ENGLISH));
        TIMESTAMP_WITH_MILLIS_FORMAT = ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ENGLISH));
        OFFSET_DATE_TIME = new DateTimeFormatterBuilder().parseCaseInsensitive().append(DateTimeFormatter.ISO_LOCAL_DATE).optionalStart().appendLiteral(' ').optionalEnd().optionalStart().appendLiteral('T').optionalEnd().append(DateTimeFormatter.ISO_LOCAL_TIME).optionalStart().appendLiteral(' ').optionalEnd().appendOffset("+HH:mm", "+00").toFormatter();
    }
}
