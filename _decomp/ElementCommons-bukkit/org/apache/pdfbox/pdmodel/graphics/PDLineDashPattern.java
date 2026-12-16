// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics;

import java.util.Arrays;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public final class PDLineDashPattern implements COSObjectable
{
    private final int phase;
    private final float[] array;
    
    public PDLineDashPattern() {
        this.array = new float[0];
        this.phase = 0;
    }
    
    public PDLineDashPattern(final COSArray array, final int phase) {
        this.array = array.toFloatArray();
        this.phase = phase;
    }
    
    @Override
    public COSBase getCOSObject() {
        final COSArray cos = new COSArray();
        final COSArray patternArray = new COSArray();
        patternArray.setFloatArray(this.array);
        cos.add(patternArray);
        cos.add(COSInteger.get(this.phase));
        return cos;
    }
    
    public int getPhase() {
        return this.phase;
    }
    
    public float[] getDashArray() {
        return this.array.clone();
    }
    
    @Override
    public String toString() {
        return "PDLineDashPattern{array=" + Arrays.toString(this.array) + ", phase=" + this.phase + "}";
    }
}
