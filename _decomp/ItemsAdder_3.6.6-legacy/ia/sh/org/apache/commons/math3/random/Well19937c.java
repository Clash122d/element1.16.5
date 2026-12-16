// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.random;

public class Well19937c extends AbstractWell
{
    private static final long serialVersionUID = -7203498180754925124L;
    private static final int K = 19937;
    private static final int M1 = 70;
    private static final int M2 = 179;
    private static final int M3 = 449;
    
    public Well19937c() {
        super(19937, 70, 179, 449);
    }
    
    public Well19937c(final int n) {
        super(19937, 70, 179, 449, n);
    }
    
    public Well19937c(final int[] array) {
        super(19937, 70, 179, 449, array);
    }
    
    public Well19937c(final long n) {
        super(19937, 70, 179, 449, n);
    }
    
    @Override
    protected int next(final int n) {
        final int index = this.iRm1[this.index];
        final int n2 = this.iRm2[this.index];
        final int n3 = this.v[this.index];
        final int n4 = this.v[this.i1[this.index]];
        final int n5 = this.v[this.i2[this.index]];
        final int n6 = this.v[this.i3[this.index]];
        final int n7 = (Integer.MIN_VALUE & this.v[index]) ^ (Integer.MAX_VALUE & this.v[n2]);
        final int n8 = n3 ^ n3 << 25 ^ (n4 ^ n4 >>> 27);
        final int n9 = n5 >>> 9 ^ (n6 ^ n6 >>> 1);
        final int n10 = n8 ^ n9;
        final int n11 = n7 ^ (n8 ^ n8 << 9) ^ (n9 ^ n9 << 21) ^ (n10 ^ n10 >>> 21);
        this.v[this.index] = n10;
        this.v[index] = n11;
        final int[] v = this.v;
        final int n12 = n2;
        v[n12] &= Integer.MIN_VALUE;
        this.index = index;
        final int n13 = n11 ^ (n11 << 7 & 0xE46E1700);
        return (n13 ^ (n13 << 15 & 0x9B868000)) >>> 32 - n;
    }
}
