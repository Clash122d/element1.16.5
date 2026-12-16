// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.LocalizedFormats;

public class ZeroException extends MathIllegalNumberException
{
    private static final long serialVersionUID = -1960874856936000015L;
    
    public ZeroException() {
        this(LocalizedFormats.ZERO_NOT_ALLOWED, new Object[0]);
    }
    
    public ZeroException(final Localizable specific, final Object... arguments) {
        super(specific, ZeroException.INTEGER_ZERO, arguments);
    }
}
