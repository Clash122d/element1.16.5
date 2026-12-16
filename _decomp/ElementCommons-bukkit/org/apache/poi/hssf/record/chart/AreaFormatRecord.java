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

public final class AreaFormatRecord extends StandardRecord
{
    public static final short sid = 4106;
    private static final BitField automatic;
    private static final BitField invert;
    private int field_1_foregroundColor;
    private int field_2_backgroundColor;
    private short field_3_pattern;
    private short field_4_formatFlags;
    private short field_5_forecolorIndex;
    private short field_6_backcolorIndex;
    
    public AreaFormatRecord() {
    }
    
    public AreaFormatRecord(final RecordInputStream in) {
        this.field_1_foregroundColor = in.readInt();
        this.field_2_backgroundColor = in.readInt();
        this.field_3_pattern = in.readShort();
        this.field_4_formatFlags = in.readShort();
        this.field_5_forecolorIndex = in.readShort();
        this.field_6_backcolorIndex = in.readShort();
    }
    
    public AreaFormatRecord(final AreaFormatRecord other) {
        super(other);
        this.field_1_foregroundColor = other.field_1_foregroundColor;
        this.field_2_backgroundColor = other.field_2_backgroundColor;
        this.field_3_pattern = other.field_3_pattern;
        this.field_4_formatFlags = other.field_4_formatFlags;
        this.field_5_forecolorIndex = other.field_5_forecolorIndex;
        this.field_6_backcolorIndex = other.field_6_backcolorIndex;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeInt(this.field_1_foregroundColor);
        out.writeInt(this.field_2_backgroundColor);
        out.writeShort(this.field_3_pattern);
        out.writeShort(this.field_4_formatFlags);
        out.writeShort(this.field_5_forecolorIndex);
        out.writeShort(this.field_6_backcolorIndex);
    }
    
    @Override
    protected int getDataSize() {
        return 16;
    }
    
    @Override
    public short getSid() {
        return 4106;
    }
    
    public int getForegroundColor() {
        return this.field_1_foregroundColor;
    }
    
    public void setForegroundColor(final int field_1_foregroundColor) {
        this.field_1_foregroundColor = field_1_foregroundColor;
    }
    
    public int getBackgroundColor() {
        return this.field_2_backgroundColor;
    }
    
    public void setBackgroundColor(final int field_2_backgroundColor) {
        this.field_2_backgroundColor = field_2_backgroundColor;
    }
    
    public short getPattern() {
        return this.field_3_pattern;
    }
    
    public void setPattern(final short field_3_pattern) {
        this.field_3_pattern = field_3_pattern;
    }
    
    public short getFormatFlags() {
        return this.field_4_formatFlags;
    }
    
    public void setFormatFlags(final short field_4_formatFlags) {
        this.field_4_formatFlags = field_4_formatFlags;
    }
    
    public short getForecolorIndex() {
        return this.field_5_forecolorIndex;
    }
    
    public void setForecolorIndex(final short field_5_forecolorIndex) {
        this.field_5_forecolorIndex = field_5_forecolorIndex;
    }
    
    public short getBackcolorIndex() {
        return this.field_6_backcolorIndex;
    }
    
    public void setBackcolorIndex(final short field_6_backcolorIndex) {
        this.field_6_backcolorIndex = field_6_backcolorIndex;
    }
    
    public void setAutomatic(final boolean value) {
        this.field_4_formatFlags = AreaFormatRecord.automatic.setShortBoolean(this.field_4_formatFlags, value);
    }
    
    public boolean isAutomatic() {
        return AreaFormatRecord.automatic.isSet(this.field_4_formatFlags);
    }
    
    public void setInvert(final boolean value) {
        this.field_4_formatFlags = AreaFormatRecord.invert.setShortBoolean(this.field_4_formatFlags, value);
    }
    
    public boolean isInvert() {
        return AreaFormatRecord.invert.isSet(this.field_4_formatFlags);
    }
    
    @Override
    public AreaFormatRecord copy() {
        return new AreaFormatRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.AREA_FORMAT;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        final Map<String, Supplier<?>> m = new LinkedHashMap<String, Supplier<?>>();
        m.put("foregroundColor", this::getForegroundColor);
        m.put("backgroundColor", this::getBackgroundColor);
        m.put("pattern", this::getPattern);
        m.put("inverted", this::isInvert);
        m.put("automatic", this::isAutomatic);
        m.put("formatFlags", this::getFormatFlags);
        m.put("forecolorIndex", this::getForecolorIndex);
        m.put("backcolorIndex", this::getBackcolorIndex);
        return Collections.unmodifiableMap((Map<? extends String, ? extends Supplier<?>>)m);
    }
    
    static {
        automatic = BitFieldFactory.getInstance(1);
        invert = BitFieldFactory.getInstance(2);
    }
}
