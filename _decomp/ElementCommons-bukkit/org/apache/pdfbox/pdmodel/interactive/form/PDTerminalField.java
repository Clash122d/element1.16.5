// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.Iterator;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDFormFieldAdditionalActions;
import org.apache.pdfbox.cos.COSDictionary;

public abstract class PDTerminalField extends PDField
{
    protected PDTerminalField(final PDAcroForm acroForm) {
        super(acroForm);
    }
    
    PDTerminalField(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }
    
    public void setActions(final PDFormFieldAdditionalActions actions) {
        this.getCOSObject().setItem(COSName.AA, actions);
    }
    
    @Override
    public int getFieldFlags() {
        int retval = 0;
        final COSInteger ff = (COSInteger)this.getCOSObject().getDictionaryObject(COSName.FF);
        if (ff != null) {
            retval = ff.intValue();
        }
        else if (this.getParent() != null) {
            retval = this.getParent().getFieldFlags();
        }
        return retval;
    }
    
    @Override
    public String getFieldType() {
        String fieldType = this.getCOSObject().getNameAsString(COSName.FT);
        if (fieldType == null && this.getParent() != null) {
            fieldType = this.getParent().getFieldType();
        }
        return fieldType;
    }
    
    public void importFDF(final FDFField fdfField) throws IOException {
        super.importFDF(fdfField);
        final PDAnnotationWidget widget = this.getWidgets().get(0);
        if (widget != null) {
            int annotFlags = widget.getAnnotationFlags();
            final Integer f = fdfField.getWidgetFieldFlags();
            if (f != null) {
                widget.setAnnotationFlags(f);
            }
            else {
                final Integer setF = fdfField.getSetWidgetFieldFlags();
                if (setF != null) {
                    annotFlags |= setF;
                    widget.setAnnotationFlags(annotFlags);
                }
                final Integer clrF = fdfField.getClearWidgetFieldFlags();
                if (clrF != null) {
                    int clrFValue = clrF;
                    clrFValue = (int)((long)clrFValue ^ 0xFFFFFFFFL);
                    annotFlags &= clrFValue;
                    widget.setAnnotationFlags(annotFlags);
                }
            }
        }
    }
    
    @Override
    FDFField exportFDF() throws IOException {
        final FDFField fdfField = new FDFField();
        fdfField.setPartialFieldName(this.getPartialName());
        fdfField.setValue(this.getCOSObject().getDictionaryObject(COSName.V));
        return fdfField;
    }
    
    @Override
    public List<PDAnnotationWidget> getWidgets() {
        final List<PDAnnotationWidget> widgets = new ArrayList<PDAnnotationWidget>();
        final COSArray kids = (COSArray)this.getCOSObject().getDictionaryObject(COSName.KIDS);
        if (kids == null) {
            widgets.add(new PDAnnotationWidget(this.getCOSObject()));
        }
        else if (kids.size() > 0) {
            for (int i = 0; i < kids.size(); ++i) {
                final COSBase kid = kids.getObject(i);
                if (kid instanceof COSDictionary) {
                    widgets.add(new PDAnnotationWidget((COSDictionary)kid));
                }
            }
        }
        return widgets;
    }
    
    public void setWidgets(final List<PDAnnotationWidget> children) {
        final COSArray kidsArray = COSArrayList.converterToCOSArray(children);
        this.getCOSObject().setItem(COSName.KIDS, kidsArray);
        for (final PDAnnotationWidget widget : children) {
            widget.getCOSObject().setItem(COSName.PARENT, this);
        }
    }
    
    @Deprecated
    public PDAnnotationWidget getWidget() {
        return this.getWidgets().get(0);
    }
    
    protected final void applyChange() throws IOException {
        if (!this.getAcroForm().getNeedAppearances()) {
            this.constructAppearances();
        }
    }
    
    abstract void constructAppearances() throws IOException;
}
