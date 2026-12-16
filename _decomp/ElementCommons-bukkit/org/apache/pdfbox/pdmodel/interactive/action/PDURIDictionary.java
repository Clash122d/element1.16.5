// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDURIDictionary implements COSObjectable
{
    private final COSDictionary uriDictionary;
    
    public PDURIDictionary() {
        this.uriDictionary = new COSDictionary();
    }
    
    public PDURIDictionary(final COSDictionary dictionary) {
        this.uriDictionary = dictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.uriDictionary;
    }
    
    public String getBase() {
        return this.getCOSObject().getString("Base");
    }
    
    public void setBase(final String base) {
        this.getCOSObject().setString("Base", base);
    }
}
