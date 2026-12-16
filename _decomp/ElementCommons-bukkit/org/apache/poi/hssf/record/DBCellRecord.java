// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class DBCellRecord extends StandardRecord
{
    public static final short sid = 215;
    public static final int BLOCK_SIZE = 32;
    private final int field_1_row_offset;
    private final short[] field_2_cell_offsets;
    
    public DBCellRecord(final int rowOffset, final short[] cellOffsets) {
        this.field_1_row_offset = rowOffset;
        this.field_2_cell_offsets = cellOffsets;
    }
    
    public DBCellRecord(final RecordInputStream in) {
        this.field_1_row_offset = in.readUShort();
        final int size = in.remaining();
        this.field_2_cell_offsets = new short[size / 2];
        for (int i = 0; i < this.field_2_cell_offsets.length; ++i) {
            this.field_2_cell_offsets[i] = in.readShort();
        }
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeInt(this.field_1_row_offset);
        for (final short field_2_cell_offset : this.field_2_cell_offsets) {
            out.writeShort(field_2_cell_offset);
        }
    }
    
    @Override
    protected int getDataSize() {
        return 4 + this.field_2_cell_offsets.length * 2;
    }
    
    @Override
    public short getSid() {
        return 215;
    }
    
    @Override
    public DBCellRecord copy() {
        return this;
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.DB_CELL;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("rowOffset", () -> this.field_1_row_offset, "cellOffsets", () -> this.field_2_cell_offsets);
    }
}
