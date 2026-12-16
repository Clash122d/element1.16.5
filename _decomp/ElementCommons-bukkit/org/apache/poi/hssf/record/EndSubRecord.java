// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.RecordFormatException;
import org.apache.poi.util.LittleEndianInput;

public final class EndSubRecord extends SubRecord
{
    public static final short sid = 0;
    private static final int ENCODED_SIZE = 0;
    
    public EndSubRecord() {
    }
    
    public EndSubRecord(final LittleEndianInput in, final int size) {
        this(in, size, -1);
    }
    
    EndSubRecord(final LittleEndianInput in, final int size, final int cmoOt) {
        if ((size & 0xFF) != 0x0) {
            throw new RecordFormatException("Unexpected size (" + size + ")");
        }
    }
    
    @Override
    public boolean isTerminating() {
        return true;
    }
    
    @Override
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(0);
        out.writeShort(0);
    }
    
    @Override
    protected int getDataSize() {
        return 0;
    }
    
    public short getSid() {
        return 0;
    }
    
    @Override
    public EndSubRecord copy() {
        return new EndSubRecord();
    }
    
    @Override
    public SubRecordTypes getGenericRecordType() {
        return SubRecordTypes.END;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return null;
    }
}
