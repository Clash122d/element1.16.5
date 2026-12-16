// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class PrecisionRecord extends StandardRecord
{
    public static final short sid = 14;
    private short field_1_precision;
    
    public PrecisionRecord() {
    }
    
    public PrecisionRecord(final PrecisionRecord other) {
        super(other);
        this.field_1_precision = other.field_1_precision;
    }
    
    public PrecisionRecord(final RecordInputStream in) {
        this.field_1_precision = in.readShort();
    }
    
    public void setFullPrecision(final boolean fullprecision) {
        this.field_1_precision = (short)(fullprecision ? 1 : 0);
    }
    
    public boolean getFullPrecision() {
        return this.field_1_precision == 1;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_precision);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 14;
    }
    
    @Override
    public PrecisionRecord copy() {
        return new PrecisionRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.PRECISION;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("precision", this::getFullPrecision);
    }
}
