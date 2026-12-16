// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class SaveRecalcRecord extends StandardRecord
{
    public static final short sid = 95;
    private short field_1_recalc;
    
    public SaveRecalcRecord() {
    }
    
    public SaveRecalcRecord(final SaveRecalcRecord other) {
        super(other);
        this.field_1_recalc = other.field_1_recalc;
    }
    
    public SaveRecalcRecord(final RecordInputStream in) {
        this.field_1_recalc = in.readShort();
    }
    
    public void setRecalc(final boolean recalc) {
        this.field_1_recalc = (short)(recalc ? 1 : 0);
    }
    
    public boolean getRecalc() {
        return this.field_1_recalc == 1;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_recalc);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 95;
    }
    
    @Override
    public SaveRecalcRecord copy() {
        return new SaveRecalcRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.SAVE_RECALC;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("recalc", this::getRecalc);
    }
}
