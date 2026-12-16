// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDAnnotationPopup extends PDAnnotation
{
    public static final String SUB_TYPE = "Popup";
    
    public PDAnnotationPopup() {
        this.getCOSObject().setName(COSName.SUBTYPE, "Popup");
    }
    
    public PDAnnotationPopup(final COSDictionary field) {
        super(field);
    }
    
    public void setOpen(final boolean open) {
        this.getCOSObject().setBoolean("Open", open);
    }
    
    public boolean getOpen() {
        return this.getCOSObject().getBoolean("Open", false);
    }
    
    public void setParent(final PDAnnotationMarkup annot) {
        this.getCOSObject().setItem(COSName.PARENT, annot.getCOSObject());
    }
    
    public PDAnnotationMarkup getParent() {
        PDAnnotationMarkup am = null;
        try {
            am = (PDAnnotationMarkup)PDAnnotation.createAnnotation(this.getCOSObject().getDictionaryObject(COSName.PARENT, COSName.P));
        }
        catch (final IOException ex) {}
        return am;
    }
}
