// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.chart;

import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.common.Duplicatable;
import org.apache.poi.hssf.record.Record;
import java.util.Collections;
import org.apache.poi.util.GenericRecordUtil;
import java.util.LinkedHashMap;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.hssf.record.HSSFRecordTypes;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.util.BitField;
import org.apache.poi.hssf.record.StandardRecord;

public final class TickRecord extends StandardRecord
{
    public static final short sid = 4126;
    private static final BitField autoTextColor;
    private static final BitField autoTextBackground;
    private static final BitField rotation;
    private static final BitField autorotate;
    private byte field_1_majorTickType;
    private byte field_2_minorTickType;
    private byte field_3_labelPosition;
    private byte field_4_background;
    private int field_5_labelColorRgb;
    private int field_6_zero1;
    private int field_7_zero2;
    private int field_8_zero3;
    private int field_9_zero4;
    private short field_10_options;
    private short field_11_tickColor;
    private short field_12_zero5;
    
    public TickRecord() {
    }
    
    public TickRecord(final TickRecord other) {
        super(other);
        this.field_1_majorTickType = other.field_1_majorTickType;
        this.field_2_minorTickType = other.field_2_minorTickType;
        this.field_3_labelPosition = other.field_3_labelPosition;
        this.field_4_background = other.field_4_background;
        this.field_5_labelColorRgb = other.field_5_labelColorRgb;
        this.field_6_zero1 = other.field_6_zero1;
        this.field_7_zero2 = other.field_7_zero2;
        this.field_8_zero3 = other.field_8_zero3;
        this.field_9_zero4 = other.field_9_zero4;
        this.field_10_options = other.field_10_options;
        this.field_11_tickColor = other.field_11_tickColor;
        this.field_12_zero5 = other.field_12_zero5;
    }
    
    public TickRecord(final RecordInputStream in) {
        this.field_1_majorTickType = in.readByte();
        this.field_2_minorTickType = in.readByte();
        this.field_3_labelPosition = in.readByte();
        this.field_4_background = in.readByte();
        this.field_5_labelColorRgb = in.readInt();
        this.field_6_zero1 = in.readInt();
        this.field_7_zero2 = in.readInt();
        this.field_8_zero3 = in.readInt();
        this.field_9_zero4 = in.readInt();
        this.field_10_options = in.readShort();
        this.field_11_tickColor = in.readShort();
        this.field_12_zero5 = in.readShort();
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeByte(this.field_1_majorTickType);
        out.writeByte(this.field_2_minorTickType);
        out.writeByte(this.field_3_labelPosition);
        out.writeByte(this.field_4_background);
        out.writeInt(this.field_5_labelColorRgb);
        out.writeInt(this.field_6_zero1);
        out.writeInt(this.field_7_zero2);
        out.writeInt(this.field_8_zero3);
        out.writeInt(this.field_9_zero4);
        out.writeShort(this.field_10_options);
        out.writeShort(this.field_11_tickColor);
        out.writeShort(this.field_12_zero5);
    }
    
    @Override
    protected int getDataSize() {
        return 30;
    }
    
    @Override
    public short getSid() {
        return 4126;
    }
    
    @Override
    public TickRecord copy() {
        return new TickRecord(this);
    }
    
    public byte getMajorTickType() {
        return this.field_1_majorTickType;
    }
    
    public void setMajorTickType(final byte field_1_majorTickType) {
        this.field_1_majorTickType = field_1_majorTickType;
    }
    
    public byte getMinorTickType() {
        return this.field_2_minorTickType;
    }
    
    public void setMinorTickType(final byte field_2_minorTickType) {
        this.field_2_minorTickType = field_2_minorTickType;
    }
    
    public byte getLabelPosition() {
        return this.field_3_labelPosition;
    }
    
    public void setLabelPosition(final byte field_3_labelPosition) {
        this.field_3_labelPosition = field_3_labelPosition;
    }
    
    public byte getBackground() {
        return this.field_4_background;
    }
    
    public void setBackground(final byte field_4_background) {
        this.field_4_background = field_4_background;
    }
    
    public int getLabelColorRgb() {
        return this.field_5_labelColorRgb;
    }
    
    public void setLabelColorRgb(final int field_5_labelColorRgb) {
        this.field_5_labelColorRgb = field_5_labelColorRgb;
    }
    
    public int getZero1() {
        return this.field_6_zero1;
    }
    
    public void setZero1(final int field_6_zero1) {
        this.field_6_zero1 = field_6_zero1;
    }
    
    public int getZero2() {
        return this.field_7_zero2;
    }
    
    public void setZero2(final int field_7_zero2) {
        this.field_7_zero2 = field_7_zero2;
    }
    
    public short getOptions() {
        return this.field_10_options;
    }
    
    public void setOptions(final short field_10_options) {
        this.field_10_options = field_10_options;
    }
    
    public short getTickColor() {
        return this.field_11_tickColor;
    }
    
    public void setTickColor(final short field_11_tickColor) {
        this.field_11_tickColor = field_11_tickColor;
    }
    
    public short getZero3() {
        return this.field_12_zero5;
    }
    
    public void setZero3(final short field_12_zero3) {
        this.field_12_zero5 = field_12_zero3;
    }
    
    public void setAutoTextColor(final boolean value) {
        this.field_10_options = TickRecord.autoTextColor.setShortBoolean(this.field_10_options, value);
    }
    
    public boolean isAutoTextColor() {
        return TickRecord.autoTextColor.isSet(this.field_10_options);
    }
    
    public void setAutoTextBackground(final boolean value) {
        this.field_10_options = TickRecord.autoTextBackground.setShortBoolean(this.field_10_options, value);
    }
    
    public boolean isAutoTextBackground() {
        return TickRecord.autoTextBackground.isSet(this.field_10_options);
    }
    
    public void setRotation(final short value) {
        this.field_10_options = TickRecord.rotation.setShortValue(this.field_10_options, value);
    }
    
    public short getRotation() {
        return TickRecord.rotation.getShortValue(this.field_10_options);
    }
    
    public void setAutorotate(final boolean value) {
        this.field_10_options = TickRecord.autorotate.setShortBoolean(this.field_10_options, value);
    }
    
    public boolean isAutorotate() {
        return TickRecord.autorotate.isSet(this.field_10_options);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.TICK;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        final Map<String, Supplier<?>> m = new LinkedHashMap<String, Supplier<?>>();
        m.put("majorTickType", this::getMajorTickType);
        m.put("minorTickType", this::getMinorTickType);
        m.put("labelPosition", this::getLabelPosition);
        m.put("background", this::getBackground);
        m.put("labelColorRgb", this::getLabelColorRgb);
        m.put("zero1", this::getZero1);
        m.put("zero2", this::getZero2);
        m.put("options", GenericRecordUtil.getBitsAsString((Supplier<Number>)this::getOptions, new BitField[] { TickRecord.autoTextColor, TickRecord.autoTextBackground, TickRecord.autorotate }, new String[] { "AUTO_TEXT_COLOR", "AUTO_TEXT_BACKGROUND", "AUTO_ROTATE" }));
        m.put("rotation", this::getRotation);
        m.put("tickColor", this::getTickColor);
        m.put("zero3", this::getZero3);
        return Collections.unmodifiableMap((Map<? extends String, ? extends Supplier<?>>)m);
    }
    
    static {
        autoTextColor = BitFieldFactory.getInstance(1);
        autoTextBackground = BitFieldFactory.getInstance(2);
        rotation = BitFieldFactory.getInstance(28);
        autorotate = BitFieldFactory.getInstance(32);
    }
}
