// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import java.util.HashMap;
import org.apache.pdfbox.cos.COSName;
import java.util.Map;

public final class PDCalGray extends PDCIEDictionaryBasedColorSpace
{
    private final PDColor initialColor;
    private final Map<Float, float[]> map1;
    
    public PDCalGray() {
        super(COSName.CALGRAY);
        this.initialColor = new PDColor(new float[] { 0.0f }, this);
        this.map1 = new HashMap<Float, float[]>();
    }
    
    public PDCalGray(final COSArray array) {
        super(array);
        this.initialColor = new PDColor(new float[] { 0.0f }, this);
        this.map1 = new HashMap<Float, float[]>();
    }
    
    @Override
    public String getName() {
        return COSName.CALGRAY.getName();
    }
    
    @Override
    public int getNumberOfComponents() {
        return 1;
    }
    
    @Override
    public float[] getDefaultDecode(final int bitsPerComponent) {
        return new float[] { 0.0f, 1.0f };
    }
    
    @Override
    public PDColor getInitialColor() {
        return this.initialColor;
    }
    
    @Override
    public float[] toRGB(final float[] value) {
        if (this.wpX != 1.0f || this.wpY != 1.0f || this.wpZ != 1.0f) {
            return new float[] { value[0], value[0], value[0] };
        }
        final float a = value[0];
        float[] result = this.map1.get(a);
        if (result != null) {
            return result.clone();
        }
        final float gamma = this.getGamma();
        final float powAG = (float)Math.pow(a, gamma);
        result = this.convXYZtoRGB(powAG, powAG, powAG);
        this.map1.put(a, result.clone());
        return result;
    }
    
    public float getGamma() {
        float retval = 1.0f;
        final COSNumber gamma = (COSNumber)this.dictionary.getDictionaryObject(COSName.GAMMA);
        if (gamma != null) {
            retval = gamma.floatValue();
        }
        return retval;
    }
    
    public void setGamma(final float value) {
        this.dictionary.setItem(COSName.GAMMA, new COSFloat(value));
    }
}
