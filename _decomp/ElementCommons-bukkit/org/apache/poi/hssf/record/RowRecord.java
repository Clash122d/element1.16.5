// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.common.Duplicatable;
import java.util.Collections;
import org.apache.poi.util.GenericRecordUtil;
import java.util.LinkedHashMap;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.BitField;

public final class RowRecord extends StandardRecord
{
    public static final short sid = 520;
    public static final int ENCODED_SIZE = 20;
    private static final int OPTION_BITS_ALWAYS_SET = 256;
    private static final BitField outlineLevel;
    private static final BitField collapsed;
    private static final BitField zeroHeight;
    private static final BitField badFontHeight;
    private static final BitField formatted;
    private static final BitField xfIndex;
    private static final BitField topBorder;
    private static final BitField bottomBorder;
    private static final BitField phoneticGuide;
    private int field_1_row_number;
    private int field_2_first_col;
    private int field_3_last_col;
    private short field_4_height;
    private short field_5_optimize;
    private short field_6_reserved;
    private int field_7_option_flags;
    private int field_8_option_flags;
    
    public RowRecord(final RowRecord other) {
        super(other);
        this.field_1_row_number = other.field_1_row_number;
        this.field_2_first_col = other.field_2_first_col;
        this.field_3_last_col = other.field_3_last_col;
        this.field_4_height = other.field_4_height;
        this.field_5_optimize = other.field_5_optimize;
        this.field_6_reserved = other.field_6_reserved;
        this.field_7_option_flags = other.field_7_option_flags;
        this.field_8_option_flags = other.field_8_option_flags;
    }
    
    public RowRecord(final int rowNumber) {
        if (rowNumber < 0) {
            throw new IllegalArgumentException("Invalid row number (" + rowNumber + ")");
        }
        this.field_1_row_number = rowNumber;
        this.field_4_height = 255;
        this.field_5_optimize = 0;
        this.field_6_reserved = 0;
        this.field_7_option_flags = 256;
        this.field_8_option_flags = 15;
        this.setEmpty();
    }
    
    public RowRecord(final RecordInputStream in) {
        this.field_1_row_number = in.readUShort();
        if (this.field_1_row_number < 0) {
            throw new IllegalArgumentException("Invalid row number " + this.field_1_row_number + " found in InputStream");
        }
        this.field_2_first_col = in.readShort();
        this.field_3_last_col = in.readShort();
        this.field_4_height = in.readShort();
        this.field_5_optimize = in.readShort();
        this.field_6_reserved = in.readShort();
        this.field_7_option_flags = in.readShort();
        this.field_8_option_flags = in.readShort();
    }
    
    public void setEmpty() {
        this.field_2_first_col = 0;
        this.field_3_last_col = 0;
    }
    
    public boolean isEmpty() {
        return (this.field_2_first_col | this.field_3_last_col) == 0x0;
    }
    
    public void setRowNumber(final int row) {
        this.field_1_row_number = row;
    }
    
    public void setFirstCol(final int col) {
        this.field_2_first_col = col;
    }
    
    public void setLastCol(final int col) {
        this.field_3_last_col = col;
    }
    
    public void setHeight(final short height) {
        this.field_4_height = height;
    }
    
    public void setOptimize(final short optimize) {
        this.field_5_optimize = optimize;
    }
    
    public void setOutlineLevel(final short ol) {
        this.field_7_option_flags = RowRecord.outlineLevel.setValue(this.field_7_option_flags, ol);
    }
    
    public void setColapsed(final boolean c) {
        this.field_7_option_flags = RowRecord.collapsed.setBoolean(this.field_7_option_flags, c);
    }
    
    public void setZeroHeight(final boolean z) {
        this.field_7_option_flags = RowRecord.zeroHeight.setBoolean(this.field_7_option_flags, z);
    }
    
    public void setBadFontHeight(final boolean f) {
        this.field_7_option_flags = RowRecord.badFontHeight.setBoolean(this.field_7_option_flags, f);
    }
    
    public void setFormatted(final boolean f) {
        this.field_7_option_flags = RowRecord.formatted.setBoolean(this.field_7_option_flags, f);
    }
    
    public void setXFIndex(final short index) {
        this.field_8_option_flags = RowRecord.xfIndex.setValue(this.field_8_option_flags, index);
    }
    
    public void setTopBorder(final boolean f) {
        this.field_8_option_flags = RowRecord.topBorder.setBoolean(this.field_8_option_flags, f);
    }
    
