// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.lossless;

import java.awt.image.WritableRaster;

final class SubtractGreenTransform implements Transform
{
    private static void addGreenToBlueAndRed(final byte[] array) {
        array[0] = (byte)(array[0] + array[1] & 0xFF);
        array[2] = (byte)(array[2] + array[1] & 0xFF);
    }
    
    @Override
    public void applyInverse(final WritableRaster writableRaster) {
        final int width = writableRaster.getWidth();
        final int height = writableRaster.getHeight();
        final byte[] array = new byte[4];
        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < width; ++j) {
                writableRaster.getDataElements(j, i, array);
                addGreenToBlueAndRed(array);
                writableRaster.setDataElements(j, i, array);
            }
        }
    }
}
