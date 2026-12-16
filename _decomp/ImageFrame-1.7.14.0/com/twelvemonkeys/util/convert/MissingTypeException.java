// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

public class MissingTypeException extends ConversionException
{
    public MissingTypeException() {
        super("Cannot convert, missing type");
    }
    
    public MissingTypeException(final String s) {
        super(s);
    }
}
