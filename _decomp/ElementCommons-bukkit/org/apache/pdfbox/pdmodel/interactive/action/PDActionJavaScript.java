// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public class PDActionJavaScript extends PDAction
{
    public static final String SUB_TYPE = "JavaScript";
    
    public PDActionJavaScript() {
        this.setSubType("JavaScript");
    }
    
    public PDActionJavaScript(final String js) {
        this();
        this.setAction(js);
    }
    
    public PDActionJavaScript(final COSDictionary a) {
        super(a);
    }
    
    public final void setAction(final String sAction) {
        this.action.setString(COSName.JS, sAction);
    }
    
    public String getAction() {
        final COSBase base = this.action.getDictionaryObject(COSName.JS);
        if (base instanceof COSString) {
            return ((COSString)base).getString();
        }
        if (base instanceof COSStream) {
            return ((COSStream)base).toTextString();
        }
        return null;
    }
}
