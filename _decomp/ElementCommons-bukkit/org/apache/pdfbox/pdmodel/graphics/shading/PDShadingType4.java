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

public class PDShadingType4 extends PDTriangleBasedShadingType
{
    public PDShadingType4(final COSDictionary shadingDictionary) {
        super(shadingDictionary);
    }
    
    @Override
    public int getShadingType() {
        return 4;
    }
    
    public int getBitsPerFlag() {
        return this.getCOSObject().getInt(COSName.BITS_PER_FLAG, -1);
    }
    
    public void setBitsPerFlag(final int bitsPerFlag) {
        this.getCOSObject().setInt(COSName.BITS_PER_FLAG, bitsPerFlag);
    }
    
    @Override
    public Paint toPaint(final Matrix matrix) {
        return new Type4ShadingPaint(this, matrix);
    }
}
