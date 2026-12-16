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

public final class SeriesLabelsRecord extends StandardRecord
{
    public static final short sid = 4108;
    private static final BitField showActual;
    private static final BitField showPercent;
    private static final BitField labelAsPercentage;
    private static final BitField smoothedLine;
    private static final BitField showLabel;
    private static final BitField showBubbleSizes;
    private short field_1_formatFlags;
    
    public SeriesLabelsRecord() {
    }
    
    public SeriesLabelsRecord(final SeriesLabelsRecord other) {
        super(other);
        this.field_1_formatFlags = other.field_1_formatFlags;
    }
    
    public SeriesLabelsRecord(final RecordInputStream in) {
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
        return 4108;
    }
    
    @Override
    public SeriesLabelsRecord copy() {
        return new SeriesLabelsRecord(this);
    }
    
    public short getFormatFlags() {
        return this.field_1_formatFlags;
    }
    
    public void setFormatFlags(final short field_1_formatFlags) {
        this.field_1_formatFlags = field_1_formatFlags;
    }
    
    public void setShowActual(final boolean value) {
        this.field_1_formatFlags = SeriesLabelsRecord.showActual.setShortBoolean(this.field_1_formatFlags, value);
    }
    
    public boolean isShowActual() {
        return SeriesLabelsRecord.showActual.isSet(this.field_1_formatFlags);
    }
    
    public void setShowPercent(final boolean value) {
        this.field_1_formatFlags = SeriesLabelsRecord.showPercent.setShortBoolean(this.field_1_formatFlags, value);
    }
    
    public boolean isShowPercent() {
        return SeriesLabelsRecord.showPercent.isSet(this.field_1_formatFlags);
    }
    
    public void setLabelAsPercentage(final boolean value) {
        this.field_1_formatFlags = SeriesLabelsRecord.labelAsPercentage.setShortBoolean(this.field_1_formatFlags, value);
    }
    
    public boolean isLabelAsPercentage() {
        return SeriesLabelsRecord.labelAsPercentage.isSet(this.field_1_formatFlags);
    }
    
    public void setSmoothedLine(final boolean value) {
        this.field_1_formatFlags = SeriesLabelsRecord.smoothedLine.setShortBoolean(this.field_1_formatFlags, value);
    }
    
    public boolean isSmoothedLine() {
        return SeriesLabelsRecord.smoothedLine.isSet(this.field_1_formatFlags);
    }
    
    public void setShowLabel(final boolean value) {
        this.field_1_formatFlags = SeriesLabelsRecord.showLabel.setShortBoolean(this.field_1_formatFlags, value);
    }
    
    public boolean isShowLabel() {
        return SeriesLabelsRecord.showLabel.isSet(this.field_1_formatFlags);
    }
    
    public void setShowBubbleSizes(final boolean value) {
        this.field_1_formatFlags = SeriesLabelsRecord.showBubbleSizes.setShortBoolean(this.field_1_formatFlags, value);
    }
    
    public boolean isShowBubbleSizes() {
        return SeriesLabelsRecord.showBubbleSizes.isSet(this.field_1_formatFlags);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.SERIES_LABELS;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("formatFlags", GenericRecordUtil.getBitsAsString((Supplier<Number>)this::getFormatFlags, new BitField[] { SeriesLabelsRecord.showActual, SeriesLabelsRecord.showPercent, SeriesLabelsRecord.labelAsPercentage, SeriesLabelsRecord.smoothedLine, SeriesLabelsRecord.showLabel, SeriesLabelsRecord.showBubbleSizes }, new String[] { "SHOW_ACTUAL", "SHOW_PERCENT", "LABEL_AS_PERCENTAGE", "SMOOTHED_LINE", "SHOW_LABEL", "SHOW_BUBBLE_SIZES" }));
    }
    
    static {
        showActual = BitFieldFactory.getInstance(1);
        showPercent = BitFieldFactory.getInstance(2);
        labelAsPercentage = BitFieldFactory.getInstance(4);
        smoothedLine = BitFieldFactory.getInstance(8);
        showLabel = BitFieldFactory.getInstance(16);
        showBubbleSizes = BitFieldFactory.getInstance(32);
    }
}
