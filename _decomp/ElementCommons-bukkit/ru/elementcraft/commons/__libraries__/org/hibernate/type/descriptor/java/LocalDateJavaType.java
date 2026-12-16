// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.LocalDateTime;
import java.util.GregorianCalendar;
import java.util.Calendar;
import java.time.ZoneId;
import java.sql.Timestamp;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import java.time.LocalDate;

public class LocalDateJavaType extends AbstractTemporalJavaType<LocalDate>
{
    public static final LocalDateJavaType INSTANCE;
    
    public LocalDateJavaType() {
        super(LocalDate.class, ImmutableMutabilityPlan.instance());
    }
    
    @Override
    public TemporalType getPrecision() {
        return TemporalType.DATE;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        if (context.isPreferJavaTimeJdbcTypesEnabled()) {
            return context.getJdbcType(3010);
        }
        return context.getJdbcType(91);
    }
    
    @Override
    protected <X> TemporalJavaType<X> forDatePrecision(final TypeConfiguration typeConfiguration) {
        return (TemporalJavaType<X>)this;
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final LocalDate value) {
        return DateTimeFormatter.ISO_LOCAL_DATE.format(value);
    }
    
    @Override
    public LocalDate fromString(final CharSequence string) {
        return LocalDate.from(DateTimeFormatter.ISO_LOCAL_DATE.parse(string));
    }
    
    @Override
    public <X> X unwrap(final LocalDate value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (LocalDate.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (Date.class.isAssignableFrom(type)) {
            return (X)Date.valueOf(value);
        }
        final LocalDateTime localDateTime = value.atStartOfDay();
        if (Timestamp.class.isAssignableFrom(type)) {
            return (X)Timestamp.valueOf(localDateTime);
        }
        final ZonedDateTime zonedDateTime = localDateTime.atZone(ZoneId.systemDefault());
        if (Calendar.class.isAssignableFrom(type)) {
            return (X)GregorianCalendar.from(zonedDateTime);
        }
        final Instant instant = zonedDateTime.toInstant();
        if (java.util.Date.class.equals(type)) {
            return (X)java.util.Date.from(instant);
        }
        if (Long.class.isAssignableFrom(type)) {
            return (X)Long.valueOf(instant.toEpochMilli());
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> LocalDate wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof LocalDate) {
            return (LocalDate)value;
        }
        if (value instanceof Timestamp) {
            final Timestamp ts = (Timestamp)value;
            return ts.toLocalDateTime().toLocalDate();
        }
        if (value instanceof Long) {
            final Instant instant = Instant.ofEpochMilli((long)value);
            return LocalDateTime.ofInstant(instant, ZoneId.systemDefault()).toLocalDate();
        }
        if (value instanceof Calendar) {
            final Calendar calendar = (Calendar)value;
            return LocalDateTime.ofInstant(calendar.toInstant(), calendar.getTimeZone().toZoneId()).toLocalDate();
        }
        if (!(value instanceof java.util.Date)) {
            throw this.unknownWrap(value.getClass());
        }
        if (value instanceof Date) {
            return ((Date)value).toLocalDate();
        }
        return Instant.ofEpochMilli(((java.util.Date)value).getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
    }
    
    @Override
    public boolean isWider(final JavaType<?> javaType) {
        final String typeName = javaType.getTypeName();
        switch (typeName) {
            case "java.sql.Date": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    static {
        INSTANCE = new LocalDateJavaType();
    }
}
