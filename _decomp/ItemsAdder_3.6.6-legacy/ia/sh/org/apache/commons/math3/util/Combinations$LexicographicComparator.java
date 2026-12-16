// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import ia.sh.org.apache.commons.math3.exception.OutOfRangeException;
import java.util.Arrays;
import ia.sh.org.apache.commons.math3.exception.DimensionMismatchException;
import java.util.Comparator;
import java.io.Serializable;

class Combinations$LexicographicComparator implements Serializable, Comparator<int[]>
{
    private static final long serialVersionUID = 20130906L;
    private final int n;
    private final int k;
    
    Combinations$LexicographicComparator(final int n, final int k) {
        this.n = n;
        this.k = k;
    }
    
    public int compare(final int[] array, final int[] array2) {
        if (array.length != this.k) {
            throw new DimensionMismatchException(array.length, this.k);
        }
        if (array2.length != this.k) {
            throw new DimensionMismatchException(array2.length, this.k);
        }
        final int[] copy = MathArrays.copyOf(array);
        Arrays.sort(copy);
        final int[] copy2 = MathArrays.copyOf(array2);
        Arrays.sort(copy2);
        final long lexNorm = this.lexNorm(copy);
        final long lexNorm2 = this.lexNorm(copy2);
        if (lexNorm < lexNorm2) {
            return -1;
        }
        if (lexNorm > lexNorm2) {
            return 1;
        }
        return 0;
    }
    
    private long lexNorm(final int[] array) {
        long n = 0L;
        for (int i = 0; i < array.length; ++i) {
            final int j = array[i];
            if (j < 0 || j >= this.n) {
                throw new OutOfRangeException(j, 0, this.n - 1);
            }
            n += array[i] * ArithmeticUtils.pow(this.n, i);
        }
        return n;
    }
}
