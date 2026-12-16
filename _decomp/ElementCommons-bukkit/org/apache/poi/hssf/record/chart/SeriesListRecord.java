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

public final class SeriesListRecord extends StandardRecord
{
    public static final short sid = 4118;
    private short[] field_1_seriesNumbers;
    
    public SeriesListRecord(final SeriesListRecord other) {
        super(other);
        this.field_1_seriesNumbers = (short[])((other.field_1_seriesNumbers == null) ? null : ((short[])other.field_1_seriesNumbers.clone()));
    }
    
    public SeriesListRecord(final short[] seriesNumbers) {
        this.field_1_seriesNumbers = (short[])((seriesNumbers == null) ? null : ((short[])seriesNumbers.clone()));
    }
    
    public SeriesListRecord(final RecordInputStream in) {
        final int nItems = in.readUShort();
        final short[] ss = new short[nItems];
        for (int i = 0; i < nItems; ++i) {
            ss[i] = in.readShort();
        }
        this.field_1_seriesNumbers = ss;
    }
    
    public void serialize(final LittleEndianOutput out) {
        final int nItems = this.field_1_seriesNumbers.length;
        out.writeShort(nItems);
        for (final short field_1_seriesNumber : this.field_1_seriesNumbers) {
            out.writeShort(field_1_seriesNumber);
        }
    }
    
    @Override
    protected int getDataSize() {
        return this.field_1_seriesNumbers.length * 2 + 2;
    }
    
    @Override
    public short getSid() {
        return 4118;
    }
    
    @Override
    public SeriesListRecord copy() {
        return new SeriesListRecord(this);
    }
    
    public short[] getSeriesNumbers() {
        return this.field_1_seriesNumbers;
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.SERIES_LIST;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("seriesNumbers", this::getSeriesNumbers);
    }
}
