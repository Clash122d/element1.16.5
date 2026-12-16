// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.math.fast;

final class CommonsAccurateMath$ExpIntTable
{
    static final double[] EXP_INT_TABLE_A;
    static final double[] EXP_INT_TABLE_B;
    
    private CommonsAccurateMath$ExpIntTable() {
    }
    
    static {
        EXP_INT_TABLE_A = CommonsMathLiterals.loadExpIntA();
        EXP_INT_TABLE_B = CommonsMathLiterals.loadExpIntB();
    }
}
