// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xwpf.usermodel;

import java.math.RoundingMode;
import org.apache.poi.util.Units;
import org.apache.poi.ooxml.util.POIXMLUnits;
import org.apache.poi.util.Removal;
import java.math.BigDecimal;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;

public class XWPFDefaultRunStyle
{
    private CTRPr rpr;
    
    public XWPFDefaultRunStyle(final CTRPr rpr) {
        this.rpr = rpr;
    }
    
    protected CTRPr getRPr() {
        return this.rpr;
    }
    
    @Deprecated
    @Removal(version = "6.0.0")
    public int getFontSize() {
        final BigDecimal bd = this.getFontSizeAsBigDecimal(0);
        return (bd == null) ? -1 : bd.intValue();
    }
    
    public Double getFontSizeAsDouble() {
        final BigDecimal bd = this.getFontSizeAsBigDecimal(1);
        return (bd == null) ? null : Double.valueOf(bd.doubleValue());
    }
    
    private BigDecimal getFontSizeAsBigDecimal(final int scale) {
        return (this.rpr != null && this.rpr.sizeOfSzArray() > 0) ? BigDecimal.valueOf(Units.toPoints(POIXMLUnits.parseLength(this.rpr.getSzArray(0).xgetVal()))).divide(BigDecimal.valueOf(4L), scale, RoundingMode.HALF_UP) : null;
    }
}
