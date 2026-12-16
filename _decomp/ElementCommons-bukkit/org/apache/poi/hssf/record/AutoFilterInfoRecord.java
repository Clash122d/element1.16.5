// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class AutoFilterInfoRecord extends StandardRecord
{
    public static final short sid = 157;
    private short _cEntries;
    
    public AutoFilterInfoRecord() {
    }
    
    public AutoFilterInfoRecord(final AutoFilterInfoRecord other) {
        super(other);
        this._cEntries = other._cEntries;
    }
    
    public AutoFilterInfoRecord(final RecordInputStream in) {
        this._cEntries = in.readShort();
    }
    
    public void setNumEntries(final short num) {
        this._cEntries = num;
    }
    
    public short getNumEntries() {
        return this._cEntries;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this._cEntries);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 157;
    }
    
    @Override
    public AutoFilterInfoRecord copy() {
        return new AutoFilterInfoRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.AUTO_FILTER_INFO;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("numEntries", this::getNumEntries);
    }
}
