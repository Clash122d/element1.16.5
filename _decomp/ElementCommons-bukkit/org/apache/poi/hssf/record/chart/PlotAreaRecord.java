// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.chart;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.hssf.record.Record;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.hssf.record.HSSFRecordTypes;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.hssf.record.StandardRecord;

public final class PlotAreaRecord extends StandardRecord
{
    public static final short sid = 4149;
    
    public PlotAreaRecord() {
    }
    
    public PlotAreaRecord(final RecordInputStream in) {
    }
    
    public void serialize(final LittleEndianOutput out) {
    }
    
    @Override
    protected int getDataSize() {
        return 0;
    }
    
    @Override
    public short getSid() {
        return 4149;
    }
    
    @Override
    public PlotAreaRecord copy() {
        return new PlotAreaRecord();
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.PLOT_AREA;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return null;
    }
}
