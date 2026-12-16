// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.w3c.dom.Element;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class FDFAnnotationText extends FDFAnnotation
{
    public static final String SUBTYPE = "Text";
    
    public FDFAnnotationText() {
        this.annot.setName(COSName.SUBTYPE, "Text");
    }
    
    public FDFAnnotationText(final COSDictionary a) {
        super(a);
    }
    
    public FDFAnnotationText(final Element element) throws IOException {
        super(element);
        this.annot.setName(COSName.SUBTYPE, "Text");
        final String icon = element.getAttribute("icon");
        if (icon != null && !icon.isEmpty()) {
            this.setIcon(element.getAttribute("icon"));
        }
        final String state = element.getAttribute("state");
        if (state != null && !state.isEmpty()) {
            final String statemodel = element.getAttribute("statemodel");
            if (statemodel != null && !statemodel.isEmpty()) {
                this.setState(element.getAttribute("state"));
                this.setStateModel(element.getAttribute("statemodel"));
            }
        }
    }
    
    public void setIcon(final String icon) {
        this.annot.setName(COSName.NAME, icon);
    }
    
    public String getIcon() {
        return this.annot.getNameAsString(COSName.NAME, "Note");
    }
    
    public String getState() {
        return this.annot.getString(COSName.STATE);
    }
    
    public void setState(final String state) {
        this.annot.setString(COSName.STATE, state);
    }
    
    public String getStateModel() {
        return this.annot.getString(COSName.STATE_MODEL);
    }
    
    public void setStateModel(final String stateModel) {
        this.annot.setString(COSName.STATE_MODEL, stateModel);
    }
}
