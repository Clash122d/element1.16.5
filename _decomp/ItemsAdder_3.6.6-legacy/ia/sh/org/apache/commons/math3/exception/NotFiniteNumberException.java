// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public class NotFiniteNumberException extends MathIllegalNumberException
{
    private static final long serialVersionUID = -6100997100383932834L;
    
    public NotFiniteNumberException(final Number n, final Object... array) {
        this(LocalizedFormats.NOT_FINITE_NUMBER, n, array);
    }
    
    public NotFiniteNumberException(final Localizable localizable, final Number n, final Object... array) {
        super(localizable, n, array);
    }
}
