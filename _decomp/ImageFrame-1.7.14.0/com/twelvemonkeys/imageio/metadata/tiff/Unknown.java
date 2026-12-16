// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.tiff;

final class Unknown
{
    private final short type;
    private final int count;
    private final long pos;
    
    public Unknown(final short type, final int count, final long pos) {
        this.type = type;
        this.count = count;
        this.pos = pos;
    }
    
    @Override
    public int hashCode() {
        return (int)(this.pos ^ this.pos >>> 32) + this.count * 37 + this.type * 97;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o != null && o.getClass() == this.getClass()) {
            final Unknown unknown = (Unknown)o;
            return this.pos == unknown.pos && this.type == unknown.type && this.count == unknown.count;
        }
        return false;
    }
    
    @Override
    public String toString() {
        if (this.count == 1) {
            return String.format("Unknown(%d)@%08x", this.type, this.pos);
        }
        return String.format("Unknown(%d)[%d]@%08x", this.type, this.count, this.pos);
    }
}
