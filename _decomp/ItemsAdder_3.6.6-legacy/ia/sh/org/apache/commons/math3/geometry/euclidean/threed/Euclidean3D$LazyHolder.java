// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.threed;

class Euclidean3D$LazyHolder
{
    private static final Euclidean3D INSTANCE;
    
    private Euclidean3D$LazyHolder() {
    }
    
    static {
        INSTANCE = new Euclidean3D(null);
    }
}
