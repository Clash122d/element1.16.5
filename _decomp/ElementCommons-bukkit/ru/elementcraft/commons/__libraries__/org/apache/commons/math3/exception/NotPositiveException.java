// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;

public class NotPositiveException extends NumberIsTooSmallException
{
    private static final long serialVersionUID = -2250556892093726375L;
    
    public NotPositiveException(final Number value) {
        super(value, NotPositiveException.INTEGER_ZERO, true);
    }
    
    public NotPositiveException(final Localizable specific, final Number value) {
        super(specific, value, NotPositiveException.INTEGER_ZERO, true);
    }
}
