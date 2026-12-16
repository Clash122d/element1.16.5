// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.ss.formula.SheetRangeAndWorkbookIndexFormatter;
import org.apache.poi.ss.formula.SheetRangeIdentifier;
import org.apache.poi.ss.util.AreaReference;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.ss.formula.SheetIdentifier;

public final class Area3DPxg extends AreaPtgBase implements Pxg3D
{
    private int externalWorkbookNumber;
    private String firstSheetName;
    private String lastSheetName;
    
    public Area3DPxg(final Area3DPxg other) {
        super(other);
        this.externalWorkbookNumber = -1;
        this.externalWorkbookNumber = other.externalWorkbookNumber;
        this.firstSheetName = other.firstSheetName;
        this.lastSheetName = other.lastSheetName;
    }
    
    public Area3DPxg(final int externalWorkbookNumber, final SheetIdentifier sheetName, final String arearef) {
        this(externalWorkbookNumber, sheetName, new AreaReference(arearef, SpreadsheetVersion.EXCEL2007));
    }
    
    public Area3DPxg(final int externalWorkbookNumber, final SheetIdentifier sheetName, final AreaReference arearef) {
        super(arearef);
        this.externalWorkbookNumber = -1;
        this.externalWorkbookNumber = externalWorkbookNumber;
        this.firstSheetName = sheetName.getSheetIdentifier().getName();
        if (sheetName instanceof SheetRangeIdentifier) {
            this.lastSheetName = ((SheetRangeIdentifier)sheetName).getLastSheetIdentifier().getName();
        }
        else {
            this.lastSheetName = null;
        }
    }
    
    public Area3DPxg(final SheetIdentifier sheetName, final String arearef) {
        this(sheetName, new AreaReference(arearef, SpreadsheetVersion.EXCEL2007));
    }
    
    public Area3DPxg(final SheetIdentifier sheetName, final AreaReference arearef) {
        this(-1, sheetName, arearef);
    }
    
    @Override
    public int getExternalWorkbookNumber() {
        return this.externalWorkbookNumber;
    }
    
    @Override
    public String getSheetName() {
        return this.firstSheetName;
    }
    
    @Override
    public String getLastSheetName() {
        return this.lastSheetName;
    }
    
    @Override
    public void setSheetName(final String sheetName) {
        this.firstSheetName = sheetName;
    }
    
    @Override
    public void setLastSheetName(final String sheetName) {
        this.lastSheetName = sheetName;
    }
    
    public String format2DRefAsString() {
        return this.formatReferenceAsString();
    }
    
    @Override
    public String toFormulaString() {
        final StringBuilder sb = new StringBuilder(64);
        SheetRangeAndWorkbookIndexFormatter.format(sb, this.externalWorkbookNumber, this.firstSheetName, this.lastSheetName);
        sb.append('!');
        sb.append(this.formatReferenceAsString());
        return sb.toString();
    }
    
    @Override
    public byte getSid() {
        return -1;
    }
    
    @Override
    public int getSize() {
        return 1;
    }
    
    @Override
    public void write(final LittleEndianOutput out) {
        throw new IllegalStateException("XSSF-only Ptg, should not be serialised");
    }
    
    @Override
    public Area3DPxg copy() {
        return new Area3DPxg(this);
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("base", () -> super.getGenericProperties(), "externalWorkbookNumber", this::getExternalWorkbookNumber, "sheetName", this::getSheetName, "lastSheetName", this::getLastSheetName);
    }
}
