// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.time.format.DateTimeFormatter;
import java.time.Year;

public class YearJavaType extends AbstractClassJavaType<Year>
{
    private static final DateTimeFormatter FORMATTER;
    public static final YearJavaType INSTANCE;
    
    public YearJavaType() {
        super(Year.class);
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return context.getJdbcType(4);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final Year value) {
        return (value == null) ? null : value.format(YearJavaType.FORMATTER);
    }
    
    @Override
    public Year fromString(final CharSequence string) {
        return (string == null) ? null : Year.parse(string, YearJavaType.FORMATTER);
    }
    
    @Override
    public <X> X unwrap(final Year value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (type.isInstance(value)) {
            return (X)value;
        }
        if (Integer.class.isAssignableFrom(type)) {
            return (X)Integer.valueOf(value.getValue());
        }
        if (Long.class.isAssignableFrom(type)) {
            return (X)Long.valueOf(value.getValue());
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)this.toString(value);
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Year wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Year) {
            return (Year)value;
        }
        if (value instanceof Number) {
            return Year.of(((Number)value).intValue());
        }
        if (value instanceof String) {
            return this.fromString((CharSequence)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        FORMATTER = DateTimeFormatter.ofPattern("yyyy");
        INSTANCE = new YearJavaType();
    }
}
