// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.IOException;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.apache.pdfbox.cos.COSName;

public final class PDDeviceGray extends PDDeviceColorSpace
{
    public static final PDDeviceGray INSTANCE;
    private final PDColor initialColor;
    
    private PDDeviceGray() {
        this.initialColor = new PDColor(new float[] { 0.0f }, this);
    }
    
    @Override
    public String getName() {
        return COSName.DEVICEGRAY.getName();
    }
    
    @Override
    public int getNumberOfComponents() {
        return 1;
    }
    
    @Override
    public float[] getDefaultDecode(final int bitsPerComponent) {
        return new float[] { 0.0f, 1.0f };
    }
    
    @Override
    public PDColor getInitialColor() {
        return this.initialColor;
    }
    
    @Override
    public float[] toRGB(final float[] value) {
        return new float[] { value[0], value[0], value[0] };
    }
    
    @Override
    public BufferedImage toRawImage(final WritableRaster raster) throws IOException {
        return null;
    }
    
    @Override
    public BufferedImage toRGBImage(final WritableRaster raster) throws IOException {
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        final BufferedImage image = new BufferedImage(width, height, 1);
        final int[] gray = { 0 };
        final int[] rgb = new int[3];
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                raster.getPixel(x, y, gray);
                rgb[0] = gray[0];
                rgb[1] = gray[0];
                rgb[2] = gray[0];
                image.getRaster().setPixel(x, y, rgb);
            }
        }
        return image;
    }
    
    static {
        INSTANCE = new PDDeviceGray();
    }
}
