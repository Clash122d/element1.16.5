// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla;

final class IntSlicer
{
    private final int[] values;
    private int base;
    
    IntSlicer(final int[] values, final int base) {
        this.values = values;
        this.base = base;
    }
    
    final int at(final int n) {
        return this.values[this.base + n];
    }
    
    final int at(final int n, final int n2) {
        return this.values[this.base + n] = n2;
    }
    
    final int at(final int n, final long n2) {
        return this.values[this.base + n] = (int)n2;
    }
    
    final IntSlicer from(final int n) {
        return new IntSlicer(this.values, this.base + n);
    }
    
    final void incBase(final int n) {
        this.base += n;
    }
    
    final IntSlicer copy() {
        return new IntSlicer(this.values, this.base);
    }
}
