// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.cf;

import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.GenericRecordJsonWriter;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.hssf.record.common.ExtendedColor;
import org.apache.poi.util.BitField;
import org.apache.poi.util.POILogger;
import org.apache.poi.common.usermodel.GenericRecord;
import org.apache.poi.common.Duplicatable;

public final class DataBarFormatting implements Duplicatable, GenericRecord
{
    private static final POILogger LOG;
    private static final BitField ICON_ONLY;
    private static final BitField REVERSED;
    private byte options;
    private byte percentMin;
    private byte percentMax;
    private ExtendedColor color;
    private DataBarThreshold thresholdMin;
    private DataBarThreshold thresholdMax;
    
    public DataBarFormatting() {
        this.options = 2;
    }
    
    public DataBarFormatting(final DataBarFormatting other) {
        this.options = other.options;
        this.percentMin = other.percentMin;
        this.percentMax = other.percentMax;
        this.color = ((other.color == null) ? null : other.color.copy());
        this.thresholdMin = ((other.thresholdMin == null) ? null : other.thresholdMin.copy());
        this.thresholdMax = ((other.thresholdMax == null) ? null : other.thresholdMax.copy());
    }
    
    public DataBarFormatting(final LittleEndianInput in) {
        in.readShort();
        in.readByte();
        this.options = in.readByte();
        this.percentMin = in.readByte();
        this.percentMax = in.readByte();
        if (this.percentMin < 0 || this.percentMin > 100) {
            DataBarFormatting.LOG.log(5, "Inconsistent Minimum Percentage found " + this.percentMin);
        }
        if (this.percentMax < 0 || this.percentMax > 100) {
            DataBarFormatting.LOG.log(5, "Inconsistent Minimum Percentage found " + this.percentMin);
        }
        this.color = new ExtendedColor(in);
        this.thresholdMin = new DataBarThreshold(in);
        this.thresholdMax = new DataBarThreshold(in);
    }
    
    public boolean isIconOnly() {
        return this.getOptionFlag(DataBarFormatting.ICON_ONLY);
    }
    
    public void setIconOnly(final boolean only) {
        this.setOptionFlag(only, DataBarFormatting.ICON_ONLY);
    }
    
    public boolean isReversed() {
        return this.getOptionFlag(DataBarFormatting.REVERSED);
    }
    
    public void setReversed(final boolean rev) {
        this.setOptionFlag(rev, DataBarFormatting.REVERSED);
    }
    
    private boolean getOptionFlag(final BitField field) {
        final int value = field.getValue(this.options);
        return value != 0;
    }
    
    private void setOptionFlag(final boolean option, final BitField field) {
        this.options = field.setByteBoolean(this.options, option);
    }
    
    public byte getPercentMin() {
        return this.percentMin;
    }
    
    public void setPercentMin(final byte percentMin) {
        this.percentMin = percentMin;
    }
    
    public byte getPercentMax() {
        return this.percentMax;
    }
    
    public void setPercentMax(final byte percentMax) {
        this.percentMax = percentMax;
    }
    
    public ExtendedColor getColor() {
        return this.color;
    }
    
    public void setColor(final ExtendedColor color) {
        this.color = color;
    }
    
    public DataBarThreshold getThresholdMin() {
        return this.thresholdMin;
    }
    
    public void setThresholdMin(final DataBarThreshold thresholdMin) {
        this.thresholdMin = thresholdMin;
    }
    
    public DataBarThreshold getThresholdMax() {
        return this.thresholdMax;
    }
    
    public void setThresholdMax(final DataBarThreshold thresholdMax) {
        this.thresholdMax = thresholdMax;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("options", GenericRecordUtil.getBitsAsString(() -> this.options, new BitField[] { DataBarFormatting.ICON_ONLY, DataBarFormatting.REVERSED }, new String[] { "ICON_ONLY", "REVERSED" }), "color", this::getColor, "percentMin", this::getPercentMin, "percentMax", this::getPercentMax, "thresholdMin", this::getThresholdMin, "thresholdMax", this::getThresholdMax);
    }
    
    @Override
    public String toString() {
        return GenericRecordJsonWriter.marshal(this);
    }
    
    @Override
    public DataBarFormatting copy() {
        return new DataBarFormatting(this);
    }
    
    public int getDataLength() {
        return 6 + this.color.getDataLength() + this.thresholdMin.getDataLength() + this.thresholdMax.getDataLength();
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(0);
        out.writeByte(0);
        out.writeByte(this.options);
        out.writeByte(this.percentMin);
        out.writeByte(this.percentMax);
        this.color.serialize(out);
        this.thresholdMin.serialize(out);
        this.thresholdMax.serialize(out);
    }
    
    static {
        LOG = POILogFactory.getLogger(DataBarFormatting.class);
        ICON_ONLY = BitFieldFactory.getInstance(1);
        REVERSED = BitFieldFactory.getInstance(4);
    }
}
