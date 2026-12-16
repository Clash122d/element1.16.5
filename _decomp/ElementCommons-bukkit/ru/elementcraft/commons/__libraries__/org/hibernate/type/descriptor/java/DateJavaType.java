// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.GregorianCalendar;
import java.sql.Timestamp;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Calendar;
import java.time.format.DateTimeParseException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.util.Date;

public class DateJavaType extends AbstractTemporalJavaType<Date> implements VersionJavaType<Date>
{
    public static final DateJavaType INSTANCE;
    
    public DateJavaType() {
        super(Date.class, DateMutabilityPlan.INSTANCE);
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.TIMESTAMP;
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultTimestampPrecision();
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getJdbcType(93);
    }
    
    @Override
    protected <X> TemporalJavaType<X> forDatePrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)JdbcDateJavaType.INSTANCE;
    }
    
    @Override
    protected <X> TemporalJavaType<X> forTimestampPrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)JdbcTimestampJavaType.INSTANCE;
    }
    
    @Override
    protected <X> TemporalJavaType<X> forTimePrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)JdbcTimeJavaType.INSTANCE;
    }
    
    @Override
    public String toString(final Date value) {
        return JdbcTimestampJavaType.LITERAL_FORMATTER.format(value.toInstant());
    }
    
    @Override
    public Date fromString(final CharSequence string) {
        try {
            final TemporalAccessor accessor = JdbcTimestampJavaType.LITERAL_FORMATTER.parse(string);
            return new Date(accessor.getLong(ChronoField.INSTANT_SECONDS) * 1000L + accessor.get(ChronoField.NANO_OF_SECOND) / 1000000);
        }
        catch (final DateTimeParseException pe) {
            throw new HibernateException("could not parse timestamp string" + string, (Throwable)pe);
        }
    }
    
    @Override
    public boolean areEqual(final Date one, final Date another) {
        return one == another || (one != null && another != null && one.getTime() == another.getTime());
    }
    
    @Override
    public int extractHashCode(final Date value) {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(value);
        return CalendarJavaType.INSTANCE.extractHashCode(calendar);
    }
    
    @Override
    public <X> X unwrap(final Date value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (java.sql.Date.class.isAssignableFrom(type)) {
            final java.sql.Date rtn = (java.sql.Date)((value instanceof java.sql.Date) ? value : new java.sql.Date(value.getTime()));
            return (X)rtn;
        }
        if (Time.class.isAssignableFrom(type)) {
            final Time rtn2 = (Time)((value instanceof Time) ? value : new Time(value.getTime() % 86400000L));
            return (X)rtn2;
        }
        if (Timestamp.class.isAssignableFrom(type)) {
            final Timestamp rtn3 = (Timestamp)((value instanceof Timestamp) ? value : new Timestamp(value.getTime()));
            return (X)rtn3;
        }
        if (Date.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (Calendar.class.isAssignableFrom(type)) {
            final GregorianCalendar cal = new GregorianCalendar();
            cal.setTimeInMillis(value.getTime());
            return (X)cal;
        }
        if (Long.class.isAssignableFrom(type)) {
            return (X)Long.valueOf(value.getTime());
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Date wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Date) {
            return (Date)value;
        }
        if (value instanceof Long) {
            return new Date((long)value);
        }
        if (value instanceof Calendar) {
            return new Date(((Calendar)value).getTimeInMillis());
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public boolean isWider(final JavaType<?> javaType) {
        final String typeName = javaType.getTypeName();
        switch (typeName) {
            case "java.sql.Date":
            case "java.sql.Timestamp":
            case "java.util.Calendar": {
                return true;
            }
            default: {
                return false;
            }
        }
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
        INSTANCE = new DateJavaType();
    }
    
    public static class DateMutabilityPlan extends MutableMutabilityPlan<Date>
    {
        public static final DateMutabilityPlan INSTANCE;
        
        public Date deepCopyNotNull(final Date value) {
            return new Date(value.getTime());
        }
        
        static {
            INSTANCE = new DateMutabilityPlan();
        }
    }
}
