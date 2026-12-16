// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField;
import org.apache.pdfbox.pdmodel.interactive.action.PDAnnotationAdditionalActions;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDAnnotationWidget extends PDAnnotation
{
    public static final String SUB_TYPE = "Widget";
    
    public PDAnnotationWidget() {
        this.getCOSObject().setName(COSName.SUBTYPE, "Widget");
    }
    
    public PDAnnotationWidget(final COSDictionary field) {
        super(field);
        this.getCOSObject().setName(COSName.SUBTYPE, "Widget");
    }
    
    public String getHighlightingMode() {
        return this.getCOSObject().getNameAsString(COSName.H, "I");
    }
    
    public void setHighlightingMode(final String highlightingMode) {
        if (highlightingMode == null || "N".equals(highlightingMode) || "I".equals(highlightingMode) || "O".equals(highlightingMode) || "P".equals(highlightingMode) || "T".equals(highlightingMode)) {
            this.getCOSObject().setName(COSName.H, highlightingMode);
            return;
        }
        throw new IllegalArgumentException("Valid values for highlighting mode are 'N', 'N', 'O', 'P' or 'T'");
    }
    
    public PDAppearanceCharacteristicsDictionary getAppearanceCharacteristics() {
        final COSBase mk = this.getCOSObject().getDictionaryObject(COSName.MK);
        if (mk instanceof COSDictionary) {
            return new PDAppearanceCharacteristicsDictionary((COSDictionary)mk);
        }
        return null;
    }
    
    public void setAppearanceCharacteristics(final PDAppearanceCharacteristicsDictionary appearanceCharacteristics) {
        this.getCOSObject().setItem(COSName.MK, appearanceCharacteristics);
    }
    
    public PDAction getAction() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.A);
        if (base instanceof COSDictionary) {
            return PDActionFactory.createAction((COSDictionary)base);
        }
        return null;
    }
    
    public void setAction(final PDAction action) {
        this.getCOSObject().setItem(COSName.A, action);
    }
    
    public PDAnnotationAdditionalActions getActions() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.AA);
        if (base instanceof COSDictionary) {
            return new PDAnnotationAdditionalActions((COSDictionary)base);
        }
        return null;
    }
    
    public void setActions(final PDAnnotationAdditionalActions actions) {
        this.getCOSObject().setItem(COSName.AA, actions);
    }
    
    public void setBorderStyle(final PDBorderStyleDictionary bs) {
        this.getCOSObject().setItem(COSName.BS, bs);
    }
    
    public PDBorderStyleDictionary getBorderStyle() {
        final COSBase bs = this.getCOSObject().getDictionaryObject(COSName.BS);
        if (bs instanceof COSDictionary) {
            return new PDBorderStyleDictionary((COSDictionary)bs);
        }
        return null;
    }
    
    public void setParent(final PDTerminalField field) {
        if (this.getCOSObject().equals(field.getCOSObject())) {
            throw new IllegalArgumentException("setParent() is not to be called for a field that shares a dictionary with its only widget");
        }
        this.getCOSObject().setItem(COSName.PARENT, field);
    }
}
