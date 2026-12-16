// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import java.io.IOException;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.PDResources;

public final class PDPattern extends PDSpecialColorSpace
{
    private static PDColor EMPTY_PATTERN;
    private final PDResources resources;
    private PDColorSpace underlyingColorSpace;
    
    public PDPattern(final PDResources resources) {
        this.resources = resources;
        (this.array = new COSArray()).add(COSName.PATTERN);
    }
    
    public PDPattern(final PDResources resources, final PDColorSpace colorSpace) {
        this.resources = resources;
        this.underlyingColorSpace = colorSpace;
        (this.array = new COSArray()).add(COSName.PATTERN);
        this.array.add(colorSpace);
    }
    
    @Override
    public String getName() {
        return COSName.PATTERN.getName();
    }
    
    @Override
    public int getNumberOfComponents() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public float[] getDefaultDecode(final int bitsPerComponent) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public PDColor getInitialColor() {
        return PDPattern.EMPTY_PATTERN;
    }
    
    @Override
    public float[] toRGB(final float[] value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public BufferedImage toRGBImage(final WritableRaster raster) throws IOException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public BufferedImage toRawImage(final WritableRaster raster) throws IOException {
        throw new UnsupportedOperationException();
    }
    
    public PDAbstractPattern getPattern(final PDColor color) throws IOException {
        final PDAbstractPattern pattern = this.resources.getPattern(color.getPatternName());
        if (pattern == null) {
            throw new IOException("pattern " + color.getPatternName() + " was not found");
        }
        return pattern;
    }
    
    public PDColorSpace getUnderlyingColorSpace() {
        return this.underlyingColorSpace;
    }
    
    @Override
    public String toString() {
        return "Pattern";
    }
    
    static {
        PDPattern.EMPTY_PATTERN = new PDColor(new float[0], null);
    }
}
