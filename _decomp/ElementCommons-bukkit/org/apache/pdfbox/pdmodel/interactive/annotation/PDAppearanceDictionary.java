// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDAppearanceDictionary implements COSObjectable
{
    private final COSDictionary dictionary;
    
    public PDAppearanceDictionary() {
        (this.dictionary = new COSDictionary()).setItem(COSName.N, new COSDictionary());
    }
    
    public PDAppearanceDictionary(final COSDictionary dictionary) {
        this.dictionary = dictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public PDAppearanceEntry getNormalAppearance() {
        final COSBase entry = this.dictionary.getDictionaryObject(COSName.N);
        if (entry instanceof COSDictionary) {
            return new PDAppearanceEntry(entry);
        }
        return null;
    }
    
    public void setNormalAppearance(final PDAppearanceEntry entry) {
        this.dictionary.setItem(COSName.N, entry);
    }
    
    public void setNormalAppearance(final PDAppearanceStream ap) {
        this.dictionary.setItem(COSName.N, ap);
    }
    
    public PDAppearanceEntry getRolloverAppearance() {
        final COSBase entry = this.dictionary.getDictionaryObject(COSName.R);
        if (entry instanceof COSDictionary) {
            return new PDAppearanceEntry(entry);
        }
        return this.getNormalAppearance();
    }
    
    public void setRolloverAppearance(final PDAppearanceEntry entry) {
        this.dictionary.setItem(COSName.R, entry);
    }
    
    public void setRolloverAppearance(final PDAppearanceStream ap) {
        this.dictionary.setItem(COSName.R, ap);
    }
    
    public PDAppearanceEntry getDownAppearance() {
        final COSBase entry = this.dictionary.getDictionaryObject(COSName.D);
        if (entry instanceof COSDictionary) {
            return new PDAppearanceEntry(entry);
        }
        return this.getNormalAppearance();
    }
    
    public void setDownAppearance(final PDAppearanceEntry entry) {
        this.dictionary.setItem(COSName.D, entry);
    }
    
    public void setDownAppearance(final PDAppearanceStream ap) {
        this.dictionary.setItem(COSName.D, ap);
    }
}
