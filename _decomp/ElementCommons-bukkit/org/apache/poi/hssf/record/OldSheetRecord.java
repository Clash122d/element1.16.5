// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.util.GenericRecordJsonWriter;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.IOUtils;
import java.io.IOException;
import org.apache.poi.util.RecordFormatException;
import org.apache.poi.common.usermodel.GenericRecord;

public final class OldSheetRecord implements GenericRecord
{
    private static final int MAX_RECORD_LENGTH = 100000;
    public static final short sid = 133;
    private final int field_1_position_of_BOF;
    private final int field_2_visibility;
    private final int field_3_type;
    private final byte[] field_5_sheetname;
    private CodepageRecord codepage;
    
    public OldSheetRecord(final RecordInputStream in) {
        this.field_1_position_of_BOF = in.readInt();
        this.field_2_visibility = in.readUByte();
        this.field_3_type = in.readUByte();
        final int field_4_sheetname_length = in.readUByte();
        if (field_4_sheetname_length > 0) {
            in.mark(1);
            final byte b = in.readByte();
            if (b != 0) {
                try {
                    in.reset();
                }
                catch (final IOException e) {
                    throw new RecordFormatException(e);
                }
            }
        }
        in.read(this.field_5_sheetname = IOUtils.safelyAllocate(field_4_sheetname_length, 100000), 0, field_4_sheetname_length);
    }
    
    public void setCodePage(final CodepageRecord codepage) {
        this.codepage = codepage;
    }
    
    public short getSid() {
        return 133;
    }
    
    public int getPositionOfBof() {
        return this.field_1_position_of_BOF;
    }
    
    public String getSheetname() {
        return OldStringRecord.getString(this.field_5_sheetname, this.codepage);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.BOUND_SHEET;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("bof", this::getPositionOfBof, "visibility", () -> this.field_2_visibility, "type", () -> this.field_3_type, "sheetName", this::getSheetname);
    }
    
    @Override
    public String toString() {
        return GenericRecordJsonWriter.marshal(this);
    }
}
