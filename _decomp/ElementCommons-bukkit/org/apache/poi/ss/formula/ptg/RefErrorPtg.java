// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.ss.usermodel.FormulaError;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.LittleEndianInput;

public final class RefErrorPtg extends OperandPtg
{
    private static final int SIZE = 5;
    public static final byte sid = 42;
    private int field_1_reserved;
    
    public RefErrorPtg() {
        this.field_1_reserved = 0;
    }
    
    public RefErrorPtg(final RefErrorPtg other) {
        super(other);
        this.field_1_reserved = other.field_1_reserved;
    }
    
    public RefErrorPtg(final LittleEndianInput in) {
        this.field_1_reserved = in.readInt();
    }
    
    @Override
    public void write(final LittleEndianOutput out) {
        out.writeByte(42 + this.getPtgClass());
        out.writeInt(this.field_1_reserved);
    }
    
    @Override
    public byte getSid() {
        return 42;
    }
    
    @Override
    public int getSize() {
        return 5;
    }
    
    @Override
    public String toFormulaString() {
        return FormulaError.REF.getString();
    }
    
    @Override
    public byte getDefaultOperandClass() {
        return 0;
    }
    
    @Override
    public RefErrorPtg copy() {
        return new RefErrorPtg(this);
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("reserved", () -> this.field_1_reserved);
    }
}
