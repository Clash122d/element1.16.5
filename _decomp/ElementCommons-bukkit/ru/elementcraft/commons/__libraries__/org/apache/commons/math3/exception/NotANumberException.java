// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.LocalizedFormats;

public class NotANumberException extends MathIllegalNumberException
{
    private static final long serialVersionUID = 20120906L;
    
    public NotANumberException() {
        super(LocalizedFormats.NAN_NOT_ALLOWED, Double.NaN, new Object[0]);
    }
}
