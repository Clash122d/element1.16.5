// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class PrintHeadersRecord extends StandardRecord
{
    public static final short sid = 42;
    private short field_1_print_headers;
    
    public PrintHeadersRecord() {
    }
    
    public PrintHeadersRecord(final PrintHeadersRecord other) {
        super(other);
        this.field_1_print_headers = other.field_1_print_headers;
    }
    
    public PrintHeadersRecord(final RecordInputStream in) {
        this.field_1_print_headers = in.readShort();
    }
    
    public void setPrintHeaders(final boolean p) {
        if (p) {
            this.field_1_print_headers = 1;
        }
        else {
            this.field_1_print_headers = 0;
        }
    }
    
    public boolean getPrintHeaders() {
        return this.field_1_print_headers == 1;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_print_headers);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 42;
    }
    
    @Override
    public PrintHeadersRecord copy() {
        return new PrintHeadersRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.PRINT_HEADERS;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("printHeaders", this::getPrintHeaders);
    }
}
