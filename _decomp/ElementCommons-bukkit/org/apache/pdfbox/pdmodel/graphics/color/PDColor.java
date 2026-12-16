// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSBase;
import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;

public final class PDColor
{
    private final float[] components;
    private final COSName patternName;
    private final PDColorSpace colorSpace;
    
    public PDColor(final COSArray array, final PDColorSpace colorSpace) {
        if (array.size() > 0 && array.get(array.size() - 1) instanceof COSName) {
            this.components = new float[array.size() - 1];
            for (int i = 0; i < array.size() - 1; ++i) {
                this.components[i] = ((COSNumber)array.get(i)).floatValue();
            }
            this.patternName = (COSName)array.get(array.size() - 1);
        }
        else {
            this.components = new float[array.size()];
            for (int i = 0; i < array.size(); ++i) {
                this.components[i] = ((COSNumber)array.get(i)).floatValue();
            }
            this.patternName = null;
        }
        this.colorSpace = colorSpace;
    }
    
    public PDColor(final float[] components, final PDColorSpace colorSpace) {
        this.components = components.clone();
        this.patternName = null;
        this.colorSpace = colorSpace;
    }
    
    public PDColor(final COSName patternName, final PDColorSpace colorSpace) {
        this.components = new float[0];
        this.patternName = patternName;
        this.colorSpace = colorSpace;
    }
    
    public PDColor(final float[] components, final COSName patternName, final PDColorSpace colorSpace) {
        this.components = components.clone();
        this.patternName = patternName;
        this.colorSpace = colorSpace;
    }
    
    public float[] getComponents() {
        if (this.colorSpace instanceof PDPattern || this.colorSpace == null) {
            return this.components.clone();
        }
        return Arrays.copyOf(this.components, this.colorSpace.getNumberOfComponents());
    }
    
    public COSName getPatternName() {
        return this.patternName;
    }
    
    public boolean isPattern() {
        return this.patternName != null;
    }
    
    public int toRGB() throws IOException {
        final float[] floats = this.colorSpace.toRGB(this.components);
        final int r = Math.round(floats[0] * 255.0f);
        final int g = Math.round(floats[1] * 255.0f);
        final int b = Math.round(floats[2] * 255.0f);
        int rgb = r;
        rgb = (rgb << 8) + g;
        rgb = (rgb << 8) + b;
        return rgb;
    }
    
    public COSArray toCOSArray() {
        final COSArray array = new COSArray();
        array.setFloatArray(this.components);
        if (this.patternName != null) {
            array.add(this.patternName);
        }
        return array;
    }
    
    public PDColorSpace getColorSpace() {
        return this.colorSpace;
    }
    
    @Override
    public String toString() {
        return "PDColor{components=" + Arrays.toString(this.components) + ", patternName=" + this.patternName + "}";
    }
}
