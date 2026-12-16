// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public class Permutations<T>
{
    private final T[] in;
    private final T[] out;
    private final int n;
    private final int m;
    private final int[] index;
    private boolean hasNext;
    
    private Permutations(final T[] in, final T[] out, final int m) {
        this.hasNext = true;
        this.n = in.length;
        this.m = m;
        if (this.n < m || m < 0) {
            throw DbException.getInternalError("n < m or m < 0");
        }
        this.in = in;
        this.out = out;
        this.index = new int[this.n];
        for (int i = 0; i < this.n; ++i) {
            this.index[i] = i;
        }
        this.reverseAfter(m - 1);
    }
    
    public static <T> Permutations<T> create(final T[] array, final T[] array2) {
        return new Permutations<T>(array, array2, array.length);
    }
    
    public static <T> Permutations<T> create(final T[] array, final T[] array2, final int n) {
        return new Permutations<T>(array, array2, n);
    }
    
    private void moveIndex() {
        final int rightmostDip = this.rightmostDip();
        if (rightmostDip < 0) {
            this.hasNext = false;
            return;
        }
        int n = rightmostDip + 1;
        for (int i = rightmostDip + 2; i < this.n; ++i) {
            if (this.index[i] < this.index[n] && this.index[i] > this.index[rightmostDip]) {
                n = i;
            }
        }
        final int n2 = this.index[rightmostDip];
        this.index[rightmostDip] = this.index[n];
        this.index[n] = n2;
        if (this.m - 1 > rightmostDip) {
            this.reverseAfter(rightmostDip);
            this.reverseAfter(this.m - 1);
        }
    }
    
    private int rightmostDip() {
        for (int i = this.n - 2; i >= 0; --i) {
            if (this.index[i] < this.index[i + 1]) {
                return i;
            }
        }
        return -1;
    }
    
    private void reverseAfter(final int n) {
        for (int i = n + 1, n2 = this.n - 1; i < n2; ++i, --n2) {
            final int n3 = this.index[i];
            this.index[i] = this.index[n2];
            this.index[n2] = n3;
        }
    }
    
    public boolean next() {
        if (!this.hasNext) {
            return false;
        }
        for (int i = 0; i < this.m; ++i) {
            this.out[i] = this.in[this.index[i]];
        }
        this.moveIndex();
        return true;
    }
}
