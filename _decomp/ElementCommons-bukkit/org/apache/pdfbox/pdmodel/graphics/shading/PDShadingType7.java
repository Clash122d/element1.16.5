// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Paint;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSDictionary;

public class PDShadingType7 extends PDShadingType6
{
    public PDShadingType7(final COSDictionary shadingDictionary) {
        super(shadingDictionary);
    }
    
    @Override
    public int getShadingType() {
        return 7;
    }
    
    @Override
    public Paint toPaint(final Matrix matrix) {
        return new Type7ShadingPaint(this, matrix);
    }
}
