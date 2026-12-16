// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display.attribute.parser;

import java.util.ArrayList;
import java.util.List;

public class PrimitiveParser
{
    private static final List<DefaultParser<?>> PARSERS;
    private static final String MESSAGE = "%s is not parsable to a %s!";
    
    public static List<DefaultParser<?>> getPARSERS() {
        return PrimitiveParser.PARSERS;
    }
    
    static {
        PARSERS = new ArrayList<DefaultParser<?>>();
        for (final Class<?> c : PrimitiveParser.class.getDeclaredClasses()) {
            if (DefaultParser.class.isAssignableFrom(c)) {
                try {
                    final DefaultParser<?> instance = (DefaultParser<?>)c.newInstance();
                    PrimitiveParser.PARSERS.add(instance);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    static class BooleanTypeParser implements DefaultParser<Boolean>
    {
        @Override
        public Boolean parse(final String bool) {
            final String value = bool.trim().toLowerCase();
            if (value.equalsIgnoreCase("true")) {
                return Boolean.TRUE;
            }
            if (value.equalsIgnoreCase("false")) {
                return Boolean.FALSE;
            }
            throw new IllegalArgumentException(String.format("%s is not parsable to a %s!", bool, "boolean"));
        }
        
        @Override
        public Class<Boolean> getParsedType() {
            return Boolean.class;
        }
    }
    
    static class ByteTypeParser implements DefaultParser<Byte>
    {
        @Override
        public Byte parse(final String value) {
            return Byte.valueOf(value.trim());
        }
        
        @Override
        public Class<Byte> getParsedType() {
            return Byte.class;
        }
    }
    
    static class IntegerTypeParser implements DefaultParser<Integer>
    {
        @Override
        public Integer parse(final String value) {
            return Integer.valueOf(value.trim());
        }
        
        @Override
        public Class<Integer> getParsedType() {
            return Integer.class;
        }
    }
    
    static class LongTypeParser implements DefaultParser<Long>
    {
        @Override
        public Long parse(final String value) {
            return Long.valueOf(value.trim());
        }
        
        @Override
        public Class<Long> getParsedType() {
            return Long.class;
        }
    }
    
    static class ShortTypeParser implements DefaultParser<Short>
    {
        @Override
        public Short parse(final String value) {
            return Short.valueOf(value.trim());
        }
        
        @Override
        public Class<Short> getParsedType() {
            return Short.class;
        }
    }
    
    static class FloatTypeParser implements DefaultParser<Float>
    {
        @Override
        public Float parse(final String value) {
            return Float.valueOf(value);
        }
        
        @Override
        public Class<Float> getParsedType() {
            return Float.class;
        }
    }
    
    static class DoubleTypeParser implements DefaultParser<Double>
    {
        @Override
        public Double parse(final String value) {
            return Double.valueOf(value);
        }
        
        @Override
        public Class<Double> getParsedType() {
            return Double.class;
        }
    }
    
    static class StringTypeParser implements DefaultParser<String>
    {
        @Override
        public String parse(final String value) {
            return value;
        }
        
        @Override
        public Class<String> getParsedType() {
            return String.class;
        }
    }
}
