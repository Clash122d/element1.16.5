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

public final class FtPioGrbitSubRecord extends SubRecord
{
    public static final short sid = 8;
    public static final short length = 2;
    public static final int AUTO_PICT_BIT = 1;
    public static final int DDE_BIT = 2;
    public static final int PRINT_CALC_BIT = 4;
    public static final int ICON_BIT = 8;
    public static final int CTL_BIT = 16;
    public static final int PRSTM_BIT = 32;
    public static final int CAMERA_BIT = 128;
    public static final int DEFAULT_SIZE_BIT = 256;
    public static final int AUTO_LOAD_BIT = 512;
    private short flags;
    
    public FtPioGrbitSubRecord() {
    }
    
    public FtPioGrbitSubRecord(final FtPioGrbitSubRecord other) {
        super(other);
        this.flags = other.flags;
    }
    
    public FtPioGrbitSubRecord(final LittleEndianInput in, final int size) {
        this(in, size, -1);
    }
    
    FtPioGrbitSubRecord(final LittleEndianInput in, final int size, final int cmoOt) {
        if (size != 2) {
            throw new RecordFormatException("Unexpected size (" + size + ")");
        }
        this.flags = in.readShort();
    }
    
    public void setFlagByBit(final int bitmask, final boolean enabled) {
        if (enabled) {
            this.flags |= (short)bitmask;
        }
        else {
            this.flags &= (short)(0xFFFF ^ bitmask);
        }
    }
    
    public boolean getFlagByBit(final int bitmask) {
        return (this.flags & bitmask) != 0x0;
    }
    
    @Override
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(8);
        out.writeShort(2);
        out.writeShort(this.flags);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    public short getSid() {
        return 8;
    }
    
    @Override
    public FtPioGrbitSubRecord copy() {
        return new FtPioGrbitSubRecord(this);
    }
    
    public short getFlags() {
        return this.flags;
    }
    
    public void setFlags(final short flags) {
        this.flags = flags;
    }
    
    @Override
    public SubRecordTypes getGenericRecordType() {
        return SubRecordTypes.FT_PIO_GRBIT;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("flags", GenericRecordUtil.getBitsAsString((Supplier<Number>)this::getFlags, new int[] { 1, 2, 4, 8, 16, 32, 128, 256, 512 }, new String[] { "AUTO_PICT", "DDE", "PRINT_CALC", "ICON", "CTL", "PRSTM", "CAMERA", "DEFAULT_SIZE", "AUTO_LOAD" }));
    }
}
