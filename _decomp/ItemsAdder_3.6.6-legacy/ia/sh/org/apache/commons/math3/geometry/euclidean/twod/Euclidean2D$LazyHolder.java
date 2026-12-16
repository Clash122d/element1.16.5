// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.twod;

class Euclidean2D$LazyHolder
{
    private static final Euclidean2D INSTANCE;
    
    private Euclidean2D$LazyHolder() {
    }
    
    static {
        INSTANCE = new Euclidean2D(null);
    }
}
