// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

class FastMath$ExpIntTable
{
    private static final double[] EXP_INT_TABLE_A;
    private static final double[] EXP_INT_TABLE_B;
    
    private FastMath$ExpIntTable() {
    }
    
    static {
        EXP_INT_TABLE_A = FastMathLiteralArrays.loadExpIntA();
        EXP_INT_TABLE_B = FastMathLiteralArrays.loadExpIntB();
    }
}
