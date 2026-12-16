// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.compare;

import java.util.Comparator;

public final class RowVersionComparator implements Comparator<byte[]>
{
    public static final RowVersionComparator INSTANCE;
    
    private RowVersionComparator() {
    }
    
    @Override
    public int compare(final byte[] o1, final byte[] o2) {
        for (int lengthToCheck = Math.min(o1.length, o2.length), i = 0; i < lengthToCheck; ++i) {
            final int comparison = ComparableComparator.INSTANCE.compare(Byte.toUnsignedInt(o1[i]), Byte.toUnsignedInt(o2[i]));
            if (comparison != 0) {
                return comparison;
            }
        }
        return o1.length - o2.length;
    }
    
    static {
        INSTANCE = new RowVersionComparator();
    }
}
