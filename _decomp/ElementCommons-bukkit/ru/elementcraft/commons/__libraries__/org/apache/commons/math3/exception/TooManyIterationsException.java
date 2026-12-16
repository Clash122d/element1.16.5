// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.LocalizedFormats;

public class TooManyIterationsException extends MaxCountExceededException
{
    private static final long serialVersionUID = 20121211L;
    
    public TooManyIterationsException(final Number max) {
        super(max);
        this.getContext().addMessage(LocalizedFormats.ITERATIONS, new Object[0]);
    }
}
