// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception;

import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;

public class DimensionMismatchException extends MathIllegalNumberException
{
    private static final long serialVersionUID = -8415396756375798143L;
    private final int dimension;
    
    public DimensionMismatchException(final Localizable localizable, final int i, final int n) {
        super(localizable, i, new Object[] { n });
        this.dimension = n;
    }
    
    public DimensionMismatchException(final int n, final int n2) {
        this(LocalizedFormats.DIMENSIONS_MISMATCH_SIMPLE, n, n2);
    }
    
    public int getDimension() {
        return this.dimension;
    }
}
