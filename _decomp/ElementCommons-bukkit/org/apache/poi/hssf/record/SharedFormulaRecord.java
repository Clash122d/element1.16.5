// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.ss.formula.SharedFormula;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.hssf.util.CellRangeAddress8Bit;
import org.apache.poi.ss.formula.Formula;

public final class SharedFormulaRecord extends SharedValueRecordBase
{
    public static final short sid = 1212;
    private int field_5_reserved;
    private Formula field_7_parsed_expr;
    
    public SharedFormulaRecord() {
        this(new CellRangeAddress8Bit(0, 0, 0, 0));
    }
    
    public SharedFormulaRecord(final SharedFormulaRecord other) {
        super(other);
        this.field_5_reserved = other.field_5_reserved;
        this.field_7_parsed_expr = ((other.field_7_parsed_expr == null) ? null : other.field_7_parsed_expr.copy());
    }
    
    private SharedFormulaRecord(final CellRangeAddress8Bit range) {
        super(range);
        this.field_7_parsed_expr = Formula.create(Ptg.EMPTY_PTG_ARRAY);
    }
    
    public SharedFormulaRecord(final RecordInputStream in) {
        super(in);
        this.field_5_reserved = in.readShort();
        final int field_6_expression_len = in.readShort();
        final int nAvailableBytes = in.available();
        this.field_7_parsed_expr = Formula.read(field_6_expression_len, in, nAvailableBytes);
    }
    
    @Override
    protected void serializeExtraData(final LittleEndianOutput out) {
        out.writeShort(this.field_5_reserved);
        this.field_7_parsed_expr.serialize(out);
    }
    
    @Override
    protected int getExtraDataSize() {
        return 2 + this.field_7_parsed_expr.getEncodedSize();
    }
    
    @Override
    public short getSid() {
        return 1212;
    }
    
    public Ptg[] getFormulaTokens(final FormulaRecord formula) {
        final int formulaRow = formula.getRow();
        final int formulaColumn = formula.getColumn();
        if (!this.isInRange(formulaRow, formulaColumn)) {
            throw new RuntimeException("Shared Formula Conversion: Coding Error");
        }
        final SharedFormula sf = new SharedFormula(SpreadsheetVersion.EXCEL97);
        return sf.convertSharedFormulas(this.field_7_parsed_expr.getTokens(), formulaRow, formulaColumn);
    }
    
    @Override
    public SharedFormulaRecord copy() {
        return new SharedFormulaRecord(this);
    }
    
    public boolean isFormulaSame(final SharedFormulaRecord other) {
        return this.field_7_parsed_expr.isSame(other.field_7_parsed_expr);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.SHARED_FORMULA;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("range", this::getRange, "reserved", () -> this.field_5_reserved, "formula", () -> this.field_7_parsed_expr);
    }
}
