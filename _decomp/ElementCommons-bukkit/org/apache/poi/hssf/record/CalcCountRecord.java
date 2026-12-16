// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class CalcCountRecord extends StandardRecord
{
    public static final short sid = 12;
    private short field_1_iterations;
    
    public CalcCountRecord() {
    }
    
    public CalcCountRecord(final CalcCountRecord other) {
        super(other);
        this.field_1_iterations = other.field_1_iterations;
    }
    
    public CalcCountRecord(final RecordInputStream in) {
        this.field_1_iterations = in.readShort();
    }
    
    public void setIterations(final short iterations) {
        this.field_1_iterations = iterations;
    }
    
    public short getIterations() {
        return this.field_1_iterations;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.getIterations());
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 12;
    }
    
    @Override
    public CalcCountRecord copy() {
        return new CalcCountRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.CALC_COUNT;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("iterations", this::getIterations);
    }
}
