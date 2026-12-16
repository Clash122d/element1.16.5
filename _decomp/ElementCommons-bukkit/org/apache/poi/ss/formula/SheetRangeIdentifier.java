// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula;

public class SheetRangeIdentifier extends SheetIdentifier
{
    private final NameIdentifier _lastSheetIdentifier;
    
    public SheetRangeIdentifier(final String bookName, final NameIdentifier firstSheetIdentifier, final NameIdentifier lastSheetIdentifier) {
        super(bookName, firstSheetIdentifier);
        this._lastSheetIdentifier = lastSheetIdentifier;
    }
    
    public NameIdentifier getFirstSheetIdentifier() {
        return super.getSheetIdentifier();
    }
    
    public NameIdentifier getLastSheetIdentifier() {
        return this._lastSheetIdentifier;
    }
    
    @Override
    protected void asFormulaString(final StringBuilder sb) {
        super.asFormulaString(sb);
        sb.append(':');
        if (this._lastSheetIdentifier.isQuoted()) {
            sb.append("'").append(this._lastSheetIdentifier.getName()).append("'");
        }
        else {
            sb.append(this._lastSheetIdentifier.getName());
        }
    }
}
