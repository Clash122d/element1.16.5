// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.genetics;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;

public class InvalidRepresentationException extends MathIllegalArgumentException
{
    private static final long serialVersionUID = 1L;
    
    public InvalidRepresentationException(final Localizable pattern, final Object... args) {
        super(pattern, args);
    }
}
