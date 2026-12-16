// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.typeconverter;

import ru.elementcraft.commons.__libraries__.jodd.exception.UncheckedException;

public class TypeConversionException extends UncheckedException
{
    public TypeConversionException(final Throwable t) {
        super(t);
    }
    
    public TypeConversionException(final String message) {
        super(message);
    }
    
    public TypeConversionException(final String message, final Throwable t) {
        super(message, t);
    }
    
    public TypeConversionException(final Object value) {
        this("Conversion failed: " + value);
    }
    
    public TypeConversionException(final Object value, final Throwable t) {
        this("Conversion failed: " + value, t);
    }
}
