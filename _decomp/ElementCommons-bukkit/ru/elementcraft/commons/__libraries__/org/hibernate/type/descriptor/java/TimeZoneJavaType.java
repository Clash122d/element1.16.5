// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Comparator;
import java.util.TimeZone;

public class TimeZoneJavaType extends AbstractClassJavaType<TimeZone>
{
    public static final TimeZoneJavaType INSTANCE;
    
    public TimeZoneJavaType() {
        super(TimeZone.class, ImmutableMutabilityPlan.instance(), TimeZoneComparator.INSTANCE);
    }
    
    @Override
    public boolean useObjectEqualsHashCode() {
        return true;
    }
    
    @Override
    public String toString(final TimeZone value) {
        return value.getID();
    }
    
    @Override
    public TimeZone fromString(final CharSequence string) {
        return TimeZone.getTimeZone(string.toString());
    }
    
    @Override
    public <X> X unwrap(final TimeZone value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (TimeZone.class.isAssignableFrom(type)) {
            return (X)value;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)this.toString(value);
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> TimeZone wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof TimeZone) {
            return (TimeZone)value;
        }
        if (value instanceof CharSequence) {
            return this.fromString((CharSequence)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        INSTANCE = new TimeZoneJavaType();
    }
    
    public static class TimeZoneComparator implements Comparator<TimeZone>
    {
        public static final TimeZoneComparator INSTANCE;
        
        @Override
        public int compare(final TimeZone o1, final TimeZone o2) {
            return o1.getID().compareTo(o2.getID());
        }
        
        static {
            INSTANCE = new TimeZoneComparator();
        }
    }
}
