// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

class FastMath$ExpFracTable
{
    private static final double[] EXP_FRAC_TABLE_A;
    private static final double[] EXP_FRAC_TABLE_B;
    
    private FastMath$ExpFracTable() {
    }
    
    static {
        EXP_FRAC_TABLE_A = FastMathLiteralArrays.loadExpFracA();
        EXP_FRAC_TABLE_B = FastMathLiteralArrays.loadExpFracB();
    }
}
