// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDMeasureDictionary implements COSObjectable
{
    public static final String TYPE = "Measure";
    private final COSDictionary measureDictionary;
    
    protected PDMeasureDictionary() {
        this.measureDictionary = new COSDictionary();
        this.getCOSObject().setName(COSName.TYPE, "Measure");
    }
    
    public PDMeasureDictionary(final COSDictionary dictionary) {
        this.measureDictionary = dictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.measureDictionary;
    }
    
    public String getType() {
        return "Measure";
    }
    
    public String getSubtype() {
        return this.getCOSObject().getNameAsString(COSName.SUBTYPE, "RL");
    }
    
    protected void setSubtype(final String subtype) {
        this.getCOSObject().setName(COSName.SUBTYPE, subtype);
    }
}
