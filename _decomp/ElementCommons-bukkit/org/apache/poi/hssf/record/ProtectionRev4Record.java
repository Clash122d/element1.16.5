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

public final class ProtectionRev4Record extends StandardRecord
{
    public static final short sid = 431;
    private static final BitField protectedFlag;
    private int _options;
    
    private ProtectionRev4Record(final int options) {
        this._options = options;
    }
    
    private ProtectionRev4Record(final ProtectionRev4Record other) {
        super(other);
        this._options = other._options;
    }
    
    public ProtectionRev4Record(final boolean protect) {
        this(0);
        this.setProtect(protect);
    }
    
    public ProtectionRev4Record(final RecordInputStream in) {
        this(in.readUShort());
    }
    
    public void setProtect(final boolean protect) {
        this._options = ProtectionRev4Record.protectedFlag.setBoolean(this._options, protect);
    }
    
    public boolean getProtect() {
        return ProtectionRev4Record.protectedFlag.isSet(this._options);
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
        return 431;
    }
    
    @Override
    public ProtectionRev4Record copy() {
        return new ProtectionRev4Record(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.PROTECTION_REV_4;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("options", () -> this._options, "protect", this::getProtect);
    }
    
    static {
        protectedFlag = BitFieldFactory.getInstance(1);
    }
}
