// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import java.awt.Color;

public class PdfBoxGraphics2DCMYKColor extends Color
{
    private final float c;
    private final float m;
    private final float y;
    private final float k;
    private final PDColorSpace colorSpace;
    
    public PdfBoxGraphics2DCMYKColor(final int c, final int m, final int y, final int k, final int alpha) {
        this(c / 255.0f, m / 255.0f, y / 255.0f, k / 255.0f, alpha);
    }
    
    public PdfBoxGraphics2DCMYKColor(final int c, final int m, final int y, final int k) {
        this(c / 255.0f, m / 255.0f, y / 255.0f, k / 255.0f);
    }
    
    public PdfBoxGraphics2DCMYKColor(final float c, final float m, final float y, final float k) {
        this(c, m, y, k, 255);
    }
    
    private static int toRGBValue(final float c, final float m, final float y, final float k, final int alpha, final PDColorSpace colorSpace) {
        try {
            final float[] rgb = colorSpace.toRGB(new float[] { c, m, y, k });
            final int r = (int)(rgb[0] * 255.0f) & 0xFF;
            final int g = (int)(rgb[1] * 255.0f) & 0xFF;
            final int b = (int)(rgb[2] * 255.0f) & 0xFF;
            return alpha << 24 | r << 16 | g << 8 | b;
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public PdfBoxGraphics2DCMYKColor(final float c, final float m, final float y, final float k, final int alpha) {
        this(c, m, y, k, alpha, PDDeviceCMYK.INSTANCE);
    }
    
    public PdfBoxGraphics2DCMYKColor(final float c, final float m, final float y, final float k, final int alpha, final PDColorSpace colorSpace) {
        super(toRGBValue(c, m, y, k, alpha, colorSpace), true);
        this.c = c;
        this.m = m;
        this.y = y;
        this.k = k;
        this.colorSpace = colorSpace;
    }
    
    public float getC() {
        return this.c;
    }
    
    public float getM() {
        return this.m;
    }
    
    public float getY() {
        return this.y;
    }
    
    public float getK() {
        return this.k;
    }
    
    public PDColor toPDColor() {
        return new PDColor(new float[] { this.getC(), this.getM(), this.getY(), this.getK() }, this.colorSpace);
    }
}
