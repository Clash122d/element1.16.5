// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.lossless;

import java.awt.image.WritableRaster;
import java.awt.image.Raster;

final class ColorTransform implements Transform
{
    private final Raster data;
    private final byte bits;
    
    public ColorTransform(final Raster data, final byte bits) {
        this.data = data;
        this.bits = bits;
    }
    
    @Override
    public void applyInverse(final WritableRaster writableRaster) {
        final int width = writableRaster.getWidth();
        final int height = writableRaster.getHeight();
        final byte[] inData = new byte[4];
        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < width; ++j) {
                this.data.getDataElements(j >> this.bits, i >> this.bits, inData);
                final ColorTransformElement colorTransformElement = new ColorTransformElement(inData);
                writableRaster.getDataElements(j, i, inData);
                colorTransformElement.inverseTransform(inData);
                writableRaster.setDataElements(j, i, inData);
            }
        }
    }
    
    private static void colorTransform(final int n, final int n2, final int n3, final ColorTransformElement colorTransformElement, final int[] array) {
        final int n4 = n + colorTransformDelta((byte)colorTransformElement.green_to_red, (byte)n3);
        final int n5 = n2 + colorTransformDelta((byte)colorTransformElement.green_to_blue, (byte)n3) + colorTransformDelta((byte)colorTransformElement.red_to_blue, (byte)n);
        array[0] = (n4 & 0xFF);
        array[1] = (n5 & 0xFF);
    }
    
    private static byte colorTransformDelta(final byte b, final byte b2) {
        return (byte)(b * b2 >> 5);
    }
    
    private static final class ColorTransformElement
    {
        final int green_to_red;
        final int green_to_blue;
        final int red_to_blue;
        
        ColorTransformElement(final byte[] array) {
            this.green_to_red = array[2];
            this.green_to_blue = array[1];
            this.red_to_blue = array[0];
        }
        
        private void inverseTransform(final byte[] array) {
            final byte b = array[0];
            final byte b2 = array[2];
            final int n = b + colorTransformDelta((byte)this.green_to_red, array[1]);
            final int n2 = b2 + colorTransformDelta((byte)this.green_to_blue, array[1]) + colorTransformDelta((byte)this.red_to_blue, (byte)n);
            array[0] = (byte)(n & 0xFF);
            array[2] = (byte)(n2 & 0xFF);
        }
    }
}
