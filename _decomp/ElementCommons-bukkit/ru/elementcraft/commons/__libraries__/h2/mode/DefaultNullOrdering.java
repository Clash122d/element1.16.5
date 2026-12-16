// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

public enum DefaultNullOrdering
{
    LOW(2, 4), 
    HIGH(4, 2), 
    FIRST(2, 2), 
    LAST(4, 4);
    
    private static final DefaultNullOrdering[] VALUES;
    private final int defaultAscNulls;
    private final int defaultDescNulls;
    private final int nullAsc;
    private final int nullDesc;
    
    public static DefaultNullOrdering valueOf(final int n) {
        return DefaultNullOrdering.VALUES[n];
    }
    
    private DefaultNullOrdering(final int defaultAscNulls, final int defaultDescNulls) {
        this.defaultAscNulls = defaultAscNulls;
        this.defaultDescNulls = defaultDescNulls;
        this.nullAsc = ((defaultAscNulls == 2) ? -1 : 1);
        this.nullDesc = ((defaultDescNulls == 2) ? -1 : 1);
    }
    
    public int addExplicitNullOrdering(int n) {
        if ((n & 0x6) == 0x0) {
            n |= (((n & 0x1) == 0x0) ? this.defaultAscNulls : this.defaultDescNulls);
        }
        return n;
    }
    
    public int compareNull(final boolean b, final int n) {
        if ((n & 0x2) != 0x0) {
            return b ? -1 : 1;
        }
        if ((n & 0x4) != 0x0) {
            return b ? 1 : -1;
        }
        if ((n & 0x1) == 0x0) {
            return b ? this.nullAsc : (-this.nullAsc);
        }
        return b ? this.nullDesc : (-this.nullDesc);
    }
    
    static {
        VALUES = values();
    }
}
