// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class WriteProtectRecord extends StandardRecord
{
    public static final short sid = 134;
    
    public WriteProtectRecord() {
    }
    
    public WriteProtectRecord(final RecordInputStream in) {
        if (in.remaining() == 2) {
            in.readShort();
        }
    }
    
    public void serialize(final LittleEndianOutput out) {
    }
    
    @Override
    protected int getDataSize() {
        return 0;
    }
    
    @Override
    public short getSid() {
        return 134;
    }
    
    @Override
    public WriteProtectRecord copy() {
        return new WriteProtectRecord();
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.WRITE_PROTECT;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return null;
    }
}
