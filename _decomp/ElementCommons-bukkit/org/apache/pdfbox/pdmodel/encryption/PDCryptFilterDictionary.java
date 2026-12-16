// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDCryptFilterDictionary implements COSObjectable
{
    protected COSDictionary cryptFilterDictionary;
    
    public PDCryptFilterDictionary() {
        this.cryptFilterDictionary = null;
        this.cryptFilterDictionary = new COSDictionary();
    }
    
    public PDCryptFilterDictionary(final COSDictionary d) {
        this.cryptFilterDictionary = null;
        this.cryptFilterDictionary = d;
    }
    
    @Deprecated
    public COSDictionary getCOSDictionary() {
        return this.cryptFilterDictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.cryptFilterDictionary;
    }
    
    public void setLength(final int length) {
        this.cryptFilterDictionary.setInt(COSName.LENGTH, length);
    }
    
    public int getLength() {
        return this.cryptFilterDictionary.getInt(COSName.LENGTH, 40);
    }
    
    public void setCryptFilterMethod(final COSName cfm) {
        this.cryptFilterDictionary.setItem(COSName.CFM, cfm);
    }
    
    public COSName getCryptFilterMethod() {
        return (COSName)this.cryptFilterDictionary.getDictionaryObject(COSName.CFM);
    }
}
