// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;

public class PDActionResetForm extends PDAction
{
    public static final String SUB_TYPE = "ResetForm";
    
    public PDActionResetForm() {
        this.setSubType("ResetForm");
    }
    
    public PDActionResetForm(final COSDictionary a) {
        super(a);
    }
    
    public COSArray getFields() {
        final COSBase retval = this.action.getDictionaryObject(COSName.FIELDS);
        return (retval instanceof COSArray) ? ((COSArray)retval) : null;
    }
    
    public void setFields(final COSArray array) {
        this.action.setItem(COSName.FIELDS, array);
    }
    
    public int getFlags() {
        return this.action.getInt(COSName.FLAGS, 0);
    }
    
    public void setFlags(final int flags) {
        this.action.setInt(COSName.FLAGS, flags);
    }
}
