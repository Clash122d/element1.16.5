// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDSeedValueTimeStamp
{
    private final COSDictionary dictionary;
    
    public PDSeedValueTimeStamp() {
        (this.dictionary = new COSDictionary()).setDirect(true);
    }
    
    public PDSeedValueTimeStamp(final COSDictionary dict) {
        (this.dictionary = dict).setDirect(true);
    }
    
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public String getURL() {
        return this.dictionary.getString(COSName.URL);
    }
    
    public void setURL(final String url) {
        this.dictionary.setString(COSName.URL, url);
    }
    
    public boolean isTimestampRequired() {
        return this.dictionary.getInt(COSName.FT, 0) != 0;
    }
    
    public void setTimestampRequired(final boolean flag) {
        this.dictionary.setInt(COSName.FT, flag ? 1 : 0);
    }
}
