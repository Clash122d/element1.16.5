// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.chart;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.hssf.record.HSSFRecordTypes;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.hssf.record.StandardRecord;

public final class UnitsRecord extends StandardRecord
{
    public static final short sid = 4097;
    private short field_1_units;
    
    public UnitsRecord() {
    }
    
    public UnitsRecord(final UnitsRecord other) {
        super(other);
        this.field_1_units = other.field_1_units;
    }
    
    public UnitsRecord(final RecordInputStream in) {
        this.field_1_units = in.readShort();
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_units);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 4097;
    }
    
    @Override
    public UnitsRecord copy() {
        return new UnitsRecord(this);
    }
    
    public short getUnits() {
        return this.field_1_units;
    }
    
    public void setUnits(final short field_1_units) {
        this.field_1_units = field_1_units;
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.UNITS;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("units", this::getUnits);
    }
}
