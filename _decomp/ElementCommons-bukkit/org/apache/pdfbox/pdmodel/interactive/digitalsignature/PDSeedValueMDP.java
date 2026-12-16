// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDSeedValueMDP
{
    private final COSDictionary dictionary;
    
    public PDSeedValueMDP() {
        (this.dictionary = new COSDictionary()).setDirect(true);
    }
    
    public PDSeedValueMDP(final COSDictionary dict) {
        (this.dictionary = dict).setDirect(true);
    }
    
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public int getP() {
        return this.dictionary.getInt(COSName.P);
    }
    
    public void setP(final int p) {
        if (p < 0 || p > 3) {
            throw new IllegalArgumentException("Only values between 0 and 3 nare allowed.");
        }
        this.dictionary.setInt(COSName.P, p);
    }
}
