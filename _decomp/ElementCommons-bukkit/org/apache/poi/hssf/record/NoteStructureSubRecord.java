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

public final class NoteStructureSubRecord extends SubRecord
{
    public static final short sid = 13;
    private static final int ENCODED_SIZE = 22;
    private final byte[] reserved;
    
    public NoteStructureSubRecord() {
        this.reserved = new byte[22];
    }
    
    public NoteStructureSubRecord(final NoteStructureSubRecord other) {
        super(other);
        this.reserved = other.reserved.clone();
    }
    
    public NoteStructureSubRecord(final LittleEndianInput in, final int size) {
        this(in, size, -1);
    }
    
    public NoteStructureSubRecord(final LittleEndianInput in, final int size, final int cmoOt) {
        if (size != 22) {
            throw new RecordFormatException("Unexpected size (" + size + ")");
        }
        final byte[] buf = IOUtils.safelyAllocate(size, 22);
        in.readFully(buf);
        this.reserved = buf;
    }
    
    @Override
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(13);
        out.writeShort(this.reserved.length);
        out.write(this.reserved);
    }
    
    @Override
    protected int getDataSize() {
        return this.reserved.length;
    }
    
    public short getSid() {
        return 13;
    }
    
    @Override
    public NoteStructureSubRecord copy() {
        return new NoteStructureSubRecord(this);
    }
    
    @Override
    public SubRecordTypes getGenericRecordType() {
        return SubRecordTypes.NOTE_STRUCTURE;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("reserved", () -> this.reserved);
    }
}
