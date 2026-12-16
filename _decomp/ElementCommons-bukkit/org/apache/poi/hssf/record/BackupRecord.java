// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class BackupRecord extends StandardRecord
{
    public static final short sid = 64;
    private short field_1_backup;
    
    public BackupRecord() {
    }
    
    public BackupRecord(final BackupRecord other) {
        super(other);
        this.field_1_backup = other.field_1_backup;
    }
    
    public BackupRecord(final RecordInputStream in) {
        this.field_1_backup = in.readShort();
    }
    
    public void setBackup(final short backup) {
        this.field_1_backup = backup;
    }
    
    public short getBackup() {
        return this.field_1_backup;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.getBackup());
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 64;
    }
    
    @Override
    public BackupRecord copy() {
        return new BackupRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.BACKUP;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("backup", this::getBackup);
    }
}
