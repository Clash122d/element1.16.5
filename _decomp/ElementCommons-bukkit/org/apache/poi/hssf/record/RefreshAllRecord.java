// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.BitField;

public final class RefreshAllRecord extends StandardRecord
{
    public static final short sid = 439;
    private static final BitField refreshFlag;
    private int _options;
    
    private RefreshAllRecord(final int options) {
        this._options = options;
    }
    
    private RefreshAllRecord(final RefreshAllRecord other) {
        super(other);
        this._options = other._options;
    }
    
    public RefreshAllRecord(final RecordInputStream in) {
        this(in.readUShort());
    }
    
    public RefreshAllRecord(final boolean refreshAll) {
        this(0);
        this.setRefreshAll(refreshAll);
    }
    
    public void setRefreshAll(final boolean refreshAll) {
        this._options = RefreshAllRecord.refreshFlag.setBoolean(this._options, refreshAll);
    }
    
    public boolean getRefreshAll() {
        return RefreshAllRecord.refreshFlag.isSet(this._options);
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this._options);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 439;
    }
    
    @Override
    public RefreshAllRecord copy() {
        return new RefreshAllRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.REFRESH_ALL;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("options", () -> this._options, "refreshAll", this::getRefreshAll);
    }
    
    static {
        refreshFlag = BitFieldFactory.getInstance(1);
    }
}
