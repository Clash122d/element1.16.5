// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSBase;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSDictionary;

public abstract class PDVariableText extends PDTerminalField
{
    public static final int QUADDING_LEFT = 0;
    public static final int QUADDING_CENTERED = 1;
    public static final int QUADDING_RIGHT = 2;
    
    PDVariableText(final PDAcroForm acroForm) {
        super(acroForm);
    }
    
    PDVariableText(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }
    
    public String getDefaultAppearance() {
        final COSString defaultAppearance = (COSString)this.getInheritableAttribute(COSName.DA);
        return defaultAppearance.getString();
    }
    
    PDDefaultAppearanceString getDefaultAppearanceString() throws IOException {
        final COSString da = (COSString)this.getInheritableAttribute(COSName.DA);
        final PDResources dr = this.getAcroForm().getDefaultResources();
        return new PDDefaultAppearanceString(da, dr);
    }
    
    public void setDefaultAppearance(final String daValue) {
        this.getCOSObject().setString(COSName.DA, daValue);
    }
    
    public String getDefaultStyleString() {
        final COSString defaultStyleString = (COSString)this.getCOSObject().getDictionaryObject(COSName.DS);
        return defaultStyleString.getString();
    }
    
    public void setDefaultStyleString(final String defaultStyleString) {
        if (defaultStyleString != null) {
            this.getCOSObject().setItem(COSName.DS, new COSString(defaultStyleString));
        }
        else {
            this.getCOSObject().removeItem(COSName.DS);
        }
    }
    
    public int getQ() {
        int retval = 0;
        final COSNumber number = (COSNumber)this.getInheritableAttribute(COSName.Q);
        if (number != null) {
            retval = number.intValue();
        }
        return retval;
    }
    
    public void setQ(final int q) {
        this.getCOSObject().setInt(COSName.Q, q);
    }
    
    public String getRichTextValue() throws IOException {
        return this.getStringOrStream(this.getInheritableAttribute(COSName.RV));
    }
    
    public void setRichTextValue(final String richTextValue) {
        if (richTextValue != null) {
            this.getCOSObject().setItem(COSName.RV, new COSString(richTextValue));
        }
        else {
            this.getCOSObject().removeItem(COSName.RV);
        }
    }
    
    protected final String getStringOrStream(final COSBase base) {
        if (base == null) {
            return "";
        }
        if (base instanceof COSString) {
            return ((COSString)base).getString();
        }
        if (base instanceof COSStream) {
            return ((COSStream)base).toTextString();
        }
        return "";
    }
}
