// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSeedValue;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDSignatureField extends PDTerminalField
{
    private static final Log LOG;
    
    public PDSignatureField(final PDAcroForm acroForm) throws IOException {
        super(acroForm);
        this.getCOSObject().setItem(COSName.FT, COSName.SIG);
        this.getWidgets().get(0).setLocked(true);
        this.getWidgets().get(0).setPrinted(true);
        this.setPartialName(this.generatePartialName());
    }
    
    PDSignatureField(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }
    
    private String generatePartialName() {
        final String fieldName = "Signature";
        final Set<String> nameSet = new HashSet<String>();
        for (final PDField field : this.getAcroForm().getFieldTree()) {
            nameSet.add(field.getPartialName());
        }
        int i;
        for (i = 1; nameSet.contains(fieldName + i); ++i) {}
        return fieldName + i;
    }
    
    @Deprecated
    public void setSignature(final PDSignature value) throws IOException {
        this.setValue(value);
    }
    
    public PDSignature getSignature() {
        return this.getValue();
    }
    
    public void setValue(final PDSignature value) throws IOException {
        this.getCOSObject().setItem(COSName.V, value);
        this.applyChange();
    }
    
    @Override
    public void setValue(final String value) {
        throw new UnsupportedOperationException("Signature fields don't support setting the value as String - use setValue(PDSignature value) instead");
    }
    
    public void setDefaultValue(final PDSignature value) throws IOException {
        this.getCOSObject().setItem(COSName.DV, value);
    }
    
    public PDSignature getValue() {
        final COSBase value = this.getCOSObject().getDictionaryObject(COSName.V);
        if (value instanceof COSDictionary) {
            return new PDSignature((COSDictionary)value);
        }
        return null;
    }
    
    public PDSignature getDefaultValue() {
        final COSBase value = this.getCOSObject().getDictionaryObject(COSName.DV);
        if (value == null) {
            return null;
        }
        return new PDSignature((COSDictionary)value);
    }
    
    @Override
    public String getValueAsString() {
        final PDSignature signature = this.getValue();
        return (signature != null) ? signature.toString() : "";
    }
    
    public PDSeedValue getSeedValue() {
        final COSDictionary dict = (COSDictionary)this.getCOSObject().getDictionaryObject(COSName.SV);
        PDSeedValue sv = null;
        if (dict != null) {
            sv = new PDSeedValue(dict);
        }
        return sv;
    }
    
    public void setSeedValue(final PDSeedValue sv) {
        if (sv != null) {
            this.getCOSObject().setItem(COSName.SV, sv);
        }
    }
    
    @Override
    void constructAppearances() throws IOException {
        final PDAnnotationWidget widget = this.getWidgets().get(0);
        if (widget != null) {
            if (widget.getRectangle() == null || (widget.getRectangle().getHeight() == 0.0f && widget.getRectangle().getWidth() == 0.0f) || widget.isNoView() || widget.isHidden()) {
                return;
            }
            PDSignatureField.LOG.warn("Appearance generation for signature fields not implemented here. You need to generate/update that manually, see the CreateVisibleSignature*.java files in the examples subproject of the source code download");
        }
    }
    
    static {
        LOG = LogFactory.getLog(PDSignatureField.class);
    }
}
