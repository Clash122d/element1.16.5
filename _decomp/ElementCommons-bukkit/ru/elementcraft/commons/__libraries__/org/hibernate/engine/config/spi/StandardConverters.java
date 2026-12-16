// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi;

public class StandardConverters
{
    public static final ConfigurationService.Converter<Boolean> BOOLEAN;
    public static final ConfigurationService.Converter<String> STRING;
    public static final ConfigurationService.Converter<Integer> INTEGER;
    
    public static Boolean asBoolean(final Object value) {
        return (Boolean)((value instanceof Boolean) ? value : Boolean.parseBoolean(value.toString()));
    }
    
    public static String asString(final Object value) {
        return value.toString();
    }
    
    public static Integer asInteger(final Object value) {
        if (value instanceof Number) {
            return ((Number)value).intValue();
        }
        return Integer.parseInt(value.toString());
    }
    
    private StandardConverters() {
    }
    
    static {
        BOOLEAN = StandardConverters::asBoolean;
        STRING = StandardConverters::asString;
        INTEGER = StandardConverters::asInteger;
    }
}
