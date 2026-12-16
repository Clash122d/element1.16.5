// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

class FastMath$lnMant
{
    private static final double[][] LN_MANT;
    
    private FastMath$lnMant() {
    }
    
    static {
        LN_MANT = FastMathLiteralArrays.loadLnMant();
    }
}
