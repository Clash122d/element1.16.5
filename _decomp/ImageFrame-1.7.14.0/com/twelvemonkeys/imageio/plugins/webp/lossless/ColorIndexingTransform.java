// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.lossless;

import java.awt.image.WritableRaster;

final class ColorIndexingTransform implements Transform
{
    private final byte[] colorTable;
    private final byte bits;
    
    public ColorIndexingTransform(final byte[] colorTable, final byte bits) {
        this.colorTable = colorTable;
        this.bits = bits;
    }
    
    @Override
    public void applyInverse(final WritableRaster writableRaster) {
        final int width = writableRaster.getWidth();
        final int height = writableRaster.getHeight();
        final byte[] inData = new byte[4];
        for (int i = 0; i < height; ++i) {
            for (int j = width - 1; j >= 0; --j) {
                final int n = 8 >> this.bits;
                final int n2 = 1 << this.bits;
                System.arraycopy(this.colorTable, (writableRaster.getSample(j / n2, i, 1) >> n * (j % n2) & (1 << n) - 1) * 4, inData, 0, 4);
                writableRaster.setDataElements(j, i, inData);
            }
        }
    }
}
