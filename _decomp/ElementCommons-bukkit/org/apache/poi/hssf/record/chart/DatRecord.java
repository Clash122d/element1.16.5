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

public final class DatRecord extends StandardRecord
{
    public static final short sid = 4195;
    private static final BitField horizontalBorder;
    private static final BitField verticalBorder;
    private static final BitField border;
    private static final BitField showSeriesKey;
    private short field_1_options;
    
    public DatRecord() {
    }
    
    public DatRecord(final DatRecord other) {
        super(other);
        this.field_1_options = other.field_1_options;
    }
    
    public DatRecord(final RecordInputStream in) {
        this.field_1_options = in.readShort();
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_options);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 4195;
    }
    
    @Override
    public DatRecord copy() {
        return new DatRecord(this);
    }
    
    public short getOptions() {
        return this.field_1_options;
    }
    
    public void setOptions(final short field_1_options) {
        this.field_1_options = field_1_options;
    }
    
    public void setHorizontalBorder(final boolean value) {
        this.field_1_options = DatRecord.horizontalBorder.setShortBoolean(this.field_1_options, value);
    }
    
    public boolean isHorizontalBorder() {
        return DatRecord.horizontalBorder.isSet(this.field_1_options);
    }
    
    public void setVerticalBorder(final boolean value) {
        this.field_1_options = DatRecord.verticalBorder.setShortBoolean(this.field_1_options, value);
    }
    
    public boolean isVerticalBorder() {
        return DatRecord.verticalBorder.isSet(this.field_1_options);
    }
    
    public void setBorder(final boolean value) {
        this.field_1_options = DatRecord.border.setShortBoolean(this.field_1_options, value);
    }
    
    public boolean isBorder() {
        return DatRecord.border.isSet(this.field_1_options);
    }
    
    public void setShowSeriesKey(final boolean value) {
        this.field_1_options = DatRecord.showSeriesKey.setShortBoolean(this.field_1_options, value);
    }
    
    public boolean isShowSeriesKey() {
        return DatRecord.showSeriesKey.isSet(this.field_1_options);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.DAT;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("options", this::getOptions, "horizontalBorder", this::isHorizontalBorder, "verticalBorder", this::isVerticalBorder, "border", this::isBorder, "showSeriesKey", this::isShowSeriesKey);
    }
    
    static {
        horizontalBorder = BitFieldFactory.getInstance(1);
        verticalBorder = BitFieldFactory.getInstance(2);
        border = BitFieldFactory.getInstance(4);
        showSeriesKey = BitFieldFactory.getInstance(8);
    }
}
