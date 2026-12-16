// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;

public class MathIllegalNumberException extends MathIllegalArgumentException
{
    protected static final Integer INTEGER_ZERO;
    private static final long serialVersionUID = -7447085893598031110L;
    private final Number argument;
    
    protected MathIllegalNumberException(final Localizable localizable, final Number argument, final Object... array) {
        super(localizable, new Object[] { argument, array });
        this.argument = argument;
    }
    
    public Number getArgument() {
        return this.argument;
    }
    
    static {
        INTEGER_ZERO = 0;
    }
}
