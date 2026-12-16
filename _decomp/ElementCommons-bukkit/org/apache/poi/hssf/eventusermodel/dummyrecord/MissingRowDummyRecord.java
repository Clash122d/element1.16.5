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

public final class MissingRowDummyRecord extends DummyRecordBase
{
    private final int rowNumber;
    
    public MissingRowDummyRecord(final int rowNumber) {
        this.rowNumber = rowNumber;
    }
    
    public int getRowNumber() {
        return this.rowNumber;
    }
    
    @Override
    public MissingRowDummyRecord copy() {
        return this;
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return null;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("rowNumber", this::getRowNumber);
    }
}
