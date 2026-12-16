// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public final class PDListBox extends PDChoice
{
    public PDListBox(final PDAcroForm acroForm) {
        super(acroForm);
    }
    
    PDListBox(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }
    
    public int getTopIndex() {
        return this.getCOSObject().getInt(COSName.TI, 0);
    }
    
    public void setTopIndex(final Integer topIndex) {
        if (topIndex != null) {
            this.getCOSObject().setInt(COSName.TI, topIndex);
        }
        else {
            this.getCOSObject().removeItem(COSName.TI);
        }
    }
    
    @Override
    void constructAppearances() throws IOException {
        final AppearanceGeneratorHelper apHelper = new AppearanceGeneratorHelper(this);
        apHelper.setAppearanceValue("");
    }
}
