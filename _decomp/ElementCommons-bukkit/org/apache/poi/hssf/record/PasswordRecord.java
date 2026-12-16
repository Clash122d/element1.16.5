// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class PasswordRecord extends StandardRecord
{
    public static final short sid = 19;
    private int field_1_password;
    
    public PasswordRecord(final int password) {
        this.field_1_password = password;
    }
    
    public PasswordRecord(final PasswordRecord other) {
        super(other);
        this.field_1_password = other.field_1_password;
    }
    
    public PasswordRecord(final RecordInputStream in) {
        this.field_1_password = in.readShort();
    }
    
    public void setPassword(final int password) {
        this.field_1_password = password;
    }
    
    public int getPassword() {
        return this.field_1_password;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_password);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 19;
    }
    
    @Override
    public PasswordRecord copy() {
        return new PasswordRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.PASSWORD;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("password", this::getPassword);
    }
}
