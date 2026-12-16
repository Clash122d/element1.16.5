// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.wrapper;

import java.util.function.UnaryOperator;

public enum Casing
{
    camelCase(s -> {
        if (s.length() < 2) {
            return s.toLowerCase();
        }
        else {
            return Character.toLowerCase(s.charAt(0)) + s.substring(1);
        }
    }), 
    snake_case(s -> {
        final StringBuilder result = new StringBuilder();
        result.append(Character.toLowerCase(s.charAt(0)));
        for (int i = 1; i < s.length(); ++i) {
            final char currentChar = s.charAt(i);
            if (Character.isUpperCase(currentChar)) {
                result.append('_').append(Character.toLowerCase(currentChar));
            }
            else {
                result.append(currentChar);
            }
        }
        return result.toString();
    }), 
    PascalCase(s -> {
        if (s.length() < 2) {
            return s.toUpperCase();
        }
        else {
            return Character.toUpperCase(s.charAt(0)) + s.substring(1);
        }
    }), 
    lowercase(String::toLowerCase), 
    UPPERCASE(String::toUpperCase);
    
    private UnaryOperator<String> convert;
    
    private Casing(final UnaryOperator<String> function) {
        this.convert = function;
    }
    
    public String convertString(final String str) {
        return this.convert.apply(str);
    }
}
