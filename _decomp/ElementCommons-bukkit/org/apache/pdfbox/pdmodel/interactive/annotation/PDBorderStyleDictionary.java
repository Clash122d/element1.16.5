// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDBorderStyleDictionary implements COSObjectable
{
    public static final String STYLE_SOLID = "S";
    public static final String STYLE_DASHED = "D";
    public static final String STYLE_BEVELED = "B";
    public static final String STYLE_INSET = "I";
    public static final String STYLE_UNDERLINE = "U";
    private final COSDictionary dictionary;
    
    public PDBorderStyleDictionary() {
        this.dictionary = new COSDictionary();
    }
    
    public PDBorderStyleDictionary(final COSDictionary dict) {
        this.dictionary = dict;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public void setWidth(final float w) {
        if (w == (int)w) {
            this.getCOSObject().setInt(COSName.W, (int)w);
        }
        else {
            this.getCOSObject().setFloat(COSName.W, w);
        }
    }
    
    public float getWidth() {
        if (this.getCOSObject().getDictionaryObject(COSName.W) instanceof COSName) {
            return 0.0f;
        }
        return this.getCOSObject().getFloat(COSName.W, 1.0f);
    }
    
    public void setStyle(final String s) {
        this.getCOSObject().setName(COSName.S, s);
    }
    
    public String getStyle() {
        return this.getCOSObject().getNameAsString(COSName.S, "S");
    }
    
    public void setDashStyle(final COSArray dashArray) {
        COSArray array = null;
        if (dashArray != null) {
            array = dashArray;
        }
        this.getCOSObject().setItem(COSName.D, array);
    }
    
    public PDLineDashPattern getDashStyle() {
        COSArray d = (COSArray)this.getCOSObject().getDictionaryObject(COSName.D);
        if (d == null) {
            d = new COSArray();
            d.add(COSInteger.THREE);
            this.getCOSObject().setItem(COSName.D, d);
        }
        return new PDLineDashPattern(d, 0);
    }
}
