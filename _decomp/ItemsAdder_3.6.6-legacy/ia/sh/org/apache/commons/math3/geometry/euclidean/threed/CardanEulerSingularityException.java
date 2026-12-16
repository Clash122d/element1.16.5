// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.threed;

import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import ia.sh.org.apache.commons.math3.exception.MathIllegalStateException;

public class CardanEulerSingularityException extends MathIllegalStateException
{
    private static final long serialVersionUID = -1360952845582206770L;
    
    public CardanEulerSingularityException(final boolean b) {
        super(b ? LocalizedFormats.CARDAN_ANGLES_SINGULARITY : LocalizedFormats.EULER_ANGLES_SINGULARITY, new Object[0]);
    }
}
