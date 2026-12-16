// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.PDRange;
import java.awt.Paint;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDShadingType5 extends PDTriangleBasedShadingType
{
    public PDShadingType5(final COSDictionary shadingDictionary) {
        super(shadingDictionary);
    }
    
    @Override
    public int getShadingType() {
        return 5;
    }
    
    public int getVerticesPerRow() {
        return this.getCOSObject().getInt(COSName.VERTICES_PER_ROW, -1);
    }
    
    public void setVerticesPerRow(final int verticesPerRow) {
        this.getCOSObject().setInt(COSName.VERTICES_PER_ROW, verticesPerRow);
    }
    
    @Override
    public Paint toPaint(final Matrix matrix) {
        return new Type5ShadingPaint(this, matrix);
    }
}