    public void setBottomBorder(final boolean f) {
        this.field_8_option_flags = RowRecord.bottomBorder.setBoolean(this.field_8_option_flags, f);
    }
    
    public void setPhoeneticGuide(final boolean f) {
        this.field_8_option_flags = RowRecord.phoneticGuide.setBoolean(this.field_8_option_flags, f);
    }
    
    public int getRowNumber() {
        return this.field_1_row_number;
    }
    
    public int getFirstCol() {
        return this.field_2_first_col;
    }
    
    public int getLastCol() {
        return this.field_3_last_col;
    }
    
    public short getHeight() {
        return this.field_4_height;
    }
    
    public short getOptimize() {
        return this.field_5_optimize;
    }
    
    public short getOptionFlags() {
        return (short)this.field_7_option_flags;
    }
    
    public short getOutlineLevel() {
        return (short)RowRecord.outlineLevel.getValue(this.field_7_option_flags);
    }
    
    public boolean getColapsed() {
        return RowRecord.collapsed.isSet(this.field_7_option_flags);
    }
    
    public boolean getZeroHeight() {
        return RowRecord.zeroHeight.isSet(this.field_7_option_flags);
    }
    
    public boolean getBadFontHeight() {
        return RowRecord.badFontHeight.isSet(this.field_7_option_flags);
    }
    
    public boolean getFormatted() {
        return RowRecord.formatted.isSet(this.field_7_option_flags);
    }
    
    public short getOptionFlags2() {
        return (short)this.field_8_option_flags;
    }
    
    public short getXFIndex() {
        return RowRecord.xfIndex.getShortValue((short)this.field_8_option_flags);
    }
    
    public boolean getTopBorder() {
        return RowRecord.topBorder.isSet(this.field_8_option_flags);
    }
    
    public boolean getBottomBorder() {
        return RowRecord.bottomBorder.isSet(this.field_8_option_flags);
    }
    
    public boolean getPhoeneticGuide() {
        return RowRecord.phoneticGuide.isSet(this.field_8_option_flags);
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.getRowNumber());
        out.writeShort((this.getFirstCol() == -1) ? 0 : this.getFirstCol());
        out.writeShort((this.getLastCol() == -1) ? 0 : this.getLastCol());
        out.writeShort(this.getHeight());
        out.writeShort(this.getOptimize());
        out.writeShort(this.field_6_reserved);
        out.writeShort(this.getOptionFlags());
        out.writeShort(this.getOptionFlags2());
    }
    
    @Override
    protected int getDataSize() {
        return 16;
    }
    
    @Override
    public short getSid() {
        return 520;
    }
    
    @Override
    public RowRecord copy() {
        return new RowRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.ROW;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        final Map<String, Supplier<?>> m = new LinkedHashMap<String, Supplier<?>>();
        m.put("rowNumber", this::getRowNumber);
        m.put("firstCol", this::getFirstCol);
        m.put("lastCol", this::getLastCol);
        m.put("height", this::getHeight);
        m.put("optimized", this::getOptimize);
        m.put("reserved", () -> this.field_6_reserved);
        m.put("options", GenericRecordUtil.getBitsAsString((Supplier<Number>)this::getOptionFlags, new BitField[] { RowRecord.collapsed, RowRecord.zeroHeight, RowRecord.badFontHeight, RowRecord.formatted }, new String[] { "COLAPSED", "ZERO_HEIGHT", "BAD_FONT_HEIGHT", "FORMATTED" }));
        m.put("outlineLevel", this::getOutlineLevel);
        m.put("optionFlags2", GenericRecordUtil.getBitsAsString((Supplier<Number>)this::getOptionFlags2, new BitField[] { RowRecord.topBorder, RowRecord.bottomBorder, RowRecord.phoneticGuide }, new String[] { "TOP_BORDER", "BOTTOM_BORDER", "PHOENETIC_GUIDE" }));
        m.put("xfIndex", this::getXFIndex);
        return Collections.unmodifiableMap((Map<? extends String, ? extends Supplier<?>>)m);
    }
    
    static {
        outlineLevel = BitFieldFactory.getInstance(7);
        collapsed = BitFieldFactory.getInstance(16);
        zeroHeight = BitFieldFactory.getInstance(32);
        badFontHeight = BitFieldFactory.getInstance(64);
        formatted = BitFieldFactory.getInstance(128);
        xfIndex = BitFieldFactory.getInstance(4095);
        topBorder = BitFieldFactory.getInstance(4096);
        bottomBorder = BitFieldFactory.getInstance(8192);
        phoneticGuide = BitFieldFactory.getInstance(16384);
    }
}
