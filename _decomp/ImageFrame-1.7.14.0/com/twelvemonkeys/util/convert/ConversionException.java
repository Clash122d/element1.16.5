// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

public class ConversionException extends IllegalArgumentException
{
    public ConversionException(final String s) {
        super(s);
    }
    
    public ConversionException(final Throwable cause) {
        super((cause != null) ? cause.getMessage() : null, cause);
    }
    
    public ConversionException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
