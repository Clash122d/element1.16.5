// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import java.io.IOException;
import java.awt.image.Raster;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.apache.pdfbox.cos.COSName;
import java.awt.color.ColorSpace;

public final class PDDeviceRGB extends PDDeviceColorSpace
{
    public static final PDDeviceRGB INSTANCE;
    private final PDColor initialColor;
    private volatile ColorSpace awtColorSpace;
    
    private PDDeviceRGB() {
        this.initialColor = new PDColor(new float[] { 0.0f, 0.0f, 0.0f }, this);
    }
    
    private void init() {
        if (this.awtColorSpace != null) {
            return;
        }
        synchronized (this) {
            if (this.awtColorSpace != null) {
                return;
            }
            (this.awtColorSpace = ColorSpace.getInstance(1000)).toRGB(new float[] { 0.0f, 0.0f, 0.0f, 0.0f });
        }
    }
    
    @Override
    public String getName() {
        return COSName.DEVICERGB.getName();
    }
    
    @Override
    public int getNumberOfComponents() {
        return 3;
    }
    
    @Override
    public float[] getDefaultDecode(final int bitsPerComponent) {
        return new float[] { 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f };
    }
    
    @Override
    public PDColor getInitialColor() {
        return this.initialColor;
    }
    
    @Override
    public float[] toRGB(final float[] value) {
        return value;
    }
    
    @Override
    public BufferedImage toRGBImage(final WritableRaster raster) throws IOException {
        this.init();
        final BufferedImage image = new BufferedImage(raster.getWidth(), raster.getHeight(), 1);
        image.setData(raster);
        return image;
    }
    
    @Override
    public BufferedImage toRawImage(final WritableRaster raster) throws IOException {
        return null;
    }
    
    static {
        INSTANCE = new PDDeviceRGB();
    }
}
