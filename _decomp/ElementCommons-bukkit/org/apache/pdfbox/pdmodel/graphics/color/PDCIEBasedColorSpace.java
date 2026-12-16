// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.IOException;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;

public abstract class PDCIEBasedColorSpace extends PDColorSpace
{
    @Override
    public BufferedImage toRGBImage(final WritableRaster raster) throws IOException {
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        final BufferedImage rgbImage = new BufferedImage(width, height, 1);
        final WritableRaster rgbRaster = rgbImage.getRaster();
        final float[] abc = new float[3];
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                raster.getPixel(x, y, abc);
                final float[] array = abc;
                final int n = 0;
                array[n] /= 255.0f;
                final float[] array2 = abc;
                final int n2 = 1;
                array2[n2] /= 255.0f;
                final float[] array3 = abc;
                final int n3 = 2;
                array3[n3] /= 255.0f;
                final float[] rgb2;
                final float[] rgb = rgb2 = this.toRGB(abc);
                final int n4 = 0;
                rgb2[n4] *= 255.0f;
                final float[] array4 = rgb;
                final int n5 = 1;
                array4[n5] *= 255.0f;
                final float[] array5 = rgb;
                final int n6 = 2;
                array5[n6] *= 255.0f;
                rgbRaster.setPixel(x, y, rgb);
            }
        }
        return rgbImage;
    }
    
    @Override
    public BufferedImage toRawImage(final WritableRaster raster) throws IOException {
        return null;
    }
    
    @Override
    public String toString() {
        return this.getName();
    }
}
