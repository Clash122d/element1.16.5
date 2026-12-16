// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

public class TypeMismathException extends ConversionException
{
    public TypeMismathException(final Class clazz) {
        super("Wrong type for conversion: " + clazz.getName());
    }
}
