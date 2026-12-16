// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.LittleEndianInput;

public final class TblPtg extends ControlPtg
{
    private static final int SIZE = 5;
    public static final short sid = 2;
    private final int field_1_first_row;
    private final int field_2_first_col;
    
    public TblPtg(final LittleEndianInput in) {
        this.field_1_first_row = in.readUShort();
        this.field_2_first_col = in.readUShort();
    }
    
    @Override
    public void write(final LittleEndianOutput out) {
        out.writeByte(2 + this.getPtgClass());
        out.writeShort(this.field_1_first_row);
        out.writeShort(this.field_2_first_col);
    }
    
    @Override
    public byte getSid() {
        return 2;
    }
    
    @Override
    public int getSize() {
        return 5;
    }
    
    public int getRow() {
        return this.field_1_first_row;
    }
    
    public int getColumn() {
        return this.field_2_first_col;
    }
    
    @Override
    public String toFormulaString() {
        throw new RuntimeException("Table and Arrays are not yet supported");
    }
    
    @Override
    public TblPtg copy() {
        return this;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("row", this::getRow, "column", this::getColumn);
    }
}
