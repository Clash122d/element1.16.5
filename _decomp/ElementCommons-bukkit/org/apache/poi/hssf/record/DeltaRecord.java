// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class DeltaRecord extends StandardRecord
{
    public static final short sid = 16;
    public static final double DEFAULT_VALUE = 0.001;
    private double field_1_max_change;
    
    public DeltaRecord(final double maxChange) {
        this.field_1_max_change = maxChange;
    }
    
    public DeltaRecord(final DeltaRecord other) {
        super(other);
        this.field_1_max_change = other.field_1_max_change;
    }
    
    public DeltaRecord(final RecordInputStream in) {
        this.field_1_max_change = in.readDouble();
    }
    
    public double getMaxChange() {
        return this.field_1_max_change;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeDouble(this.getMaxChange());
    }
    
    @Override
    protected int getDataSize() {
        return 8;
    }
    
    @Override
    public short getSid() {
        return 16;
    }
    
    @Override
    public DeltaRecord copy() {
        return this;
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.DELTA;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("maxChange", this::getMaxChange);
    }
}
