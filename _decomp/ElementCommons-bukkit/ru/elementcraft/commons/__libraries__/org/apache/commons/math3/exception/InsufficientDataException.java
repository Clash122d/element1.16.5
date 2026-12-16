// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.LocalizedFormats;

public class InsufficientDataException extends MathIllegalArgumentException
{
    private static final long serialVersionUID = -2629324471511903359L;
    
    public InsufficientDataException() {
        this(LocalizedFormats.INSUFFICIENT_DATA, new Object[0]);
    }
    
    public InsufficientDataException(final Localizable pattern, final Object... arguments) {
        super(pattern, arguments);
    }
}
