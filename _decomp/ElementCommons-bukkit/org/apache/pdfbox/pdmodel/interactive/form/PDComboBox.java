// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public final class PDComboBox extends PDChoice
{
    private static final int FLAG_EDIT = 262144;
    
    public PDComboBox(final PDAcroForm acroForm) {
        super(acroForm);
        this.setCombo(true);
    }
    
    PDComboBox(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }
    
    public boolean isEdit() {
        return this.getCOSObject().getFlag(COSName.FF, 262144);
    }
    
    public void setEdit(final boolean edit) {
        this.getCOSObject().setFlag(COSName.FF, 262144, edit);
    }
    
    @Override
    void constructAppearances() throws IOException {
        final AppearanceGeneratorHelper apHelper = new AppearanceGeneratorHelper(this);
        final List<String> values = this.getValue();
        if (!values.isEmpty()) {
            apHelper.setAppearanceValue(values.get(0));
        }
        else {
            apHelper.setAppearanceValue("");
        }
    }
}
