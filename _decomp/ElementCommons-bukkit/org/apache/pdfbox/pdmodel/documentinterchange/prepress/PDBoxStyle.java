// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.documentinterchange.prepress;

import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDBoxStyle implements COSObjectable
{
    public static final String GUIDELINE_STYLE_SOLID = "S";
    public static final String GUIDELINE_STYLE_DASHED = "D";
    private final COSDictionary dictionary;
    
    public PDBoxStyle() {
        this.dictionary = new COSDictionary();
    }
    
    public PDBoxStyle(final COSDictionary dic) {
        this.dictionary = dic;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public PDColor getGuidelineColor() {
        COSArray colorValues = (COSArray)this.dictionary.getDictionaryObject(COSName.C);
        if (colorValues == null) {
            colorValues = new COSArray();
            colorValues.add(COSInteger.ZERO);
            colorValues.add(COSInteger.ZERO);
            colorValues.add(COSInteger.ZERO);
            this.dictionary.setItem(COSName.C, colorValues);
        }
        return new PDColor(colorValues.toFloatArray(), PDDeviceRGB.INSTANCE);
    }
    
    public void setGuideLineColor(final PDColor color) {
        COSArray values = null;
        if (color != null) {
            values = color.toCOSArray();
        }
        this.dictionary.setItem(COSName.C, values);
    }
    
    public float getGuidelineWidth() {
        return this.dictionary.getFloat(COSName.W, 1.0f);
    }
    
    public void setGuidelineWidth(final float width) {
        this.dictionary.setFloat(COSName.W, width);
    }
    
    public String getGuidelineStyle() {
        return this.dictionary.getNameAsString(COSName.S, "S");
    }
    
    public void setGuidelineStyle(final String style) {
        this.dictionary.setName(COSName.S, style);
    }
    
    public PDLineDashPattern getLineDashPattern() {
        COSArray d = (COSArray)this.dictionary.getDictionaryObject(COSName.D);
        if (d == null) {
            d = new COSArray();
            d.add(COSInteger.THREE);
            this.dictionary.setItem(COSName.D, d);
        }
        final COSArray lineArray = new COSArray();
        lineArray.add(d);
        final PDLineDashPattern pattern = new PDLineDashPattern(lineArray, 0);
        return pattern;
    }
    
    public void setLineDashPattern(final COSArray dashArray) {
        COSArray array = null;
        if (dashArray != null) {
            array = dashArray;
        }
        this.dictionary.setItem(COSName.D, array);
    }
}
