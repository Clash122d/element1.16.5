// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.math.BigDecimal;
import java.time.Duration;

public class DurationJavaType extends AbstractClassJavaType<Duration>
{
    public static final DurationJavaType INSTANCE;
    private static final BigDecimal BILLION;
    
    public DurationJavaType() {
        super(Duration.class, ImmutableMutabilityPlan.instance());
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getTypeConfiguration().getJdbcTypeRegistry().getDescriptor(context.getPreferredSqlTypeCodeForDuration());
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Duration value) {
        if (value == null) {
            return null;
        }
        final String seconds = String.valueOf(value.getSeconds());
        final String nanos = String.valueOf(value.getNano());
        final String zeros = StringHelper.repeat('0', 9 - nanos.length());
        return seconds + zeros + nanos;
    }
    
    @Override
    public Duration fromString(final CharSequence string) {
        if (string == null) {
            return null;
        }
        final int cutoff = string.length() - 9;
        return Duration.ofSeconds(Long.parseLong(string.subSequence(0, cutoff).toString()), Long.parseLong(string.subSequence(cutoff, string.length()).toString()));
    }
    
    @Override
    public <X> X unwrap(final Duration duration, final Class<X> type, final WrapperOptions options) {
        if (duration == null) {
            return null;
        }
        if (Duration.class.isAssignableFrom(type)) {
            return (X)duration;
        }
        if (BigDecimal.class.isAssignableFrom(type)) {
            return (X)new BigDecimal(duration.getSeconds()).movePointRight(9).add(new BigDecimal(duration.getNano()));
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)duration.toString();
        }
        if (Long.class.isAssignableFrom(type)) {
            return (X)Long.valueOf(duration.toNanos());
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Duration wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Duration) {
            return (Duration)value;
        }
        if (value instanceof BigDecimal) {
            final BigDecimal decimal = (BigDecimal)value;
            final BigDecimal[] secondsAndNanos = decimal.divideAndRemainder(DurationJavaType.BILLION);
            return Duration.ofSeconds(secondsAndNanos[0].longValueExact(), secondsAndNanos[1].intValue());
        }
        if (value instanceof Double) {
            return Duration.ofNanos(((Double)value).longValue());
        }
        if (value instanceof Long) {
            return Duration.ofNanos((long)value);
        }
        if (value instanceof String) {
            return Duration.parse((CharSequence)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public int getDefaultSqlPrecision(final Dialect dialect, final JdbcType jdbcType) {
        if (jdbcType.getDdlTypeCode() == 3100) {
            return 18;
        }
        return Math.min(21, dialect.getDefaultDecimalPrecision());
    }
    
    @Override
    public int getDefaultSqlScale(final Dialect dialect, final JdbcType jdbcType) {
        if (jdbcType.getDdlTypeCode() == 3100) {
            return dialect.getDefaultIntervalSecondScale();
        }
        return 0;
    }
    
    static {
        INSTANCE = new DurationJavaType();
        BILLION = BigDecimal.ONE.movePointRight(9);
    }
}
