// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cmap;

class CIDRange
{
    private final char from;
    private char to;
    private final int cid;
    
    CIDRange(final char from, final char to, final int cid) {
        this.from = from;
        this.to = to;
        this.cid = cid;
    }
    
    public int map(final char ch) {
        if (this.from <= ch && ch <= this.to) {
            return this.cid + (ch - this.from);
        }
        return -1;
    }
    
    public int unmap(final int code) {
        if (this.cid <= code && code <= this.cid + (this.to - this.from)) {
            return this.from + (code - this.cid);
        }
        return -1;
    }
    
    public boolean extend(final char newFrom, final char newTo, final int newCid) {
        if (newFrom == this.to + '\u0001' && newCid == this.cid + this.to - this.from + 1) {
            this.to = newTo;
            return true;
        }
        return false;
    }
}
