// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.text;

import java.util.Comparator;

public class TextPositionComparator implements Comparator<TextPosition>
{
    @Override
    public int compare(final TextPosition pos1, final TextPosition pos2) {
        final int cmp1 = Float.compare(pos1.getDir(), pos2.getDir());
        if (cmp1 != 0) {
            return cmp1;
        }
        final float x1 = pos1.getXDirAdj();
        final float x2 = pos2.getXDirAdj();
        final float pos1YBottom = pos1.getYDirAdj();
        final float pos2YBottom = pos2.getYDirAdj();
        final float pos1YTop = pos1YBottom - pos1.getHeightDir();
        final float pos2YTop = pos2YBottom - pos2.getHeightDir();
        final float yDifference = Math.abs(pos1YBottom - pos2YBottom);
        if (yDifference < 0.1 || (pos2YBottom >= pos1YTop && pos2YBottom <= pos1YBottom) || (pos1YBottom >= pos2YTop && pos1YBottom <= pos2YBottom)) {
            return Float.compare(x1, x2);
        }
        if (pos1YBottom < pos2YBottom) {
            return -1;
        }
        return 1;
    }
}
