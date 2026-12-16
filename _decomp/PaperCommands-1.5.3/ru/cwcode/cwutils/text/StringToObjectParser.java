// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.text;

import java.util.HashMap;
import java.util.function.Function;
import java.util.Map;

public class StringToObjectParser
{
    static Map<Class<?>, Function<String, Object>> parsers;
    
    public static <T> void registerType(final Class<T> clazz, final Function<String, T> parser) {
        StringToObjectParser.parsers.put(clazz, (Function<String, Object>)parser);
    }
    
    public static <T> T parse(final String input, final Class<T> clazz) {
        final Function<String, Object> function = StringToObjectParser.parsers.get(clazz);
        if (function == null) {
            return null;
        }
        return (T)function.apply(input);
    }
    
    static {
        StringToObjectParser.parsers = new HashMap<Class<?>, Function<String, Object>>();
        registerType(String.class, s -> s);
        registerType(Integer.TYPE, Integer::parseInt);
        registerType(Integer.class, Integer::parseInt);
        registerType(Long.TYPE, Long::parseLong);
        registerType(Long.class, Long::parseLong);
        registerType(Float.TYPE, Float::parseFloat);
        registerType(Float.class, Float::parseFloat);
        registerType(Double.TYPE, Double::parseDouble);
        registerType(Double.class, Double::parseDouble);
        registerType(Boolean.TYPE, Boolean::parseBoolean);
        registerType(Boolean.class, Boolean::parseBoolean);
    }
}
