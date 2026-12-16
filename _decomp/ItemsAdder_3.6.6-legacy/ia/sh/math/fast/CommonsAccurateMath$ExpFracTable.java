// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.math.fast;

final class CommonsAccurateMath$ExpFracTable
{
    static final double[] EXP_FRAC_TABLE_A;
    static final double[] EXP_FRAC_TABLE_B;
    
    private CommonsAccurateMath$ExpFracTable() {
    }
    
    static {
        EXP_FRAC_TABLE_A = CommonsMathLiterals.loadExpFracA();
        EXP_FRAC_TABLE_B = CommonsMathLiterals.loadExpFracB();
    }
}
