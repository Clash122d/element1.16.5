// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.time.format.DateTimeFormatterBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.CharSequenceHelper;
import java.time.format.DateTimeParseException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.time.ZoneId;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.sql.Timestamp;
import java.util.GregorianCalendar;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.time.LocalTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.sql.Time;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class JdbcTimeJavaType extends AbstractTemporalJavaType<Date>
{
    public static final JdbcTimeJavaType INSTANCE;
    public static final String TIME_FORMAT = "HH:mm:ss.SSS";
    public static final DateTimeFormatter LITERAL_FORMATTER;
    public static final DateTimeFormatter LOGGABLE_FORMATTER;
    private static final DateTimeFormatter ENCODED_FORMATTER;
    
    public JdbcTimeJavaType() {
        super(Time.class, TimeMutabilityPlan.INSTANCE);
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.TIME;
    }
    
    @Override
    public boolean isInstance(final Object value) {
        return value instanceof Date && !(value instanceof java.sql.Date);
    }
    
    @Override
    public int extractHashCode(final Date value) {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(value);
        int hashCode = 1;
        hashCode = 31 * hashCode + calendar.get(11);
        hashCode = 31 * hashCode + calendar.get(12);
        hashCode = 31 * hashCode + calendar.get(13);
        hashCode = 31 * hashCode + calendar.get(14);
        return hashCode;
    }
    
    @Override
    public boolean areEqual(final Date one, final Date another) {
        if (one == another) {
            return true;
        }
        if (one == null || another == null) {
            return false;
        }
        if (one.getTime() == another.getTime()) {
            return true;
        }
        final Calendar calendar1 = Calendar.getInstance();
        final Calendar calendar2 = Calendar.getInstance();
        calendar1.setTime(one);
        calendar2.setTime(another);
        return calendar1.get(11) == calendar2.get(11) && calendar1.get(12) == calendar2.get(12) && calendar1.get(13) == calendar2.get(13) && calendar1.get(14) == calendar2.get(14);
    }
    
    @Override
    public Date coerce(final Object value, final JavaType.CoercionContext coercionContext) {
        return this.wrap(value, null);
    }
    
    @Override
    public Object unwrap(final Date value, final Class type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (LocalTime.class.isAssignableFrom(type)) {
            final Time time = (Time)((value instanceof Time) ? value : new Time(value.getTime() % 86400000L));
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
            if (Time.class.isAssignableFrom(type)) {
                return (value instanceof Time) ? value : new Time(value.getTime() % 86400000L);
            }
            if (Date.class.isAssignableFrom(type)) {
                return value;
            }
            if (Long.class.isAssignableFrom(type)) {
                return value.getTime();
            }
            if (String.class.isAssignableFrom(type)) {
                return this.toString(value);
            }
            if (Calendar.class.isAssignableFrom(type)) {
                final GregorianCalendar cal = new GregorianCalendar();
                cal.setTimeInMillis(value.getTime());
                return cal;
            }
            if (Timestamp.class.isAssignableFrom(type)) {
                return new Timestamp(value.getTime());
            }
            if (java.sql.Date.class.isAssignableFrom(type)) {
                throw new IllegalArgumentException("Illegal attempt to treat `java.sql.Time` as `java.sql.Date`");
            }
            throw this.unknownUnwrap(type);
        }
    }
    
    @Override
    public Date wrap(final Object value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Time) {
            return (Date)value;
        }
        if (value instanceof Date) {
            return new Time(((Date)value).getTime() % 86400000L);
        }
        if (value instanceof LocalTime) {
            final LocalTime localTime = (LocalTime)value;
            final Time time = Time.valueOf(localTime);
            if (localTime.getNano() == 0) {
                return time;
            }
            return new Time(time.getTime() + DateTimeUtils.roundToPrecision(localTime.getNano(), 3) / 1000000L);
        }
        else {
            if (value instanceof Long) {
                return new Time((long)value);
            }
            if (value instanceof Calendar) {
                return new Time(((Calendar)value).getTimeInMillis() % 86400000L);
            }
            throw this.unknownWrap(value.getClass());
        }
    }
    
    @Override
    public String toString(final Date value) {
        if (value instanceof Time) {
            return JdbcTimeJavaType.LITERAL_FORMATTER.format(((Time)value).toLocalTime());
        }
        return JdbcTimeJavaType.LITERAL_FORMATTER.format(LocalTime.ofInstant(value.toInstant(), ZoneId.systemDefault()));
    }
    
    @Override
    public Date fromString(final CharSequence string) {
        try {
            final TemporalAccessor accessor = JdbcTimeJavaType.LITERAL_FORMATTER.parse(string);
            final LocalTime localTime = LocalTime.from(accessor);
            final Time time = Time.valueOf(localTime);
            time.setTime(time.getTime() + localTime.getNano() / 1000000);
            return time;
        }
        catch (final DateTimeParseException pe) {
            throw new HibernateException("could not parse time string " + string, (Throwable)pe);
        }
    }
    
    @Override
    public Date fromEncodedString(final CharSequence charSequence, final int start, final int end) {
        try {
            final TemporalAccessor accessor = JdbcTimeJavaType.ENCODED_FORMATTER.parse(CharSequenceHelper.subSequence(charSequence, start, end));
            return Time.valueOf(accessor.query(LocalTime::from));
        }
        catch (final DateTimeParseException pe) {
            throw new HibernateException("could not parse time string " + charSequence, (Throwable)pe);
        }
    }
    
    @Override
    public void appendEncodedString(final SqlAppender sb, final Date value) {
        if (value instanceof Time) {
            JdbcTimeJavaType.LITERAL_FORMATTER.formatTo(((Time)value).toLocalTime(), sb);
        }
        else {
            JdbcTimeJavaType.LITERAL_FORMATTER.formatTo(LocalTime.ofInstant(value.toInstant(), ZoneId.systemDefault()), sb);
        }
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getJdbcType(92);
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultTimestampPrecision();
    }
    
    @Override
    protected <X> TemporalJavaType<X> forTimePrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)this;
    }
    
    static {
        INSTANCE = new JdbcTimeJavaType();
        LITERAL_FORMATTER = DateTimeFormatter.ISO_LOCAL_TIME;
        LOGGABLE_FORMATTER = DateTimeFormatter.ISO_LOCAL_TIME;
        ENCODED_FORMATTER = new DateTimeFormatterBuilder().optionalStart().append(DateTimeFormatter.ISO_DATE).appendLiteral('T').optionalEnd().append(DateTimeFormatter.ISO_LOCAL_TIME).toFormatter();
    }
    
    public static class TimeMutabilityPlan extends MutableMutabilityPlan<Date>
    {
        public static final TimeMutabilityPlan INSTANCE;
        
        public Date deepCopyNotNull(final Date value) {
            return new Time(value.getTime());
        }
        
        static {
            INSTANCE = new TimeMutabilityPlan();
        }
    }
}
