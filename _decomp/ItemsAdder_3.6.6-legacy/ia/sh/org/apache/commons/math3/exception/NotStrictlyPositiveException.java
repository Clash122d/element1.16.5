// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;

public class NotStrictlyPositiveException extends NumberIsTooSmallException
{
    private static final long serialVersionUID = -7824848630829852237L;
    
    public NotStrictlyPositiveException(final Number n) {
        super(n, NotStrictlyPositiveException.INTEGER_ZERO, false);
    }
    
    public NotStrictlyPositiveException(final Localizable localizable, final Number n) {
        super(localizable, n, NotStrictlyPositiveException.INTEGER_ZERO, false);
    }
}
