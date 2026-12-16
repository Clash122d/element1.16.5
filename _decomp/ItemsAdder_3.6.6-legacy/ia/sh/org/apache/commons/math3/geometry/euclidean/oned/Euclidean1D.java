// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.oned;

import java.io.Serializable;
import ia.sh.org.apache.commons.math3.geometry.Space;

public class Euclidean1D implements Space, Serializable
{
    private static final long serialVersionUID = -1178039568877797126L;
    
    private Euclidean1D() {
    }
    
    public static Euclidean1D getInstance() {
        return Euclidean1D$LazyHolder.INSTANCE;
    }
    
    public int getDimension() {
        return 1;
    }
    
    public Space getSubSpace() {
        throw new Euclidean1D$NoSubSpaceException();
    }
    
    private Object readResolve() {
        return Euclidean1D$LazyHolder.INSTANCE;
    }
}
