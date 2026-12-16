// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class UserSViewEnd extends StandardRecord
{
    public static final short sid = 427;
    private byte[] _rawData;
    
    public UserSViewEnd(final UserSViewEnd other) {
        super(other);
        this._rawData = (byte[])((other._rawData == null) ? null : ((byte[])other._rawData.clone()));
    }
    
    public UserSViewEnd(final byte[] data) {
        this._rawData = data;
    }
    
    public UserSViewEnd(final RecordInputStream in) {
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
        return 427;
    }
    
    @Override
    public UserSViewEnd copy() {
        return new UserSViewEnd(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.USER_SVIEW_END;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("rawData", () -> this._rawData);
    }
}
