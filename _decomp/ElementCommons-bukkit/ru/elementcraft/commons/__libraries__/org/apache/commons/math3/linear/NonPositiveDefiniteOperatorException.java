// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.linear;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.LocalizedFormats;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;

public class NonPositiveDefiniteOperatorException extends MathIllegalArgumentException
{
    private static final long serialVersionUID = 917034489420549847L;
    
    public NonPositiveDefiniteOperatorException() {
        super(LocalizedFormats.NON_POSITIVE_DEFINITE_OPERATOR, new Object[0]);
    }
}
