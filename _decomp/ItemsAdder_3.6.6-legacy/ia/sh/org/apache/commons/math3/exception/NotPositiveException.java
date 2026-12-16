// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;

public class NotPositiveException extends NumberIsTooSmallException
{
    private static final long serialVersionUID = -2250556892093726375L;
    
    public NotPositiveException(final Number n) {
        super(n, NotPositiveException.INTEGER_ZERO, true);
    }
    
    public NotPositiveException(final Localizable localizable, final Number n) {
        super(localizable, n, NotPositiveException.INTEGER_ZERO, true);
    }
}
