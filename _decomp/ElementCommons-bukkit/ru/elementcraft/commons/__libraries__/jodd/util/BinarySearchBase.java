// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

public abstract class BinarySearchBase
{
    protected abstract int compare(final int p0);
    
    public int find(int low, int high) {
        while (low <= high) {
            final int mid = low + high >>> 1;
            final int delta = this.compare(mid);
            if (delta < 0) {
                low = mid + 1;
            }
            else {
                if (delta <= 0) {
                    return mid;
                }
                high = mid - 1;
            }
        }
        return -(low + 1);
    }
    
    public int findFirst(int low, int high) {
        int ndx = -1;
        while (low <= high) {
            final int mid = low + high >>> 1;
            final int delta = this.compare(mid);
            if (delta < 0) {
                low = mid + 1;
            }
            else {
                if (delta == 0) {
                    ndx = mid;
                }
                high = mid - 1;
            }
        }
        if (ndx == -1) {
            return -(low + 1);
        }
        return ndx;
    }
    
    public int findLast(int low, int high) {
        int ndx = -1;
        while (low <= high) {
            final int mid = low + high >>> 1;
            final int delta = this.compare(mid);
            if (delta > 0) {
                high = mid - 1;
            }
            else {
                if (delta == 0) {
                    ndx = mid;
                }
                low = mid + 1;
            }
        }
        if (ndx == -1) {
            return -(low + 1);
        }
        return ndx;
    }
}
