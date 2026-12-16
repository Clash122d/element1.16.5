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

public final class UserSViewBegin extends StandardRecord
{
    public static final short sid = 426;
    private byte[] _rawData;
    
    public UserSViewBegin(final UserSViewBegin other) {
        super(other);
        this._rawData = (byte[])((other._rawData == null) ? null : ((byte[])other._rawData.clone()));
    }
    
    public UserSViewBegin(final byte[] data) {
        this._rawData = data;
    }
    
    public UserSViewBegin(final RecordInputStream in) {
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
        return 426;
    }
    
    public byte[] getGuid() {
        return Arrays.copyOf(this._rawData, 16);
    }
    
    @Override
    public UserSViewBegin copy() {
        return new UserSViewBegin(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.USER_SVIEW_BEGIN;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("guid", this::getGuid, "rawData", () -> this._rawData);
    }
}
