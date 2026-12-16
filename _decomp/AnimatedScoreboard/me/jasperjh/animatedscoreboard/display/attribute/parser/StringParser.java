// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display.attribute.parser;

import java.util.Iterator;
import java.util.HashMap;
import java.util.logging.Level;
import org.bukkit.plugin.java.JavaPlugin;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import java.util.Map;

public class StringParser
{
    private static final Map<Class<?>, DefaultParser<?>> DEFAULT_PRIMITIVE_PARSERS;
    private static final Map<Class<?>, Class<?>> WRAPPER_TO_PRIMITIVE;
    
    public static <T> T parse(final String value, Class<?> type) {
        if (!type.isPrimitive() && StringParser.WRAPPER_TO_PRIMITIVE.containsKey(type)) {
            type = StringParser.WRAPPER_TO_PRIMITIVE.get(type);
        }
        if (value.trim().equalsIgnoreCase("null") || type == null) {
            return null;
        }
        Object result = null;
        try {
            if (StringParser.DEFAULT_PRIMITIVE_PARSERS.containsKey(type)) {
                result = StringParser.DEFAULT_PRIMITIVE_PARSERS.get(type).parse(value);
            }
        }
        catch (final Exception exception) {
            if (StringParser.DEFAULT_PRIMITIVE_PARSERS.containsKey(type)) {
                result = StringParser.DEFAULT_PRIMITIVE_PARSERS.get(type).parse("0");
            }
            ((AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class)).getLogger().log(Level.SEVERE, "Couldn't parse " + value + " to " + type.getName() + " refering to default 0.");
            exception.printStackTrace();
        }
        return (T)result;
    }
    
    public static DefaultParser<?> getParser(Class<?> type) {
        DefaultParser<?> parser = null;
        if (!type.isPrimitive() && StringParser.WRAPPER_TO_PRIMITIVE.containsKey(type)) {
            type = StringParser.WRAPPER_TO_PRIMITIVE.get(type);
        }
        if (type == null) {
            return null;
        }
        if (StringParser.DEFAULT_PRIMITIVE_PARSERS.containsKey(type)) {
            parser = StringParser.DEFAULT_PRIMITIVE_PARSERS.get(type);
        }
        return parser;
    }
    
    static {
        DEFAULT_PRIMITIVE_PARSERS = new HashMap<Class<?>, DefaultParser<?>>();
        (WRAPPER_TO_PRIMITIVE = new HashMap<Class<?>, Class<?>>()).put(Boolean.class, Boolean.TYPE);
        StringParser.WRAPPER_TO_PRIMITIVE.put(Byte.class, Byte.TYPE);
        StringParser.WRAPPER_TO_PRIMITIVE.put(Short.class, Short.TYPE);
        StringParser.WRAPPER_TO_PRIMITIVE.put(Integer.class, Integer.TYPE);
        StringParser.WRAPPER_TO_PRIMITIVE.put(Long.class, Long.TYPE);
        StringParser.WRAPPER_TO_PRIMITIVE.put(Float.class, Float.TYPE);
        StringParser.WRAPPER_TO_PRIMITIVE.put(Double.class, Double.TYPE);
        for (final DefaultParser<?> typeParser : PrimitiveParser.getPARSERS()) {
            final Class<?> type = typeParser.getParsedType();
            if (StringParser.WRAPPER_TO_PRIMITIVE.containsKey(type)) {
                StringParser.DEFAULT_PRIMITIVE_PARSERS.put(StringParser.WRAPPER_TO_PRIMITIVE.get(type), typeParser);
            }
            else {
                StringParser.DEFAULT_PRIMITIVE_PARSERS.put(type, typeParser);
            }
        }
    }
}
