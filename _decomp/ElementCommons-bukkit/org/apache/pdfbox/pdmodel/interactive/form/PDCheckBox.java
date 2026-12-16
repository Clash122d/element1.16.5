// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.Iterator;
import java.util.Set;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceEntry;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;

public final class PDCheckBox extends PDButton
{
    public PDCheckBox(final PDAcroForm acroForm) {
        super(acroForm);
    }
    
    PDCheckBox(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }
    
    public boolean isChecked() {
        return this.getValue().compareTo(this.getOnValue()) == 0;
    }
    
    public void check() throws IOException {
        this.setValue(this.getOnValue());
    }
    
    public void unCheck() throws IOException {
        this.setValue(COSName.Off.getName());
    }
    
    public String getOnValue() {
        final PDAnnotationWidget widget = this.getWidgets().get(0);
        final PDAppearanceDictionary apDictionary = widget.getAppearance();
        String onValue = "";
        if (apDictionary != null) {
            final PDAppearanceEntry normalAppearance = apDictionary.getNormalAppearance();
            if (normalAppearance != null) {
                final Set<COSName> entries = normalAppearance.getSubDictionary().keySet();
                for (final COSName entry : entries) {
                    if (COSName.Off.compareTo(entry) != 0) {
                        onValue = entry.getName();
                    }
                }
            }
        }
        return onValue;
    }
}
