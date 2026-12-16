// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.chart;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.hssf.record.HSSFRecordTypes;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.hssf.record.StandardRecord;

public final class FontIndexRecord extends StandardRecord
{
    public static final short sid = 4134;
    private short field_1_fontIndex;
    
    public FontIndexRecord() {
    }
    
    public FontIndexRecord(final FontIndexRecord other) {
        super(other);
        this.field_1_fontIndex = other.field_1_fontIndex;
    }
    
    public FontIndexRecord(final RecordInputStream in) {
        this.field_1_fontIndex = in.readShort();
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_fontIndex);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 4134;
    }
    
    @Override
    public FontIndexRecord copy() {
        return new FontIndexRecord(this);
    }
    
    public short getFontIndex() {
        return this.field_1_fontIndex;
    }
    
    public void setFontIndex(final short field_1_fontIndex) {
        this.field_1_fontIndex = field_1_fontIndex;
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.FONT_INDEX;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("fontIdex", this::getFontIndex);
    }
}
