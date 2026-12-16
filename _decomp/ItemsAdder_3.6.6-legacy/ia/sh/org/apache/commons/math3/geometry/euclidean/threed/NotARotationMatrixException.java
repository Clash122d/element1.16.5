// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.threed;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.MathIllegalArgumentException;

public class NotARotationMatrixException extends MathIllegalArgumentException
{
    private static final long serialVersionUID = 5647178478658937642L;
    
    public NotARotationMatrixException(final Localizable localizable, final Object... array) {
        super(localizable, array);
    }
}
