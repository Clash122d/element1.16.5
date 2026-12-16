// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.time.ZoneOffset;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.CharSequenceHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.time.format.DateTimeParseException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.time.Instant;
import java.sql.Time;
import java.util.GregorianCalendar;
import java.util.Calendar;
import java.time.ZoneId;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.sql.Timestamp;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class JdbcTimestampJavaType extends AbstractTemporalJavaType<Date> implements VersionJavaType<Date>
{
    public static final JdbcTimestampJavaType INSTANCE;
    public static final String TIMESTAMP_FORMAT = "yyyy-MM-dd HH:mm:ss.SSSSSSSSS";
    public static final DateTimeFormatter LITERAL_FORMATTER;
    private static final DateTimeFormatter ENCODED_FORMATTER;
    
    public JdbcTimestampJavaType() {
        super(Timestamp.class, TimestampMutabilityPlan.INSTANCE);
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.TIMESTAMP;
    }
    
    @Override
    public boolean isInstance(final Object value) {
        return value instanceof Date;
    }
    
    @Override
    public boolean areEqual(final Date one, final Date another) {
        if (one == another) {
            return true;
        }
        if (one == null || another == null) {
            return false;
        }
        final long t1 = one.getTime();
        final long t2 = another.getTime();
        final boolean oneIsTimestamp = one instanceof Timestamp;
        final boolean anotherIsTimestamp = another instanceof Timestamp;
        final int n1 = oneIsTimestamp ? ((Timestamp)one).getNanos() : 0;
        final int n2 = anotherIsTimestamp ? ((Timestamp)another).getNanos() : 0;
        if (t1 != t2) {
            return false;
        }
        if (oneIsTimestamp && anotherIsTimestamp) {
            final int nn1 = n1 % 1000000;
            final int nn2 = n2 % 1000000;
            return nn1 == nn2;
        }
        return true;
    }
    
    @Override
    public int extractHashCode(final Date value) {
        return Long.valueOf(value.getTime() / 1000L).hashCode();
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
        if (Timestamp.class.isAssignableFrom(type)) {
            return (value instanceof Timestamp) ? value : new Timestamp(value.getTime());
        }
        if (Date.class.isAssignableFrom(type)) {
            return value;
        }
        if (LocalDateTime.class.isAssignableFrom(type)) {
            final Instant instant = value.toInstant();
            return LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        }
        if (Calendar.class.isAssignableFrom(type)) {
            final GregorianCalendar cal = new GregorianCalendar();
            cal.setTimeInMillis(value.getTime());
            return cal;
        }
        if (Long.class.isAssignableFrom(type)) {
            return value.getTime();
        }
        if (java.sql.Date.class.isAssignableFrom(type)) {
            return (value instanceof java.sql.Date) ? value : new java.sql.Date(value.getTime());
        }
        if (Time.class.isAssignableFrom(type)) {
            return (value instanceof Time) ? value : new Time(value.getTime() % 86400000L);
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Date wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Timestamp) {
            return (Timestamp)value;
        }
        if (value instanceof Date) {
            return new Timestamp(((Date)value).getTime());
        }
        if (value instanceof LocalDateTime) {
            return Timestamp.valueOf((LocalDateTime)value);
        }
        if (value instanceof Long) {
            return new Timestamp((long)value);
        }
        if (value instanceof Calendar) {
            return new Timestamp(((Calendar)value).getTimeInMillis());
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
    public String toString(final Date value) {
        return JdbcTimestampJavaType.LITERAL_FORMATTER.format(value.toInstant());
    }
    
    @Override
    public Date fromString(final CharSequence string) {
        try {
            final TemporalAccessor accessor = JdbcTimestampJavaType.LITERAL_FORMATTER.parse(string);
            final Timestamp timestamp = new Timestamp(accessor.getLong(ChronoField.INSTANT_SECONDS) * 1000L);
            timestamp.setNanos(accessor.get(ChronoField.NANO_OF_SECOND));
            return timestamp;
        }
        catch (final DateTimeParseException pe) {
            throw new HibernateException("could not parse timestamp string " + string, (Throwable)pe);
        }
    }
    
    @Override
    public void appendEncodedString(final SqlAppender sb, final Date value) {
        JdbcTimestampJavaType.ENCODED_FORMATTER.formatTo(value.toInstant(), sb);
    }
    
    @Override
    public Date fromEncodedString(final CharSequence charSequence, final int start, final int end) {
        try {
            final TemporalAccessor accessor = JdbcTimestampJavaType.ENCODED_FORMATTER.parse(CharSequenceHelper.subSequence(charSequence, start, end));
            Timestamp timestamp;
            if (accessor.isSupported(ChronoField.INSTANT_SECONDS)) {
                timestamp = new Timestamp(accessor.getLong(ChronoField.INSTANT_SECONDS) * 1000L);
                timestamp.setNanos(accessor.get(ChronoField.NANO_OF_SECOND));
            }
            else {
                timestamp = Timestamp.valueOf(LocalDateTime.from(accessor));
            }
            return timestamp;
        }
        catch (final DateTimeParseException pe) {
            throw new HibernateException("could not parse timestamp string " + charSequence, (Throwable)pe);
        }
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getJdbcType(93);
    }
    
    @Override
    protected <X> TemporalJavaType<X> forTimestampPrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)this;
    }
    
    @Override
    protected <X> TemporalJavaType<X> forDatePrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)JdbcDateJavaType.INSTANCE;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultTimestampPrecision();
    }
    
    @Override
    public Date next(final Date current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return this.seed(length, precision, scale, session);
    }
    
    @Override
    public Date seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return Timestamp.from(ClockHelper.forPrecision(precision, session).instant());
    }
    
    static {
        INSTANCE = new JdbcTimestampJavaType();
        LITERAL_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSSSSS").withZone(ZoneId.from(ZoneOffset.UTC));
        ENCODED_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME.withZone(ZoneId.from(ZoneOffset.UTC));
    }
    
    public static class TimestampMutabilityPlan extends MutableMutabilityPlan<Date>
    {
        public static final TimestampMutabilityPlan INSTANCE;
        
        public Date deepCopyNotNull(final Date value) {
            if (value instanceof Timestamp) {
                final Timestamp orig = (Timestamp)value;
                final Timestamp copy = new Timestamp(orig.getTime());
                copy.setNanos(orig.getNanos());
                return copy;
            }
            return new Timestamp(value.getTime());
        }
        
        static {
            INSTANCE = new TimestampMutabilityPlan();
        }
    }
}
