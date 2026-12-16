// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Paint;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSDictionary;

public class PDShadingType6 extends PDShadingType4
{
    public PDShadingType6(final COSDictionary shadingDictionary) {
        super(shadingDictionary);
    }
    
    @Override
    public int getShadingType() {
        return 6;
    }
    
    @Override
    public Paint toPaint(final Matrix matrix) {
        return new Type6ShadingPaint(this, matrix);
    }
}
