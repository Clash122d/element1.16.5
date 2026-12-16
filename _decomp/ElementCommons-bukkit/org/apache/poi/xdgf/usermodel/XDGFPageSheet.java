// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xdgf.usermodel;

import com.microsoft.schemas.office.visio.x2012.main.SheetType;
import com.microsoft.schemas.office.visio.x2012.main.PageSheetType;

public class XDGFPageSheet extends XDGFSheet
{
    PageSheetType _pageSheet;
    
    public XDGFPageSheet(final PageSheetType sheet, final XDGFDocument document) {
        super(sheet, document);
        this._pageSheet = sheet;
    }
    
    @Override
    PageSheetType getXmlObject() {
        return this._pageSheet;
    }
}
