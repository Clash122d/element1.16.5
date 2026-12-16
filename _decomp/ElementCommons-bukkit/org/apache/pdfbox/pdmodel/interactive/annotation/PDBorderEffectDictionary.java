// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDBorderEffectDictionary implements COSObjectable
{
    public static final String STYLE_SOLID = "S";
    public static final String STYLE_CLOUDY = "C";
    private final COSDictionary dictionary;
    
    public PDBorderEffectDictionary() {
        this.dictionary = new COSDictionary();
    }
    
    public PDBorderEffectDictionary(final COSDictionary dict) {
        this.dictionary = dict;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public void setIntensity(final float i) {
        this.getCOSObject().setFloat("I", i);
    }
    
    public float getIntensity() {
        return this.getCOSObject().getFloat("I", 0.0f);
    }
    
    public void setStyle(final String s) {
        this.getCOSObject().setName("S", s);
    }
    
    public String getStyle() {
        return this.getCOSObject().getNameAsString("S", "S");
    }
}
