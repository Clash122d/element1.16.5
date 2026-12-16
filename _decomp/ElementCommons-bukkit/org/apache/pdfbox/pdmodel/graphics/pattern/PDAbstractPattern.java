// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.pattern;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSArray;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class PDAbstractPattern implements COSObjectable
{
    public static final int TYPE_TILING_PATTERN = 1;
    public static final int TYPE_SHADING_PATTERN = 2;
    private final COSDictionary patternDictionary;
    
    public static PDAbstractPattern create(final COSDictionary dictionary) throws IOException {
        return create(dictionary, null);
    }
    
    public static PDAbstractPattern create(final COSDictionary dictionary, final ResourceCache resourceCache) throws IOException {
        final int patternType = dictionary.getInt(COSName.PATTERN_TYPE, 0);
        PDAbstractPattern pattern = null;
        switch (patternType) {
            case 1: {
                pattern = new PDTilingPattern(dictionary, resourceCache);
                break;
            }
            case 2: {
                pattern = new PDShadingPattern(dictionary);
                break;
            }
            default: {
                throw new IOException("Error: Unknown pattern type " + patternType);
            }
        }
        return pattern;
    }
    
    public PDAbstractPattern() {
        (this.patternDictionary = new COSDictionary()).setName(COSName.TYPE, COSName.PATTERN.getName());
    }
    
    public PDAbstractPattern(final COSDictionary dictionary) {
        this.patternDictionary = dictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.patternDictionary;
    }
    
    public void setPaintType(final int paintType) {
        this.patternDictionary.setInt(COSName.PAINT_TYPE, paintType);
    }
    
    public String getType() {
        return COSName.PATTERN.getName();
    }
    
    public void setPatternType(final int patternType) {
        this.patternDictionary.setInt(COSName.PATTERN_TYPE, patternType);
    }
    
    public abstract int getPatternType();
    
    public Matrix getMatrix() {
        return Matrix.createMatrix(this.getCOSObject().getDictionaryObject(COSName.MATRIX));
    }
    
    public void setMatrix(final AffineTransform transform) {
        final COSArray matrix = new COSArray();
        final double[] values = new double[6];
        transform.getMatrix(values);
        for (final double v : values) {
            matrix.add(new COSFloat((float)v));
        }
        this.getCOSObject().setItem(COSName.MATRIX, matrix);
    }
}
