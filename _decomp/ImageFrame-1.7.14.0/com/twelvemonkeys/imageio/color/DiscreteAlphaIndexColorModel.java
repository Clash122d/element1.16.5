// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import java.awt.image.Raster;
import java.awt.Point;
import java.awt.image.WritableRaster;
import java.awt.image.PixelInterleavedSampleModel;
import java.awt.image.SampleModel;
import com.twelvemonkeys.lang.Validate;
import java.awt.image.IndexColorModel;
import java.awt.image.ColorModel;

public final class DiscreteAlphaIndexColorModel extends ColorModel
{
    private final IndexColorModel icm;
    private final int extraSamples;
    private final int samples;
    
    public DiscreteAlphaIndexColorModel(final IndexColorModel indexColorModel) {
        this(indexColorModel, 1, true);
    }
    
    public DiscreteAlphaIndexColorModel(final IndexColorModel icm, final int extraSamples, final boolean hasAlpha) {
        super(Validate.notNull(icm, "IndexColorModel").getPixelSize() * (1 + extraSamples), new int[] { icm.getPixelSize(), icm.getPixelSize(), icm.getPixelSize(), icm.getPixelSize() }, icm.getColorSpace(), hasAlpha, false, hasAlpha ? 3 : 1, icm.getTransferType());
        this.icm = icm;
        this.extraSamples = extraSamples;
        this.samples = 1 + extraSamples;
    }
    
    @Override
    public int getNumComponents() {
        return this.getNumColorComponents() + this.extraSamples;
    }
    
    @Override
    public int getRed(final int pixel) {
        return this.icm.getRed(pixel);
    }
    
    @Override
    public int getGreen(final int pixel) {
        return this.icm.getGreen(pixel);
    }
    
    @Override
    public int getBlue(final int pixel) {
        return this.icm.getBlue(pixel);
    }
    
    @Override
    public int getAlpha(final int n) {
        return this.hasAlpha() ? ((int)(n / (float)((1 << this.getComponentSize(3)) - 1) * 255.0f + 0.5f)) : 255;
    }
    
    private int getSample(final Object o, final int n) {
        int n2 = 0;
        switch (this.transferType) {
            case 0: {
                n2 = (((byte[])o)[n] & 0xFF);
                break;
            }
            case 1: {
                n2 = (((short[])o)[n] & 0xFFFF);
                break;
            }
            case 3: {
                n2 = ((int[])o)[n];
                break;
            }
            default: {
                throw new UnsupportedOperationException("This method has not been implemented for transferType " + this.transferType);
            }
        }
        return n2;
    }
    
    @Override
    public int getRed(final Object o) {
        return this.getRed(this.getSample(o, 0));
    }
    
    @Override
    public int getGreen(final Object o) {
        return this.getGreen(this.getSample(o, 0));
    }
    
    @Override
    public int getBlue(final Object o) {
        return this.getBlue(this.getSample(o, 0));
    }
    
    @Override
    public int getAlpha(final Object o) {
        return this.hasAlpha() ? this.getAlpha(this.getSample(o, 1)) : 255;
    }
    
    @Override
    public SampleModel createCompatibleSampleModel(final int w, final int h) {
        return new PixelInterleavedSampleModel(this.transferType, w, h, this.samples, w * this.samples, this.createOffsets(this.samples));
    }
    
    private int[] createOffsets(final int n) {
        final int[] array = new int[n];
        for (int i = 0; i < n; ++i) {
            array[i] = i;
        }
        return array;
    }
    
    @Override
    public boolean isCompatibleSampleModel(final SampleModel sampleModel) {
        return sampleModel instanceof PixelInterleavedSampleModel && sampleModel.getNumBands() == this.samples;
    }
    
    @Override
    public WritableRaster createCompatibleWritableRaster(final int n, final int n2) {
        return Raster.createWritableRaster(this.createCompatibleSampleModel(n, n2), new Point(0, 0));
    }
    
    @Override
    public boolean isCompatibleRaster(final Raster raster) {
        final int sampleSize = raster.getSampleModel().getSampleSize(0);
        return raster.getTransferType() == this.transferType && raster.getNumBands() == this.samples && 1 << sampleSize >= this.icm.getMapSize();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.icm.equals(((DiscreteAlphaIndexColorModel)o).icm));
    }
    
    @Override
    public String toString() {
        return "DiscreteAlphaIndexColorModel: #pixelBits = " + this.pixel_bits + " numComponents = " + this.getNumComponents() + " color space = " + this.getColorSpace() + " transparency = " + this.getTransparency() + " has alpha = " + this.hasAlpha() + " isAlphaPre = " + this.isAlphaPremultiplied();
    }
}
