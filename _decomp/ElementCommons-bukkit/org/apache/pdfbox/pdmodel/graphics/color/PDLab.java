// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.pdmodel.common.PDRange;
import java.io.IOException;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;

public final class PDLab extends PDCIEDictionaryBasedColorSpace
{
    private PDColor initialColor;
    
    public PDLab() {
        super(COSName.LAB);
    }
    
    public PDLab(final COSArray lab) {
        super(lab);
    }
    
    @Override
    public String getName() {
        return COSName.LAB.getName();
    }
    
    @Override
    public BufferedImage toRGBImage(final WritableRaster raster) throws IOException {
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        final BufferedImage rgbImage = new BufferedImage(width, height, 1);
        final WritableRaster rgbRaster = rgbImage.getRaster();
        final float minA = this.getARange().getMin();
        final float maxA = this.getARange().getMax();
        final float minB = this.getBRange().getMin();
        final float maxB = this.getBRange().getMax();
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
                final float[] array4 = abc;
                final int n4 = 0;
                array4[n4] *= 100.0f;
                abc[1] = minA + abc[1] * (maxA - minA);
                abc[2] = minB + abc[2] * (maxB - minB);
                final float[] rgb2;
                final float[] rgb = rgb2 = this.toRGB(abc);
                final int n5 = 0;
                rgb2[n5] *= 255.0f;
                final float[] array5 = rgb;
                final int n6 = 1;
                array5[n6] *= 255.0f;
                final float[] array6 = rgb;
                final int n7 = 2;
                array6[n7] *= 255.0f;
                rgbRaster.setPixel(x, y, rgb);
            }
        }
        return rgbImage;
    }
    
    @Override
    public BufferedImage toRawImage(final WritableRaster raster) {
        return null;
    }
    
    @Override
    public float[] toRGB(final float[] value) {
        final float lstar = (value[0] + 16.0f) * 0.00862069f;
        final float x = this.wpX * this.inverse(lstar + value[1] * 0.002f);
        final float y = this.wpY * this.inverse(lstar);
        final float z = this.wpZ * this.inverse(lstar - value[2] * 0.005f);
        return this.convXYZtoRGB(x, y, z);
    }
    
    private float inverse(final float x) {
        if (x > 0.20689655172413793) {
            return x * x * x;
        }
        return 0.12841855f * (x - 0.13793103f);
    }
    
    @Override
    public int getNumberOfComponents() {
        return 3;
    }
    
    @Override
    public float[] getDefaultDecode(final int bitsPerComponent) {
        final PDRange a = this.getARange();
        final PDRange b = this.getARange();
        return new float[] { 0.0f, 100.0f, a.getMin(), a.getMax(), b.getMin(), b.getMax() };
    }
    
    @Override
    public PDColor getInitialColor() {
        if (this.initialColor == null) {
            this.initialColor = new PDColor(new float[] { 0.0f, Math.max(0.0f, this.getARange().getMin()), Math.max(0.0f, this.getBRange().getMin()) }, this);
        }
        return this.initialColor;
    }
    
    private COSArray getDefaultRangeArray() {
        final COSArray range = new COSArray();
        range.add(new COSFloat(-100.0f));
        range.add(new COSFloat(100.0f));
        range.add(new COSFloat(-100.0f));
        range.add(new COSFloat(100.0f));
        return range;
    }
    
    public PDRange getARange() {
        COSArray rangeArray = (COSArray)this.dictionary.getDictionaryObject(COSName.RANGE);
        if (rangeArray == null) {
            rangeArray = this.getDefaultRangeArray();
        }
        return new PDRange(rangeArray, 0);
    }
    
    public PDRange getBRange() {
        COSArray rangeArray = (COSArray)this.dictionary.getDictionaryObject(COSName.RANGE);
        if (rangeArray == null) {
            rangeArray = this.getDefaultRangeArray();
        }
        return new PDRange(rangeArray, 1);
    }
    
    public void setARange(final PDRange range) {
        this.setComponentRangeArray(range, 0);
    }
    
    public void setBRange(final PDRange range) {
        this.setComponentRangeArray(range, 2);
    }
    
    private void setComponentRangeArray(final PDRange range, final int index) {
        COSArray rangeArray = (COSArray)this.dictionary.getDictionaryObject(COSName.RANGE);
        if (rangeArray == null) {
            rangeArray = this.getDefaultRangeArray();
        }
        if (range == null) {
            rangeArray.set(index, new COSFloat(-100.0f));
            rangeArray.set(index + 1, new COSFloat(100.0f));
        }
        else {
            rangeArray.set(index, new COSFloat(range.getMin()));
            rangeArray.set(index + 1, new COSFloat(range.getMax()));
        }
        this.dictionary.setItem(COSName.RANGE, rangeArray);
        this.initialColor = null;
    }
}
