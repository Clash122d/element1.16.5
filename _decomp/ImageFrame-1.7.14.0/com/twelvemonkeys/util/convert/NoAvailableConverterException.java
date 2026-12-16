// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

public class NoAvailableConverterException extends ConversionException
{
    public NoAvailableConverterException() {
        super("Cannot convert, no converter available for given type");
    }
    
    public NoAvailableConverterException(final String s) {
        super(s);
    }
}
