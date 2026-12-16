// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;

public class PDActionHide extends PDAction
{
    public static final String SUB_TYPE = "Hide";
    
    public PDActionHide() {
        this.setSubType("Hide");
    }
    
    public PDActionHide(final COSDictionary a) {
        super(a);
    }
    
    public COSBase getT() {
        return this.action.getDictionaryObject(COSName.T);
    }
    
    public void setT(final COSBase t) {
        this.action.setItem(COSName.T, t);
    }
    
    public boolean getH() {
        return this.action.getBoolean(COSName.H, true);
    }
    
    public void setH(final boolean h) {
        this.action.setItem(COSName.H, COSBoolean.getBoolean(h));
    }
}
