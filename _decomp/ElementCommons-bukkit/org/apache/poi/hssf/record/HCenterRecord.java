// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class HCenterRecord extends StandardRecord
{
    public static final short sid = 131;
    private short field_1_hcenter;
    
    public HCenterRecord() {
    }
    
    public HCenterRecord(final HCenterRecord other) {
        super(other);
        this.field_1_hcenter = other.field_1_hcenter;
    }
    
    public HCenterRecord(final RecordInputStream in) {
        this.field_1_hcenter = in.readShort();
    }
    
    public void setHCenter(final boolean hc) {
        this.field_1_hcenter = (short)(hc ? 1 : 0);
    }
    
    public boolean getHCenter() {
        return this.field_1_hcenter == 1;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_hcenter);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 131;
    }
    
    @Override
    public HCenterRecord copy() {
        return new HCenterRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.H_CENTER;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("hcenter", this::getHCenter);
    }
}
