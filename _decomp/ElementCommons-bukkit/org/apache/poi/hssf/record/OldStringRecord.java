// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.util.GenericRecordJsonWriter;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import java.io.UnsupportedEncodingException;
import org.apache.poi.util.CodePageUtil;
import org.apache.poi.util.IOUtils;
import org.apache.poi.common.usermodel.GenericRecord;

public final class OldStringRecord implements GenericRecord
{
    private static final int MAX_RECORD_LENGTH = 100000;
    public static final short biff2_sid = 7;
    public static final short biff345_sid = 519;
    private short sid;
    private short field_1_string_len;
    private byte[] field_2_bytes;
    private CodepageRecord codepage;
    
    public OldStringRecord(final RecordInputStream in) {
        this.sid = in.getSid();
        if (in.getSid() == 7) {
            this.field_1_string_len = (short)in.readUByte();
        }
        else {
            this.field_1_string_len = in.readShort();
        }
        in.read(this.field_2_bytes = IOUtils.safelyAllocate(this.field_1_string_len, 100000), 0, this.field_1_string_len);
    }
    
    public boolean isBiff2() {
        return this.sid == 7;
    }
    
    public short getSid() {
        return this.sid;
    }
    
    public void setCodePage(final CodepageRecord codepage) {
        this.codepage = codepage;
    }
    
    public String getString() {
        return getString(this.field_2_bytes, this.codepage);
    }
    
    protected static String getString(final byte[] data, final CodepageRecord codepage) {
        int cp = 1252;
        if (codepage != null) {
            cp = (codepage.getCodepage() & 0xFFFF);
        }
        try {
            return CodePageUtil.getStringFromCodePage(data, cp);
        }
        catch (final UnsupportedEncodingException uee) {
            throw new IllegalArgumentException("Unsupported codepage requested", uee);
        }
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.STRING;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("string", this::getString);
    }
    
    @Override
    public String toString() {
        return GenericRecordJsonWriter.marshal(this);
    }
}
