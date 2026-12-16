// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public class ZeroException extends MathIllegalNumberException
{
    private static final long serialVersionUID = -1960874856936000015L;
    
    public ZeroException() {
        this(LocalizedFormats.ZERO_NOT_ALLOWED, new Object[0]);
    }
    
    public ZeroException(final Localizable localizable, final Object... array) {
        super(localizable, ZeroException.INTEGER_ZERO, array);
    }
}
