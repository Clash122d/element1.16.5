// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.Comparator;
import java.time.ZoneOffset;

public class ZoneOffsetJavaType extends AbstractClassJavaType<ZoneOffset>
{
    public static final ZoneOffsetJavaType INSTANCE;
    
    public ZoneOffsetJavaType() {
        super(ZoneOffset.class, ImmutableMutabilityPlan.instance(), ZoneOffsetComparator.INSTANCE);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final ZoneOffset value) {
        return value.getId();
    }
    
    @Override
    public ZoneOffset fromString(final CharSequence string) {
        return ZoneOffset.of(string.toString());
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return StringJavaType.INSTANCE.getRecommendedJdbcType(context);
    }
    
    @Override
    public <X> X unwrap(final ZoneOffset value, final Class<X> type, final WrapperOptions wrapperOptions) {
        if (value == null) {
            return null;
        }
        if (ZoneOffset.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)this.toString(value);
        }
        if (Integer.class.isAssignableFrom(type)) {
            return (X)Integer.valueOf(value.getTotalSeconds());
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> ZoneOffset wrap(final X value, final WrapperOptions wrapperOptions) {
        if (value == null) {
            return null;
        }
        if (value instanceof ZoneOffset) {
            return (ZoneOffset)value;
        }
        if (value instanceof CharSequence) {
            return this.fromString((CharSequence)value);
        }
        if (value instanceof Integer) {
            return ZoneOffset.ofTotalSeconds((int)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return 6L;
    }
    
    static {
        INSTANCE = new ZoneOffsetJavaType();
    }
    
    public static class ZoneOffsetComparator implements Comparator<ZoneOffset>
    {
        public static final ZoneOffsetComparator INSTANCE;
        
        @Override
        public int compare(final ZoneOffset o1, final ZoneOffset o2) {
            return o1.getId().compareTo(o2.getId());
        }
        
        static {
            INSTANCE = new ZoneOffsetComparator();
        }
    }
}
