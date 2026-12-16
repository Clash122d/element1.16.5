// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class RightMarginRecord extends StandardRecord implements Margin
{
    public static final short sid = 39;
    private double field_1_margin;
    
    public RightMarginRecord() {
    }
    
    public RightMarginRecord(final RightMarginRecord other) {
        super(other);
        this.field_1_margin = other.field_1_margin;
    }
    
    public RightMarginRecord(final RecordInputStream in) {
        this.field_1_margin = in.readDouble();
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeDouble(this.field_1_margin);
    }
    
    @Override
    protected int getDataSize() {
        return 8;
    }
    
    @Override
    public short getSid() {
        return 39;
    }
    
    @Override
    public double getMargin() {
        return this.field_1_margin;
    }
    
    @Override
    public void setMargin(final double field_1_margin) {
        this.field_1_margin = field_1_margin;
    }
    
    @Override
    public RightMarginRecord copy() {
        return new RightMarginRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.RIGHT_MARGIN;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("margin", this::getMargin);
    }
}
