// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class GridsetRecord extends StandardRecord
{
    public static final short sid = 130;
    private short field_1_gridset_flag;
    
    public GridsetRecord() {
    }
    
    public GridsetRecord(final GridsetRecord other) {
        super(other);
        this.field_1_gridset_flag = other.field_1_gridset_flag;
    }
    
    public GridsetRecord(final RecordInputStream in) {
        this.field_1_gridset_flag = in.readShort();
    }
    
    public void setGridset(final boolean gridset) {
        if (gridset) {
            this.field_1_gridset_flag = 1;
        }
        else {
            this.field_1_gridset_flag = 0;
        }
    }
    
    public boolean getGridset() {
        return this.field_1_gridset_flag == 1;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_gridset_flag);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 130;
    }
    
    @Override
    public GridsetRecord copy() {
        return new GridsetRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.GRIDSET;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("gridset", this::getGridset);
    }
}
