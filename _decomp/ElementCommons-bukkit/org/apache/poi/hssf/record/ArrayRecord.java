// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.hssf.util.CellRangeAddress8Bit;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.ss.formula.Formula;

public final class ArrayRecord extends SharedValueRecordBase
{
    public static final short sid = 545;
    private static final int OPT_ALWAYS_RECALCULATE = 1;
    private static final int OPT_CALCULATE_ON_OPEN = 2;
    private int _options;
    private int _field3notUsed;
    private Formula _formula;
    
    public ArrayRecord(final ArrayRecord other) {
        super(other);
        this._options = other._options;
        this._field3notUsed = other._field3notUsed;
        this._formula = ((other._formula == null) ? null : other._formula.copy());
    }
    
    public ArrayRecord(final RecordInputStream in) {
        super(in);
        this._options = in.readUShort();
        this._field3notUsed = in.readInt();
        final int formulaTokenLen = in.readUShort();
        final int totalFormulaLen = in.available();
        this._formula = Formula.read(formulaTokenLen, in, totalFormulaLen);
    }
    
    public ArrayRecord(final Formula formula, final CellRangeAddress8Bit range) {
        super(range);
        this._options = 0;
        this._field3notUsed = 0;
        this._formula = formula;
    }
    
    public boolean isAlwaysRecalculate() {
        return (this._options & 0x1) != 0x0;
    }
    
    public boolean isCalculateOnOpen() {
        return (this._options & 0x2) != 0x0;
    }
    
    public Ptg[] getFormulaTokens() {
        return this._formula.getTokens();
    }
    
    @Override
    protected int getExtraDataSize() {
        return 6 + this._formula.getEncodedSize();
    }
    
    @Override
    protected void serializeExtraData(final LittleEndianOutput out) {
        out.writeShort(this._options);
        out.writeInt(this._field3notUsed);
        this._formula.serialize(out);
    }
    
    @Override
    public short getSid() {
        return 545;
    }
    
    @Override
    public ArrayRecord copy() {
        return new ArrayRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.ARRAY;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("range", this::getRange, "options", () -> this._options, "notUsed", () -> this._field3notUsed, "formula", () -> this._formula);
    }
}
