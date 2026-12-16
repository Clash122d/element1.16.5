// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.util.POILogFactory;
import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.RecordFormatException;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.POILogger;

public final class LabelRecord extends Record implements CellValueRecordInterface
{
    private static final POILogger logger;
    public static final short sid = 516;
    private int field_1_row;
    private short field_2_column;
    private short field_3_xf_index;
    private short field_4_string_len;
    private byte field_5_unicode_flag;
    private String field_6_value;
    
    public LabelRecord() {
    }
    
    public LabelRecord(final LabelRecord other) {
        super(other);
        this.field_1_row = other.field_1_row;
        this.field_2_column = other.field_2_column;
        this.field_3_xf_index = other.field_3_xf_index;
        this.field_4_string_len = other.field_4_string_len;
        this.field_5_unicode_flag = other.field_5_unicode_flag;
        this.field_6_value = other.field_6_value;
    }
    
    public LabelRecord(final RecordInputStream in) {
        this.field_1_row = in.readUShort();
        this.field_2_column = in.readShort();
        this.field_3_xf_index = in.readShort();
        this.field_4_string_len = in.readShort();
        this.field_5_unicode_flag = in.readByte();
        if (this.field_4_string_len > 0) {
            if (this.isUnCompressedUnicode()) {
                this.field_6_value = in.readUnicodeLEString(this.field_4_string_len);
            }
            else {
                this.field_6_value = in.readCompressedUnicode(this.field_4_string_len);
            }
        }
        else {
            this.field_6_value = "";
        }
        if (in.remaining() > 0) {
            LabelRecord.logger.log(3, "LabelRecord data remains: ", in.remaining(), " : ", HexDump.toHex(in.readRemainder()));
        }
    }
    
    @Override
    public int getRow() {
        return this.field_1_row;
    }
    
    @Override
    public short getColumn() {
        return this.field_2_column;
    }
    
    @Override
    public short getXFIndex() {
        return this.field_3_xf_index;
    }
    
    public short getStringLength() {
        return this.field_4_string_len;
    }
    
    public boolean isUnCompressedUnicode() {
        return (this.field_5_unicode_flag & 0x1) != 0x0;
    }
    
    public String getValue() {
        return this.field_6_value;
    }
    
    @Override
    public int serialize(final int offset, final byte[] data) {
        throw new RecordFormatException("Label Records are supported READ ONLY...convert to LabelSST");
    }
    
    @Override
    public int getRecordSize() {
        throw new RecordFormatException("Label Records are supported READ ONLY...convert to LabelSST");
    }
    
    @Override
    public short getSid() {
        return 516;
    }
    
    @Override
    public void setColumn(final short col) {
    }
    
    @Override
    public void setRow(final int row) {
    }
    
    @Override
    public void setXFIndex(final short xf) {
    }
    
    @Override
    public LabelRecord copy() {
        return new LabelRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.LABEL;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("row", this::getRow, "column", this::getColumn, "xfIndex", this::getXFIndex, "stringLen", this::getStringLength, "unCompressedUnicode", this::isUnCompressedUnicode, "value", this::getValue);
    }
    
    static {
        logger = POILogFactory.getLogger(LabelRecord.class);
    }
}
