// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.chart;

import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.common.Duplicatable;
import org.apache.poi.hssf.record.Record;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.hssf.record.HSSFRecordTypes;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.util.BitField;
import org.apache.poi.hssf.record.StandardRecord;

public final class BarRecord extends StandardRecord
{
    public static final short sid = 4119;
    private static final BitField horizontal;
    private static final BitField stacked;
    private static final BitField displayAsPercentage;
    private static final BitField shadow;
    private short field_1_barSpace;
    private short field_2_categorySpace;
    private short field_3_formatFlags;
    
    public BarRecord() {
    }
    
    public BarRecord(final BarRecord other) {
        super(other);
        this.field_1_barSpace = other.field_1_barSpace;
        this.field_2_categorySpace = other.field_2_categorySpace;
        this.field_3_formatFlags = other.field_3_formatFlags;
    }
    
    public BarRecord(final RecordInputStream in) {
        this.field_1_barSpace = in.readShort();
        this.field_2_categorySpace = in.readShort();
        this.field_3_formatFlags = in.readShort();
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_barSpace);
        out.writeShort(this.field_2_categorySpace);
        out.writeShort(this.field_3_formatFlags);
    }
    
    @Override
    protected int getDataSize() {
        return 6;
    }
    
    @Override
    public short getSid() {
        return 4119;
    }
    
    public short getBarSpace() {
        return this.field_1_barSpace;
    }
    
    public void setBarSpace(final short field_1_barSpace) {
        this.field_1_barSpace = field_1_barSpace;
    }
    
    public short getCategorySpace() {
        return this.field_2_categorySpace;
    }
    
    public void setCategorySpace(final short field_2_categorySpace) {
        this.field_2_categorySpace = field_2_categorySpace;
    }
    
    public short getFormatFlags() {
        return this.field_3_formatFlags;
    }
    
    public void setFormatFlags(final short field_3_formatFlags) {
        this.field_3_formatFlags = field_3_formatFlags;
    }
    
    public void setHorizontal(final boolean value) {
        this.field_3_formatFlags = BarRecord.horizontal.setShortBoolean(this.field_3_formatFlags, value);
    }
    
    public boolean isHorizontal() {
        return BarRecord.horizontal.isSet(this.field_3_formatFlags);
    }
    
    public void setStacked(final boolean value) {
        this.field_3_formatFlags = BarRecord.stacked.setShortBoolean(this.field_3_formatFlags, value);
    }
    
    public boolean isStacked() {
        return BarRecord.stacked.isSet(this.field_3_formatFlags);
    }
    
    public void setDisplayAsPercentage(final boolean value) {
        this.field_3_formatFlags = BarRecord.displayAsPercentage.setShortBoolean(this.field_3_formatFlags, value);
    }
    
    public boolean isDisplayAsPercentage() {
        return BarRecord.displayAsPercentage.isSet(this.field_3_formatFlags);
    }
    
    public void setShadow(final boolean value) {
        this.field_3_formatFlags = BarRecord.shadow.setShortBoolean(this.field_3_formatFlags, value);
    }
    
    public boolean isShadow() {
        return BarRecord.shadow.isSet(this.field_3_formatFlags);
    }
    
    @Override
    public BarRecord copy() {
        return new BarRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.BAR;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        final Map<String, Supplier<?>> m = new LinkedHashMap<String, Supplier<?>>();
        m.put("barSpace", this::getBarSpace);
        m.put("categorySpace", this::getCategorySpace);
        m.put("formatFlags", this::getFormatFlags);
        m.put("horizontal", this::isHorizontal);
        m.put("stacked", this::isStacked);
        m.put("displayAsPercentage", this::isDisplayAsPercentage);
        m.put("shadow", this::isShadow);
        return Collections.unmodifiableMap((Map<? extends String, ? extends Supplier<?>>)m);
    }
    
    static {
        horizontal = BitFieldFactory.getInstance(1);
        stacked = BitFieldFactory.getInstance(2);
        displayAsPercentage = BitFieldFactory.getInstance(4);
        shadow = BitFieldFactory.getInstance(8);
    }
}
