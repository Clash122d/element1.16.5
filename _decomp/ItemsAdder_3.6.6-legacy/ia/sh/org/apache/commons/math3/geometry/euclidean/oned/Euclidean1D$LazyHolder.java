// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry.euclidean.oned;

class Euclidean1D$LazyHolder
{
    private static final Euclidean1D INSTANCE;
    
    private Euclidean1D$LazyHolder() {
    }
    
    static {
        INSTANCE = new Euclidean1D(null);
    }
}
