// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import java.util.Arrays;
import org.apache.poi.util.LittleEndianOutput;

public final class HeaderFooterRecord extends StandardRecord
{
    public static final short sid = 2204;
    private static final byte[] BLANK_GUID;
    private byte[] _rawData;
    
    public HeaderFooterRecord(final byte[] data) {
        this._rawData = data;
    }
    
    public HeaderFooterRecord(final HeaderFooterRecord other) {
        super(other);
        this._rawData = (byte[])((other._rawData == null) ? null : ((byte[])other._rawData.clone()));
    }
    
    public HeaderFooterRecord(final RecordInputStream in) {
        this._rawData = in.readRemainder();
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.write(this._rawData);
    }
    
    @Override
    protected int getDataSize() {
        return this._rawData.length;
    }
    
    @Override
    public short getSid() {
        return 2204;
    }
    
    public byte[] getGuid() {
        return Arrays.copyOfRange(this._rawData, 12, 28);
    }
    
    public boolean isCurrentSheet() {
        return Arrays.equals(this.getGuid(), HeaderFooterRecord.BLANK_GUID);
    }
    
    @Override
    public HeaderFooterRecord copy() {
        return new HeaderFooterRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.HEADER_FOOTER;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("rawData", () -> this._rawData);
    }
    
    static {
        BLANK_GUID = new byte[16];
    }
}
