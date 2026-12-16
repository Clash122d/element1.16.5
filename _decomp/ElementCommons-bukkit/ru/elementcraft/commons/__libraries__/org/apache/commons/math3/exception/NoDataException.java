// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.LocalizedFormats;

public class NoDataException extends MathIllegalArgumentException
{
    private static final long serialVersionUID = -3629324471511904459L;
    
    public NoDataException() {
        this(LocalizedFormats.NO_DATA);
    }
    
    public NoDataException(final Localizable specific) {
        super(specific, new Object[0]);
    }
}
