// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.oned;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.exception.MathUnsupportedOperationException;

public class Euclidean1D$NoSubSpaceException extends MathUnsupportedOperationException
{
    private static final long serialVersionUID = 20140225L;
    
    public Euclidean1D$NoSubSpaceException() {
        super(LocalizedFormats.NOT_SUPPORTED_IN_DIMENSION_N, new Object[] { 1 });
    }
}
