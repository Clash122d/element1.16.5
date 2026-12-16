// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

import java.util.function.Function;

public enum TypeProperty
{
    STRING((Function<String, ?>)String::toString), 
    BOOLEAN((Function<String, ?>)Boolean::parseBoolean), 
    INT((Function<String, ?>)Integer::parseInt), 
    DOUBLE((Function<String, ?>)Double::parseDouble), 
    FLOAT((Function<String, ?>)Float::parseFloat), 
    SHORT((Function<String, ?>)Short::parseShort), 
    LONG((Function<String, ?>)Long::parseLong);
    
    private final Function<String, ?> function;
    
    private TypeProperty(final Function<String, ?> function) {
        this.function = function;
    }
    
    public Function<String, ?> getFunction() {
        return this.function;
    }
    
    public static TypeProperty forType(final Class<?> primitiveType) {
        if (primitiveType == String.class) {
            return TypeProperty.STRING;
        }
        if (primitiveType == Boolean.TYPE) {
            return TypeProperty.BOOLEAN;
        }
        if (primitiveType == Integer.TYPE) {
            return TypeProperty.INT;
        }
        if (primitiveType == Double.TYPE) {
            return TypeProperty.DOUBLE;
        }
        if (primitiveType == Float.TYPE) {
            return TypeProperty.FLOAT;
        }
        if (primitiveType == Short.TYPE) {
            return TypeProperty.SHORT;
        }
        if (primitiveType == Long.TYPE) {
            return TypeProperty.LONG;
        }
        return null;
    }
}
