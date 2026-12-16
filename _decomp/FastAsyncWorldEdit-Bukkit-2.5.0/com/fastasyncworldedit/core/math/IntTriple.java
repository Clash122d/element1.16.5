// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

record IntTriple(int x, int y, int z) {
    @Override
    public int hashCode() {
        return this.x ^ this.z << 12 ^ this.y << 24;
    }
    
    @Override
    public String toString() {
        return this.x + "," + this.y + "," + this.z;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof final IntTriple other) {
            return other.x == this.x && other.z == this.z && other.y == this.y;
        }
        return false;
    }
}
