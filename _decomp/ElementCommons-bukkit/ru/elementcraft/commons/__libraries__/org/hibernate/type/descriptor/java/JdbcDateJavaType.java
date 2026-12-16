// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.time.format.DateTimeFormatterBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.time.LocalTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.CharSequenceHelper;
import java.time.format.DateTimeParseException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.time.ZoneId;
import java.time.temporal.TemporalAccessor;
import java.sql.Timestamp;
import java.util.GregorianCalendar;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Calendar;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class JdbcDateJavaType extends AbstractTemporalJavaType<Date>
{
    public static final JdbcDateJavaType INSTANCE;
    public static final String DATE_FORMAT = "dd MMMM yyyy";
    public static final DateTimeFormatter LITERAL_FORMATTER;
    private static final DateTimeFormatter ENCODED_FORMATTER;
    
    public JdbcDateJavaType() {
        super(java.sql.Date.class, DateMutabilityPlan.INSTANCE);
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.DATE;
    }
    
    @Override
    public boolean isInstance(final Object value) {
        return value instanceof Date && !(value instanceof Time);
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
        return calendar1.get(2) == calendar2.get(2) && calendar1.get(5) == calendar2.get(5) && calendar1.get(1) == calendar2.get(1);
    }
    
    @Override
    public int extractHashCode(final Date value) {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(value);
        int hashCode = 1;
        hashCode = 31 * hashCode + calendar.get(2);
        hashCode = 31 * hashCode + calendar.get(5);
        hashCode = 31 * hashCode + calendar.get(1);
        return hashCode;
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
        if (LocalDate.class.isAssignableFrom(type)) {
            return this.unwrapLocalDate(value);
        }
        if (java.sql.Date.class.isAssignableFrom(type)) {
            return this.unwrapSqlDate(value);
        }
        if (Date.class.isAssignableFrom(type)) {
            return value;
        }
        if (Long.class.isAssignableFrom(type)) {
            return unwrapDateEpoch(value);
        }
        if (String.class.isAssignableFrom(type)) {
            return this.toString(value);
        }
        if (Calendar.class.isAssignableFrom(type)) {
            final GregorianCalendar cal = new GregorianCalendar();
            cal.setTimeInMillis(unwrapDateEpoch(value));
            return cal;
        }
        if (Timestamp.class.isAssignableFrom(type)) {
            return new Timestamp(unwrapDateEpoch(value));
        }
        if (Time.class.isAssignableFrom(type)) {
            throw new IllegalArgumentException("Illegal attempt to treat `java.sql.Date` as `java.sql.Time`");
        }
        throw this.unknownUnwrap(type);
    }
    
    private LocalDate unwrapLocalDate(final Date value) {
        return (value instanceof java.sql.Date) ? ((java.sql.Date)value).toLocalDate() : new java.sql.Date(unwrapDateEpoch(value)).toLocalDate();
    }
    
    private java.sql.Date unwrapSqlDate(final Date value) {
        if (value instanceof java.sql.Date) {
            final java.sql.Date sqlDate = (java.sql.Date)value;
            final long dateEpoch = toDateEpoch(sqlDate.getTime());
            return (dateEpoch == sqlDate.getTime()) ? sqlDate : new java.sql.Date(dateEpoch);
        }
        return new java.sql.Date(unwrapDateEpoch(value));
    }
    
    private static long unwrapDateEpoch(final Date value) {
        return toDateEpoch(value.getTime());
    }
    
    private static long toDateEpoch(final long value) {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(value);
        calendar.set(11, 0);
        calendar.clear(12);
        calendar.clear(13);
        calendar.clear(14);
        return calendar.getTimeInMillis();
    }
    
    @Override
    public Date wrap(final Object value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof java.sql.Date) {
            return (java.sql.Date)value;
        }
        if (value instanceof Long) {
            return new java.sql.Date(toDateEpoch((long)value));
        }
        if (value instanceof Calendar) {
            return new java.sql.Date(toDateEpoch(((Calendar)value).getTimeInMillis()));
        }
        if (value instanceof Date) {
            return this.unwrapSqlDate((Date)value);
        }
        if (value instanceof LocalDate) {
            return java.sql.Date.valueOf((LocalDate)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public String toString(final Date value) {
        if (value instanceof java.sql.Date) {
            return JdbcDateJavaType.LITERAL_FORMATTER.format(((java.sql.Date)value).toLocalDate());
        }
        return JdbcDateJavaType.LITERAL_FORMATTER.format(LocalDate.ofInstant(value.toInstant(), ZoneId.systemDefault()));
    }
    
    @Override
    public Date fromString(final CharSequence string) {
        try {
            final TemporalAccessor accessor = JdbcDateJavaType.LITERAL_FORMATTER.parse(string);
            return java.sql.Date.valueOf(accessor.query(LocalDate::from));
        }
        catch (final DateTimeParseException pe) {
            throw new HibernateException("could not parse date string " + string, (Throwable)pe);
        }
    }
    
    @Override
    public Date fromEncodedString(final CharSequence charSequence, final int start, final int end) {
        try {
            final TemporalAccessor accessor = JdbcDateJavaType.ENCODED_FORMATTER.parse(CharSequenceHelper.subSequence(charSequence, start, end));
            return java.sql.Date.valueOf(accessor.query(LocalDate::from));
        }
        catch (final DateTimeParseException pe) {
            throw new HibernateException("could not parse time string " + charSequence, (Throwable)pe);
        }
    }
    
    @Override
    public void appendEncodedString(final SqlAppender sb, final Date value) {
        if (value instanceof java.sql.Date) {
            JdbcDateJavaType.LITERAL_FORMATTER.formatTo(((java.sql.Date)value).toLocalDate(), sb);
        }
        else {
            JdbcDateJavaType.LITERAL_FORMATTER.formatTo(LocalTime.ofInstant(value.toInstant(), ZoneId.systemDefault()), sb);
        }
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getJdbcType(91);
    }
    
    @Override
    protected <X> TemporalJavaType<X> forDatePrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)this;
    }
    
    static {
        INSTANCE = new JdbcDateJavaType();
        LITERAL_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
        ENCODED_FORMATTER = new DateTimeFormatterBuilder().append(DateTimeFormatter.ISO_DATE).optionalStart().appendLiteral('T').append(DateTimeFormatter.ISO_LOCAL_TIME).toFormatter();
    }
    
    public static class DateMutabilityPlan extends MutableMutabilityPlan<Date>
    {
        public static final DateMutabilityPlan INSTANCE;
        
        public Date deepCopyNotNull(final Date value) {
            if (value instanceof java.sql.Date) {
                return value;
            }
            return new java.sql.Date(value.getTime());
        }
        
        static {
            INSTANCE = new DateMutabilityPlan();
        }
    }
}
