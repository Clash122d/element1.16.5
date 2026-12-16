// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import java.util.Arrays;
import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.apache.pdfbox.cos.COSName;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.awt.color.ICC_Profile;
import java.io.IOException;
import java.awt.color.ICC_ColorSpace;

public class PDDeviceCMYK extends PDDeviceColorSpace
{
    public static PDDeviceCMYK INSTANCE;
    private final PDColor initialColor;
    private volatile ICC_ColorSpace awtColorSpace;
    private boolean usePureJavaCMYKConversion;
    
    protected PDDeviceCMYK() {
        this.initialColor = new PDColor(new float[] { 0.0f, 0.0f, 0.0f, 1.0f }, this);
        this.usePureJavaCMYKConversion = false;
    }
    
    protected void init() throws IOException {
        if (this.awtColorSpace != null) {
            return;
        }
        synchronized (this) {
            if (this.awtColorSpace != null) {
                return;
            }
            final ICC_Profile iccProfile = this.getICCProfile();
            if (iccProfile == null) {
                throw new IOException("Default CMYK color profile could not be loaded");
            }
            (this.awtColorSpace = new ICC_ColorSpace(iccProfile)).toRGB(new float[] { 0.0f, 0.0f, 0.0f, 0.0f });
            this.usePureJavaCMYKConversion = (System.getProperty("org.apache.pdfbox.rendering.UsePureJavaCMYKConversion") != null);
        }
    }
    
    protected ICC_Profile getICCProfile() throws IOException {
        final String name = "/org/apache/pdfbox/resources/icc/ISOcoated_v2_300_bas.icc";
        final InputStream is = new BufferedInputStream(PDDeviceCMYK.class.getResourceAsStream(name));
        final ICC_Profile iccProfile = ICC_Profile.getInstance(is);
        is.close();
        return iccProfile;
    }
    
    @Override
    public String getName() {
        return COSName.DEVICECMYK.getName();
    }
    
    @Override
    public int getNumberOfComponents() {
        return 4;
    }
    
    @Override
    public float[] getDefaultDecode(final int bitsPerComponent) {
        return new float[] { 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f };
    }
    
    @Override
    public PDColor getInitialColor() {
        return this.initialColor;
    }
    
    @Override
    public float[] toRGB(final float[] value) throws IOException {
        this.init();
        return this.awtColorSpace.toRGB(value);
    }
    
    @Override
    public BufferedImage toRawImage(final WritableRaster raster) throws IOException {
        return null;
    }
    
    @Override
    public BufferedImage toRGBImage(final WritableRaster raster) throws IOException {
        this.init();
        return this.toRGBImageAWT(raster, this.awtColorSpace);
    }
    
    @Override
    protected BufferedImage toRGBImageAWT(final WritableRaster raster, final ColorSpace colorSpace) {
        if (this.usePureJavaCMYKConversion) {
            final BufferedImage dest = new BufferedImage(raster.getWidth(), raster.getHeight(), 1);
            final ColorSpace destCS = dest.getColorModel().getColorSpace();
            final WritableRaster destRaster = dest.getRaster();
            final float[] srcValues = new float[4];
            final float[] lastValues = { -1.0f, -1.0f, -1.0f, -1.0f };
            float[] destValues = new float[3];
            final int width = raster.getWidth();
            final int startX = raster.getMinX();
            final int height = raster.getHeight();
            final int startY = raster.getMinY();
            for (int x = startX; x < width + startX; ++x) {
                for (int y = startY; y < height + startY; ++y) {
                    raster.getPixel(x, y, srcValues);
                    if (!Arrays.equals(lastValues, srcValues)) {
                        for (int k = 0; k < 4; ++k) {
                            lastValues[k] = srcValues[k];
                            srcValues[k] /= 255.0f;
                        }
                        destValues = destCS.fromCIEXYZ(colorSpace.toCIEXYZ(srcValues));
                        for (int k = 0; k < destValues.length; ++k) {
                            destValues[k] *= 255.0f;
                        }
                    }
                    destRaster.setPixel(x, y, destValues);
                }
            }
            return dest;
        }
        return super.toRGBImageAWT(raster, colorSpace);
    }
    
    static {
        PDDeviceCMYK.INSTANCE = new PDDeviceCMYK();
    }
}
