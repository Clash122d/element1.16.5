// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.eventusermodel.dummyrecord;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.hssf.record.HSSFRecordTypes;

public final class LastCellOfRowDummyRecord extends DummyRecordBase
{
    private final int row;
    private final int lastColumnNumber;
    
    public LastCellOfRowDummyRecord(final int row, final int lastColumnNumber) {
        this.row = row;
        this.lastColumnNumber = lastColumnNumber;
    }
    
    public int getRow() {
        return this.row;
    }
    
    public int getLastColumnNumber() {
        return this.lastColumnNumber;
    }
    
    @Override
    public LastCellOfRowDummyRecord copy() {
        return this;
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return null;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("row", this::getRow, "lastColumnNumber", this::getLastColumnNumber);
    }
}
