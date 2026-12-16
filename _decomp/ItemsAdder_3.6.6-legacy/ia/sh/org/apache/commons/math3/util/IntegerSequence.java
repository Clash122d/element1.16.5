// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

public class IntegerSequence
{
    private IntegerSequence() {
    }
    
    public static IntegerSequence$Range range(final int n, final int n2) {
        return range(n, n2, 1);
    }
    
    public static IntegerSequence$Range range(final int n, final int n2, final int n3) {
        return new IntegerSequence$Range(n, n2, n3);
    }
}
