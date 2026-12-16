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
import org.apache.poi.util.RecordFormatException;
import org.apache.poi.util.LittleEndianInput;

public final class FtCblsSubRecord extends SubRecord
{
    public static final short sid = 12;
    private static final int ENCODED_SIZE = 20;
    private final byte[] reserved;
    
    public FtCblsSubRecord() {
        this.reserved = new byte[20];
    }
    
    public FtCblsSubRecord(final FtCblsSubRecord other) {
        super(other);
        this.reserved = other.reserved.clone();
    }
    
    public FtCblsSubRecord(final LittleEndianInput in, final int size) {
        this(in, size, -1);
    }
    
    FtCblsSubRecord(final LittleEndianInput in, final int size, final int cmoOt) {
        if (size != 20) {
            throw new RecordFormatException("Unexpected size (" + size + ")");
        }
        final byte[] buf = IOUtils.safelyAllocate(size, 20);
        in.readFully(buf);
        this.reserved = buf;
    }
    
    @Override
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(12);
        out.writeShort(this.reserved.length);
        out.write(this.reserved);
    }
    
    @Override
    protected int getDataSize() {
        return this.reserved.length;
    }
    
    public short getSid() {
        return 12;
    }
    
    @Override
    public FtCblsSubRecord copy() {
        return new FtCblsSubRecord(this);
    }
    
    @Override
    public SubRecordTypes getGenericRecordType() {
        return SubRecordTypes.FT_CBLS;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("reserved", () -> this.reserved);
    }
}
