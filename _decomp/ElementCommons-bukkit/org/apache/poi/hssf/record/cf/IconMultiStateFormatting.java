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
import java.util.function.Function;
import java.util.stream.Stream;
import org.apache.poi.util.BitField;
import org.apache.poi.util.POILogger;
import org.apache.poi.common.usermodel.GenericRecord;
import org.apache.poi.common.Duplicatable;

public final class IconMultiStateFormatting implements Duplicatable, GenericRecord
{
    private static final POILogger LOG;
    private static BitField ICON_ONLY;
    private static BitField REVERSED;
    private org.apache.poi.ss.usermodel.IconMultiStateFormatting.IconSet iconSet;
    private byte options;
    private Threshold[] thresholds;
    
    public IconMultiStateFormatting() {
        this.iconSet = org.apache.poi.ss.usermodel.IconMultiStateFormatting.IconSet.GYR_3_TRAFFIC_LIGHTS;
        this.options = 0;
        this.thresholds = new Threshold[this.iconSet.num];
    }
    
    public IconMultiStateFormatting(final IconMultiStateFormatting other) {
        this.iconSet = other.iconSet;
        this.options = other.options;
        if (other.thresholds != null) {
            this.thresholds = Stream.of(other.thresholds).map((Function<? super Threshold, ?>)Threshold::copy).toArray(Threshold[]::new);
        }
    }
    
    public IconMultiStateFormatting(final LittleEndianInput in) {
        in.readShort();
        in.readByte();
        final int num = in.readByte();
        final int set = in.readByte();
        this.iconSet = org.apache.poi.ss.usermodel.IconMultiStateFormatting.IconSet.byId(set);
        if (this.iconSet.num != num) {
            IconMultiStateFormatting.LOG.log(5, "Inconsistent Icon Set defintion, found " + this.iconSet + " but defined as " + num + " entries");
        }
        this.options = in.readByte();
        this.thresholds = new Threshold[this.iconSet.num];
        for (int i = 0; i < this.thresholds.length; ++i) {
            this.thresholds[i] = new IconMultiStateThreshold(in);
        }
    }
    
    public org.apache.poi.ss.usermodel.IconMultiStateFormatting.IconSet getIconSet() {
        return this.iconSet;
    }
    
    public void setIconSet(final org.apache.poi.ss.usermodel.IconMultiStateFormatting.IconSet set) {
        this.iconSet = set;
    }
    
    public Threshold[] getThresholds() {
        return this.thresholds;
    }
    
    public void setThresholds(final Threshold[] thresholds) {
        this.thresholds = (Threshold[])((thresholds == null) ? null : ((Threshold[])thresholds.clone()));
    }
    
    public boolean isIconOnly() {
        return IconMultiStateFormatting.ICON_ONLY.isSet(this.options);
    }
    
    public void setIconOnly(final boolean only) {
        this.options = IconMultiStateFormatting.ICON_ONLY.setByteBoolean(this.options, only);
    }
    
    public boolean isReversed() {
        return IconMultiStateFormatting.REVERSED.isSet(this.options);
    }
    
    public void setReversed(final boolean rev) {
        this.options = IconMultiStateFormatting.REVERSED.setByteBoolean(this.options, rev);
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("iconSet", this::getIconSet, "iconOnly", this::isIconOnly, "reversed", this::isReversed, "thresholds", this::getThresholds);
    }
    
    @Override
    public String toString() {
        return GenericRecordJsonWriter.marshal(this);
    }
    
    @Override
    public IconMultiStateFormatting copy() {
        return new IconMultiStateFormatting(this);
    }
    
    public int getDataLength() {
        int len = 6;
        for (final Threshold t : this.thresholds) {
            len += t.getDataLength();
        }
        return len;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(0);
        out.writeByte(0);
        out.writeByte(this.iconSet.num);
        out.writeByte(this.iconSet.id);
        out.writeByte(this.options);
        for (final Threshold t : this.thresholds) {
            t.serialize(out);
        }
    }
    
    static {
        LOG = POILogFactory.getLogger(IconMultiStateFormatting.class);
        IconMultiStateFormatting.ICON_ONLY = BitFieldFactory.getInstance(1);
        IconMultiStateFormatting.REVERSED = BitFieldFactory.getInstance(4);
    }
}
