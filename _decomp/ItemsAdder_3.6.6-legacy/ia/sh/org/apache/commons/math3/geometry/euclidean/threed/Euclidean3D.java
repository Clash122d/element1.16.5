// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.threed;

import ia.sh.org.apache.commons.math3.geometry.euclidean.twod.Euclidean2D;
import java.io.Serializable;
import ia.sh.org.apache.commons.math3.geometry.Space;

public class Euclidean3D implements Space, Serializable
{
    private static final long serialVersionUID = 6249091865814886817L;
    
    private Euclidean3D() {
    }
    
    public static Euclidean3D getInstance() {
        return Euclidean3D$LazyHolder.INSTANCE;
    }
    
    public int getDimension() {
        return 3;
    }
    
    public Euclidean2D getSubSpace() {
        return Euclidean2D.getInstance();
    }
    
    private Object readResolve() {
        return Euclidean3D$LazyHolder.INSTANCE;
    }
}
