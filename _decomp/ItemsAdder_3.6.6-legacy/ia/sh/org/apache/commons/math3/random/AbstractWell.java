// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.random;

import ia.sh.org.apache.commons.math3.util.FastMath;
import java.io.Serializable;

public abstract class AbstractWell extends BitsStreamGenerator implements Serializable
{
    private static final long serialVersionUID = -817701723016583596L;
    protected int index;
    protected final int[] v;
    protected final int[] iRm1;
    protected final int[] iRm2;
    protected final int[] i1;
    protected final int[] i2;
    protected final int[] i3;
    
    protected AbstractWell(final int n, final int n2, final int n3, final int n4) {
        this(n, n2, n3, n4, null);
    }
    
    protected AbstractWell(final int n, final int n2, final int n3, final int n4, final int n5) {
        this(n, n2, n3, n4, new int[] { n5 });
    }
    
    protected AbstractWell(final int n, final int n2, final int n3, final int n4, final int[] seed) {
        final int n5 = (n + 32 - 1) / 32;
        this.v = new int[n5];
        this.index = 0;
        this.iRm1 = new int[n5];
        this.iRm2 = new int[n5];
        this.i1 = new int[n5];
        this.i2 = new int[n5];
        this.i3 = new int[n5];
        for (int i = 0; i < n5; ++i) {
            this.iRm1[i] = (i + n5 - 1) % n5;
            this.iRm2[i] = (i + n5 - 2) % n5;
            this.i1[i] = (i + n2) % n5;
            this.i2[i] = (i + n3) % n5;
            this.i3[i] = (i + n4) % n5;
        }
        this.setSeed(seed);
    }
    
    protected AbstractWell(final int n, final int n2, final int n3, final int n4, final long n5) {
        this(n, n2, n3, n4, new int[] { (int)(n5 >>> 32), (int)(n5 & 0xFFFFFFFFL) });
    }
    
    @Override
    public void setSeed(final int n) {
        this.setSeed(new int[] { n });
    }
    
    @Override
    public void setSeed(final int[] array) {
        if (array == null) {
            this.setSeed(System.currentTimeMillis() + System.identityHashCode(this));
            return;
        }
        System.arraycopy(array, 0, this.v, 0, FastMath.min(array.length, this.v.length));
        if (array.length < this.v.length) {
            for (int i = array.length; i < this.v.length; ++i) {
                final long n = this.v[i - array.length];
                this.v[i] = (int)(1812433253L * (n ^ n >> 30) + i & 0xFFFFFFFFL);
            }
        }
        this.index = 0;
        this.clear();
    }
    
    @Override
    public void setSeed(final long n) {
        this.setSeed(new int[] { (int)(n >>> 32), (int)(n & 0xFFFFFFFFL) });
    }
    
    @Override
    protected abstract int next(final int p0);
}
