// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.time.ZonedDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.GregorianCalendar;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.compare.CalendarComparator;
import java.util.Calendar;

public class CalendarJavaType extends AbstractTemporalJavaType<Calendar> implements VersionJavaType<Calendar>
{
    public static final CalendarJavaType INSTANCE;
    
    protected CalendarJavaType() {
        super(Calendar.class, CalendarMutabilityPlan.INSTANCE, CalendarComparator.INSTANCE);
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.TIMESTAMP;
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
        return (TemporalJavaType<X>)CalendarDateJavaType.INSTANCE;
    }
    
    @Override
    protected <X> TemporalJavaType<X> forTimePrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)CalendarTimeJavaType.INSTANCE;
    }
    
    @Override
    public String toString(final Calendar value) {
        return DateJavaType.INSTANCE.toString(value.getTime());
    }
    
    @Override
    public Calendar fromString(final CharSequence string) {
        final Calendar result = new GregorianCalendar();
        result.setTime(DateJavaType.INSTANCE.fromString(string.toString()));
        return result;
    }
    
    @Override
    public boolean areEqual(final Calendar one, final Calendar another) {
        return one == another || (one != null && another != null && one.get(14) == another.get(14) && one.get(13) == another.get(13) && one.get(12) == another.get(12) && one.get(11) == another.get(11) && one.get(5) == another.get(5) && one.get(2) == another.get(2) && one.get(1) == another.get(1));
    }
    
    @Override
    public int extractHashCode(final Calendar value) {
        int hashCode = 1;
        hashCode = 31 * hashCode + value.get(14);
        hashCode = 31 * hashCode + value.get(13);
        hashCode = 31 * hashCode + value.get(12);
        hashCode = 31 * hashCode + value.get(11);
        hashCode = 31 * hashCode + value.get(5);
        hashCode = 31 * hashCode + value.get(2);
        hashCode = 31 * hashCode + value.get(1);
        return hashCode;
    }
    
    @Override
    public <X> X unwrap(final Calendar value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Calendar.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (Date.class.isAssignableFrom(type)) {
            return (X)new Date(value.getTimeInMillis());
        }
        if (Time.class.isAssignableFrom(type)) {
            return (X)new Time(value.getTimeInMillis() % 86400000L);
        }
        if (Timestamp.class.isAssignableFrom(type)) {
            return (X)new Timestamp(value.getTimeInMillis());
        }
        if (java.util.Date.class.isAssignableFrom(type)) {
            return (X)new java.util.Date(value.getTimeInMillis());
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Calendar wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Calendar) {
            return (Calendar)value;
        }
        if (!(value instanceof java.util.Date)) {
            throw this.unknownWrap(value.getClass());
        }
        final Calendar cal = new GregorianCalendar();
        cal.setTime((java.util.Date)value);
        return cal;
    }
    
    @Override
    public boolean isWider(final JavaType<?> javaType) {
        final String typeName = javaType.getTypeName();
        switch (typeName) {
            case "java.util.Date":
            case "java.sql.Date":
            case "java.sql.Timestamp": {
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
    
    @Override
    public Calendar next(final Calendar current, final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return this.seed(length, precision, scale, session);
    }
    
    @Override
    public Calendar seed(final Long length, final Integer precision, final Integer scale, final SharedSessionContractImplementor session) {
        return GregorianCalendar.from(ZonedDateTime.now(ClockHelper.forPrecision(precision, session, 3)));
    }
    
    static {
        INSTANCE = new CalendarJavaType();
    }
    
    public static class CalendarMutabilityPlan extends MutableMutabilityPlan<Calendar>
    {
        public static final CalendarMutabilityPlan INSTANCE;
        
        public Calendar deepCopyNotNull(final Calendar value) {
            return (Calendar)value.clone();
        }
        
        static {
            INSTANCE = new CalendarMutabilityPlan();
        }
    }
}
