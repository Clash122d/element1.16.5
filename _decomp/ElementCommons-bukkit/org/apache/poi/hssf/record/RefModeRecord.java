// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class RefModeRecord extends StandardRecord
{
    public static final short sid = 15;
    public static final short USE_A1_MODE = 1;
    public static final short USE_R1C1_MODE = 0;
    private short field_1_mode;
    
    public RefModeRecord() {
    }
    
    public RefModeRecord(final RefModeRecord other) {
        this.field_1_mode = other.field_1_mode;
    }
    
    public RefModeRecord(final RecordInputStream in) {
        this.field_1_mode = in.readShort();
    }
    
    public void setMode(final short mode) {
        this.field_1_mode = mode;
    }
    
    public short getMode() {
        return this.field_1_mode;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.getMode());
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 15;
    }
    
    @Override
    public RefModeRecord copy() {
        return new RefModeRecord();
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.REF_MODE;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("mode", this::getMode);
    }
}
