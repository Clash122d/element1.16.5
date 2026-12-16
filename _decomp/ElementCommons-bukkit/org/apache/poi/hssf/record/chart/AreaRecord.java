// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.chart;

import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.common.Duplicatable;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.hssf.record.HSSFRecordTypes;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.util.BitField;
import org.apache.poi.hssf.record.StandardRecord;

public final class AreaRecord extends StandardRecord
{
    public static final short sid = 4122;
    private static final BitField stacked;
    private static final BitField displayAsPercentage;
    private static final BitField shadow;
    private short field_1_formatFlags;
    
    public AreaRecord() {
    }
    
    public AreaRecord(final AreaRecord other) {
        super(other);
        this.field_1_formatFlags = other.field_1_formatFlags;
    }
    
    public AreaRecord(final RecordInputStream in) {
        this.field_1_formatFlags = in.readShort();
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_formatFlags);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 4122;
    }
    
    public short getFormatFlags() {
        return this.field_1_formatFlags;
    }
    
    public void setFormatFlags(final short field_1_formatFlags) {
        this.field_1_formatFlags = field_1_formatFlags;
    }
    
    public void setStacked(final boolean value) {
        this.field_1_formatFlags = AreaRecord.stacked.setShortBoolean(this.field_1_formatFlags, value);
    }
    
    public boolean isStacked() {
        return AreaRecord.stacked.isSet(this.field_1_formatFlags);
    }
    
    public void setDisplayAsPercentage(final boolean value) {
        this.field_1_formatFlags = AreaRecord.displayAsPercentage.setShortBoolean(this.field_1_formatFlags, value);
    }
    
    public boolean isDisplayAsPercentage() {
        return AreaRecord.displayAsPercentage.isSet(this.field_1_formatFlags);
    }
    
    public void setShadow(final boolean value) {
        this.field_1_formatFlags = AreaRecord.shadow.setShortBoolean(this.field_1_formatFlags, value);
    }
    
    public boolean isShadow() {
        return AreaRecord.shadow.isSet(this.field_1_formatFlags);
    }
    
    @Override
    public AreaRecord copy() {
        return new AreaRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.AREA;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("formatFlags", this::getFormatFlags, "stacked", this::isStacked, "displayAsPercentage", this::isDisplayAsPercentage, "shadow", this::isShadow);
    }
    
    static {
        stacked = BitFieldFactory.getInstance(1);
        displayAsPercentage = BitFieldFactory.getInstance(2);
        shadow = BitFieldFactory.getInstance(4);
    }
}
