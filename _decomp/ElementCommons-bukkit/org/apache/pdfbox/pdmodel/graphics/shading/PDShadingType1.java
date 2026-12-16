// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Paint;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSArray;

public class PDShadingType1 extends PDShading
{
    private COSArray domain;
    
    public PDShadingType1(final COSDictionary shadingDictionary) {
        super(shadingDictionary);
        this.domain = null;
    }
    
    @Override
    public int getShadingType() {
        return 1;
    }
    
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
    
    public COSArray getDomain() {
        if (this.domain == null) {
            this.domain = (COSArray)this.getCOSObject().getDictionaryObject(COSName.DOMAIN);
        }
        return this.domain;
    }
    
    public void setDomain(final COSArray newDomain) {
        this.domain = newDomain;
        this.getCOSObject().setItem(COSName.DOMAIN, newDomain);
    }
    
    @Override
    public Paint toPaint(final Matrix matrix) {
        return new Type1ShadingPaint(this, matrix);
    }
}
