// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class VCenterRecord extends StandardRecord
{
    public static final short sid = 132;
    private int field_1_vcenter;
    
    public VCenterRecord() {
    }
    
    public VCenterRecord(final VCenterRecord other) {
        super(other);
        this.field_1_vcenter = other.field_1_vcenter;
    }
    
    public VCenterRecord(final RecordInputStream in) {
        this.field_1_vcenter = in.readShort();
    }
    
    public void setVCenter(final boolean hc) {
        this.field_1_vcenter = (hc ? 1 : 0);
    }
    
    public boolean getVCenter() {
        return this.field_1_vcenter == 1;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_vcenter);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 132;
    }
    
    @Override
    public VCenterRecord copy() {
        return new VCenterRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.V_CENTER;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("vcenter", this::getVCenter);
    }
}
