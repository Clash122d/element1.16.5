// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.awt.color.ColorSpace;
import java.awt.image.Raster;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.util.HashMap;
import java.io.IOException;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import java.util.Map;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;

public class PDSeparation extends PDSpecialColorSpace
{
    private final PDColor initialColor;
    private static final int COLORANT_NAMES = 1;
    private static final int ALTERNATE_CS = 2;
    private static final int TINT_TRANSFORM = 3;
    private PDColorSpace alternateColorSpace;
    private PDFunction tintTransform;
    private Map<Integer, float[]> toRGBMap;
    
    public PDSeparation() {
        this.initialColor = new PDColor(new float[] { 1.0f }, this);
        this.alternateColorSpace = null;
        this.tintTransform = null;
        this.toRGBMap = null;
        (this.array = new COSArray()).add(COSName.SEPARATION);
        this.array.add(COSName.getPDFName(""));
        this.array.add(COSNull.NULL);
        this.array.add(COSNull.NULL);
    }
    
    public PDSeparation(final COSArray separation) throws IOException {
        this.initialColor = new PDColor(new float[] { 1.0f }, this);
        this.alternateColorSpace = null;
        this.tintTransform = null;
        this.toRGBMap = null;
        this.array = separation;
        this.alternateColorSpace = PDColorSpace.create(this.array.getObject(2));
        this.tintTransform = PDFunction.create(this.array.getObject(3));
    }
    
    @Override
    public String getName() {
        return COSName.SEPARATION.getName();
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
    public float[] toRGB(final float[] value) throws IOException {
        if (this.toRGBMap == null) {
            this.toRGBMap = new HashMap<Integer, float[]>();
        }
        final int key = (int)(value[0] * 255.0f);
        float[] retval = this.toRGBMap.get(key);
        if (retval != null) {
            return retval;
        }
        final float[] altColor = this.tintTransform.eval(value);
        retval = this.alternateColorSpace.toRGB(altColor);
        this.toRGBMap.put(key, retval);
        return retval;
    }
    
    @Override
    public BufferedImage toRGBImage(final WritableRaster raster) throws IOException {
        if (this.alternateColorSpace instanceof PDLab) {
            return this.toRGBImage2(raster);
        }
        final WritableRaster altRaster = Raster.createBandedRaster(0, raster.getWidth(), raster.getHeight(), this.alternateColorSpace.getNumberOfComponents(), new Point(0, 0));
        final int numAltComponents = this.alternateColorSpace.getNumberOfComponents();
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        final float[] samples = { 0.0f };
        final Map<Integer, int[]> calculatedValues = new HashMap<Integer, int[]>();
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                raster.getPixel(x, y, samples);
                final Integer hash = Float.floatToIntBits(samples[0]);
                int[] alt = calculatedValues.get(hash);
                if (alt == null) {
                    alt = new int[numAltComponents];
                    this.tintTransform(samples, alt);
                    calculatedValues.put(hash, alt);
                }
                altRaster.setPixel(x, y, alt);
            }
        }
        return this.alternateColorSpace.toRGBImage(altRaster);
    }
    
    private BufferedImage toRGBImage2(final WritableRaster raster) throws IOException {
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        final BufferedImage rgbImage = new BufferedImage(width, height, 1);
        final WritableRaster rgbRaster = rgbImage.getRaster();
        final float[] samples = { 0.0f };
        final Map<Integer, int[]> calculatedValues = new HashMap<Integer, int[]>();
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                raster.getPixel(x, y, samples);
                final Integer hash = Float.floatToIntBits(samples[0]);
                int[] rgb = calculatedValues.get(hash);
                if (rgb == null) {
                    final float[] array = samples;
                    final int n = 0;
                    array[n] /= 255.0f;
                    final float[] altColor = this.tintTransform.eval(samples);
                    final float[] fltab = this.alternateColorSpace.toRGB(altColor);
                    rgb = new int[] { (int)(fltab[0] * 255.0f), (int)(fltab[1] * 255.0f), (int)(fltab[2] * 255.0f) };
                    calculatedValues.put(hash, rgb);
                }
                rgbRaster.setPixel(x, y, rgb);
            }
        }
        return rgbImage;
    }
    
    protected void tintTransform(final float[] samples, final int[] alt) throws IOException {
        final int n = 0;
        samples[n] /= 255.0f;
        final float[] result = this.tintTransform.eval(samples);
        for (int s = 0; s < alt.length; ++s) {
            alt[s] = (int)(result[s] * 255.0f);
        }
    }
    
    @Override
    public BufferedImage toRawImage(final WritableRaster raster) {
        return this.toRawImage(raster, ColorSpace.getInstance(1003));
    }
    
    public PDColorSpace getAlternateColorSpace() {
        return this.alternateColorSpace;
    }
    
    public String getColorantName() {
        final COSName name = (COSName)this.array.getObject(1);
        return name.getName();
    }
    
    public void setColorantName(final String name) {
        this.array.set(1, COSName.getPDFName(name));
    }
    
    public void setAlternateColorSpace(final PDColorSpace colorSpace) {
        this.alternateColorSpace = colorSpace;
        COSBase space = null;
        if (colorSpace != null) {
            space = colorSpace.getCOSObject();
        }
        this.array.set(2, space);
    }
    
    public void setTintTransform(final PDFunction tint) {
        this.tintTransform = tint;
        this.array.set(3, tint);
    }
    
    @Override
    public String toString() {
        return this.getName() + "{\"" + this.getColorantName() + "\" " + this.alternateColorSpace.getName() + " " + this.tintTransform + "}";
    }
}
