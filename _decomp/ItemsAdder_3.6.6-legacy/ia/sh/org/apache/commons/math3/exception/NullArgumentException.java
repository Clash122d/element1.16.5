// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public class NullArgumentException extends MathIllegalArgumentException
{
    private static final long serialVersionUID = -6024911025449780478L;
    
    public NullArgumentException() {
        this(LocalizedFormats.NULL_NOT_ALLOWED, new Object[0]);
    }
    
    public NullArgumentException(final Localizable localizable, final Object... array) {
        super(localizable, array);
    }
}
