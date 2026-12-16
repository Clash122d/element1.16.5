// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.RecordFormatException;
import org.apache.poi.util.LittleEndianInput;

public final class FtCfSubRecord extends SubRecord
{
    public static final short sid = 7;
    public static final short length = 2;
    public static final short METAFILE_BIT = 2;
    public static final short BITMAP_BIT = 9;
    public static final short UNSPECIFIED_BIT = -1;
    private short flags;
    
    public FtCfSubRecord() {
    }
    
    public FtCfSubRecord(final FtCfSubRecord other) {
        super(other);
        this.flags = other.flags;
    }
    
    public FtCfSubRecord(final LittleEndianInput in, final int size) {
        this(in, size, -1);
    }
    
    FtCfSubRecord(final LittleEndianInput in, final int size, final int cmoOt) {
        if (size != 2) {
            throw new RecordFormatException("Unexpected size (" + size + ")");
        }
        this.flags = in.readShort();
    }
    
    @Override
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(7);
        out.writeShort(2);
        out.writeShort(this.flags);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    public short getSid() {
        return 7;
    }
    
    @Override
    public FtCfSubRecord copy() {
        return new FtCfSubRecord(this);
    }
    
    public short getFlags() {
        return this.flags;
    }
    
    public void setFlags(final short flags) {
        this.flags = flags;
    }
    
    @Override
    public SubRecordTypes getGenericRecordType() {
        return SubRecordTypes.FT_CF;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("flags", GenericRecordUtil.getEnumBitsAsString((Supplier<Number>)this::getFlags, new int[] { 2, 9, -1 }, new String[] { "METAFILE", "BITMAP", "UNSPECIFIED" }));
    }
}
