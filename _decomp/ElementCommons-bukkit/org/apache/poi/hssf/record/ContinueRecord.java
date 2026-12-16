// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class ContinueRecord extends StandardRecord
{
    public static final short sid = 60;
    private byte[] _data;
    
    public ContinueRecord(final byte[] data) {
        this._data = data.clone();
    }
    
    public ContinueRecord(final ContinueRecord other) {
        super(other);
        this._data = (byte[])((other._data == null) ? null : ((byte[])other._data.clone()));
    }
    
    @Override
    protected int getDataSize() {
        return this._data.length;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.write(this._data);
    }
    
    public byte[] getData() {
        return this._data;
    }
    
    @Override
    public short getSid() {
        return 60;
    }
    
    public ContinueRecord(final RecordInputStream in) {
        this._data = in.readRemainder();
    }
    
    @Override
    public ContinueRecord copy() {
        return new ContinueRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.CONTINUE;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("data", this::getData);
    }
}
