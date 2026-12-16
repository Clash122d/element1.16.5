// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.regexp.joni;

public final class Region
{
    static final int REGION_NOTPOS = -1;
    public final int numRegs;
    public final int[] beg;
    public final int[] end;
    
    public Region(final int num) {
        this.numRegs = num;
        this.beg = new int[num];
        this.end = new int[num];
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Region: \n");
        for (int i = 0; i < this.beg.length; ++i) {
            sb.append(" ").append(i).append(": (").append(this.beg[i]).append("-").append(this.end[i]).append(")");
        }
        return sb.toString();
    }
    
    void clear() {
        for (int i = 0; i < this.beg.length; ++i) {
            this.beg[i] = (this.end[i] = -1);
        }
    }
}
