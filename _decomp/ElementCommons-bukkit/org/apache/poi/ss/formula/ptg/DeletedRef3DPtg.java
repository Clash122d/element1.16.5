// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.ss.usermodel.FormulaError;
import org.apache.poi.ss.formula.FormulaRenderingWorkbook;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.ss.formula.WorkbookDependentFormula;

public final class DeletedRef3DPtg extends OperandPtg implements WorkbookDependentFormula
{
    public static final byte sid = 60;
    private final int field_1_index_extern_sheet;
    private final int unused1;
    
    public DeletedRef3DPtg(final LittleEndianInput in) {
        this.field_1_index_extern_sheet = in.readUShort();
        this.unused1 = in.readInt();
    }
    
    public DeletedRef3DPtg(final int externSheetIndex) {
        this.field_1_index_extern_sheet = externSheetIndex;
        this.unused1 = 0;
    }
    
    @Override
    public String toFormulaString(final FormulaRenderingWorkbook book) {
        return ExternSheetNameResolver.prependSheetName(book, this.field_1_index_extern_sheet, FormulaError.REF.getString());
    }
    
    @Override
    public String toFormulaString() {
        throw new RuntimeException("3D references need a workbook to determine formula text");
    }
    
    @Override
    public byte getDefaultOperandClass() {
        return 0;
    }
    
    @Override
    public byte getSid() {
        return 60;
    }
    
    @Override
    public int getSize() {
        return 7;
    }
    
    @Override
    public void write(final LittleEndianOutput out) {
        out.writeByte(60 + this.getPtgClass());
        out.writeShort(this.field_1_index_extern_sheet);
        out.writeInt(this.unused1);
    }
    
    @Override
    public DeletedRef3DPtg copy() {
        return this;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("externSheetIndex", () -> this.field_1_index_extern_sheet, "unused1", () -> this.unused1);
    }
}
