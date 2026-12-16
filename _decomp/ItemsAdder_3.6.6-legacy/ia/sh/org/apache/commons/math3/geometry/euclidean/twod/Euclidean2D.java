// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.twod;

import ia.sh.org.apache.commons.math3.geometry.euclidean.oned.Euclidean1D;
import java.io.Serializable;
import ia.sh.org.apache.commons.math3.geometry.Space;

public class Euclidean2D implements Space, Serializable
{
    private static final long serialVersionUID = 4793432849757649566L;
    
    private Euclidean2D() {
    }
    
    public static Euclidean2D getInstance() {
        return Euclidean2D$LazyHolder.INSTANCE;
    }
    
    public int getDimension() {
        return 2;
    }
    
    public Euclidean1D getSubSpace() {
        return Euclidean1D.getInstance();
    }
    
    private Object readResolve() {
        return Euclidean2D$LazyHolder.INSTANCE;
    }
}
