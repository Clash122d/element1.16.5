// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

record IntPair(int x, int z) {
    @Override
    public int hashCode() {
        return this.x << 16 | (this.z & 0xFFFF);
    }
    
    @Override
    public String toString() {
        return this.x + "," + this.z;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final IntPair other = (IntPair)obj;
        return this.x == other.x && this.z == other.z;
    }
}
