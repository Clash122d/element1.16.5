// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;

public final class VerticalPageBreakRecord extends PageBreakRecord
{
    public static final short sid = 26;
    
    public VerticalPageBreakRecord() {
    }
    
    public VerticalPageBreakRecord(final VerticalPageBreakRecord other) {
        super(other);
    }
    
    public VerticalPageBreakRecord(final RecordInputStream in) {
        super(in);
    }
    
    @Override
    public short getSid() {
        return 26;
    }
    
    @Override
    public VerticalPageBreakRecord copy() {
        return new VerticalPageBreakRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.VERTICAL_PAGE_BREAK;
    }
}
