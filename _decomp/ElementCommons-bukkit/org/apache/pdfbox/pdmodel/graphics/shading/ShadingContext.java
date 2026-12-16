// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import java.awt.image.ComponentColorModel;
import java.awt.color.ColorSpace;
import org.apache.pdfbox.util.Matrix;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import java.awt.image.ColorModel;

public abstract class ShadingContext
{
    private float[] background;
    private int rgbBackground;
    private final PDShading shading;
    private ColorModel outputColorModel;
    private PDColorSpace shadingColorSpace;
    
    public ShadingContext(final PDShading shading, final ColorModel cm, final AffineTransform xform, final Matrix matrix) throws IOException {
        this.shading = shading;
        this.shadingColorSpace = shading.getColorSpace();
        final ColorSpace outputCS = ColorSpace.getInstance(1000);
        this.outputColorModel = new ComponentColorModel(outputCS, true, false, 3, 0);
        final COSArray bg = shading.getBackground();
        if (bg != null) {
            this.background = bg.toFloatArray();
            this.rgbBackground = this.convertToRGB(this.background);
        }
    }
    
    PDColorSpace getShadingColorSpace() {
        return this.shadingColorSpace;
    }
    
    PDShading getShading() {
        return this.shading;
    }
    
    float[] getBackground() {
        return this.background;
    }
    
    int getRgbBackground() {
        return this.rgbBackground;
    }
    
    final int convertToRGB(final float[] values) throws IOException {
        final float[] rgbValues = this.shadingColorSpace.toRGB(values);
        int normRGBValues = (int)(rgbValues[0] * 255.0f);
        normRGBValues |= (int)(rgbValues[1] * 255.0f) << 8;
        normRGBValues |= (int)(rgbValues[2] * 255.0f) << 16;
        return normRGBValues;
    }
    
    ColorModel getColorModel() {
        return this.outputColorModel;
    }
    
    void dispose() {
        this.outputColorModel = null;
        this.shadingColorSpace = null;
    }
}
