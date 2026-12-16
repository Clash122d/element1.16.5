// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.RecordFormatException;

public final class InterfaceEndRecord extends StandardRecord
{
    public static final short sid = 226;
    public static final InterfaceEndRecord instance;
    
    private InterfaceEndRecord() {
    }
    
    public static Record create(final RecordInputStream in) {
        switch (in.remaining()) {
            case 0: {
                return InterfaceEndRecord.instance;
            }
            case 2: {
                return new InterfaceHdrRecord(in);
            }
            default: {
                throw new RecordFormatException("Invalid record data size: " + in.remaining());
            }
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
        return 226;
    }
    
    @Override
    public InterfaceEndRecord copy() {
        return InterfaceEndRecord.instance;
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.INTERFACE_END;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return null;
    }
    
    static {
        instance = new InterfaceEndRecord();
    }
}
