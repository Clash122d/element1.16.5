// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.IOUtils;
import org.apache.poi.util.LittleEndianInput;

public final class GroupMarkerSubRecord extends SubRecord
{
    public static final short sid = 6;
    private static final int MAX_RECORD_LENGTH = 100000;
    private static final byte[] EMPTY_BYTE_ARRAY;
    private byte[] reserved;
    
    public GroupMarkerSubRecord() {
        this.reserved = GroupMarkerSubRecord.EMPTY_BYTE_ARRAY;
    }
    
    public GroupMarkerSubRecord(final GroupMarkerSubRecord other) {
        super(other);
        this.reserved = other.reserved.clone();
    }
    
    public GroupMarkerSubRecord(final LittleEndianInput in, final int size) {
        this(in, size, -1);
    }
    
    GroupMarkerSubRecord(final LittleEndianInput in, final int size, final int cmoOt) {
        final byte[] buf = IOUtils.safelyAllocate(size, 100000);
        in.readFully(buf);
        this.reserved = buf;
    }
    
    @Override
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(6);
        out.writeShort(this.reserved.length);
        out.write(this.reserved);
    }
    
    @Override
    protected int getDataSize() {
        return this.reserved.length;
    }
    
    public short getSid() {
        return 6;
    }
    
    @Override
    public GroupMarkerSubRecord copy() {
        return new GroupMarkerSubRecord(this);
    }
    
    @Override
    public SubRecordTypes getGenericRecordType() {
        return SubRecordTypes.GROUP_MARKER;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("reserved", () -> this.reserved);
    }
    
    static {
        EMPTY_BYTE_ARRAY = new byte[0];
    }
}
