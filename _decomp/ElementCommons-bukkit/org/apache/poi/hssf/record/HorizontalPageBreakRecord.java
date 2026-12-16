// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;

public final class HorizontalPageBreakRecord extends PageBreakRecord
{
    public static final short sid = 27;
    
    public HorizontalPageBreakRecord() {
    }
    
    public HorizontalPageBreakRecord(final HorizontalPageBreakRecord other) {
        super(other);
    }
    
    public HorizontalPageBreakRecord(final RecordInputStream in) {
        super(in);
    }
    
    @Override
    public short getSid() {
        return 27;
    }
    
    @Override
    public HorizontalPageBreakRecord copy() {
        return new HorizontalPageBreakRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.HORIZONTAL_PAGE_BREAK;
    }
}
