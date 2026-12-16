// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;

public class NoBracketingException extends MathIllegalArgumentException
{
    private static final long serialVersionUID = -3629324471511904459L;
    private final double lo;
    private final double hi;
    private final double fLo;
    private final double fHi;
    
    public NoBracketingException(final double n, final double n2, final double n3, final double n4) {
        this(LocalizedFormats.SAME_SIGN_AT_ENDPOINTS, n, n2, n3, n4, new Object[0]);
    }
    
    public NoBracketingException(final Localizable localizable, final double n, final double n2, final double n3, final double n4, final Object... array) {
        super(localizable, new Object[] { n, n2, n3, n4, array });
        this.lo = n;
        this.hi = n2;
        this.fLo = n3;
        this.fHi = n4;
    }
    
    public double getLo() {
        return this.lo;
    }
    
    public double getHi() {
        return this.hi;
    }
    
    public double getFLo() {
        return this.fLo;
    }
    
    public double getFHi() {
        return this.fHi;
    }
}
