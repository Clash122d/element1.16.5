// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.util.NoSuchElementException;
import java.util.Iterator;

class Combinations$LexicographicIterator implements Iterator<int[]>
{
    private final int k;
    private final int[] c;
    private boolean more;
    private int j;
    
    Combinations$LexicographicIterator(final int n, final int n2) {
        this.more = true;
        this.k = n2;
        this.c = new int[n2 + 3];
        if (n2 == 0 || n2 >= n) {
            this.more = false;
            return;
        }
        for (int i = 1; i <= n2; ++i) {
            this.c[i] = i - 1;
        }
        this.c[n2 + 1] = n;
        this.c[n2 + 2] = 0;
        this.j = n2;
    }
    
    public boolean hasNext() {
        return this.more;
    }
    
    public int[] next() {
        if (!this.more) {
            throw new NoSuchElementException();
        }
        final int[] array = new int[this.k];
        System.arraycopy(this.c, 1, array, 0, this.k);
        int n = 0;
        if (this.j > 0) {
            this.c[this.j] = this.j;
            --this.j;
            return array;
        }
        if (this.c[1] + 1 < this.c[2]) {
            final int[] c = this.c;
            final int n2 = 1;
            ++c[n2];
            return array;
        }
        this.j = 2;
        int i = 0;
        while (i == 0) {
            this.c[this.j - 1] = this.j - 2;
            n = this.c[this.j] + 1;
            if (n == this.c[this.j + 1]) {
                ++this.j;
            }
            else {
                i = 1;
            }
        }
        if (this.j > this.k) {
            this.more = false;
            return array;
        }
        this.c[this.j] = n;
        --this.j;
        return array;
    }
    
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
