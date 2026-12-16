// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;

public final class HeaderRecord extends HeaderFooterBase
{
    public static final short sid = 20;
    
    public HeaderRecord(final String text) {
        super(text);
    }
    
    public HeaderRecord(final HeaderRecord other) {
        super(other);
    }
    
    public HeaderRecord(final RecordInputStream in) {
        super(in);
    }
    
    @Override
    public short getSid() {
        return 20;
    }
    
    @Override
    public HeaderRecord copy() {
        return new HeaderRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.HEADER;
    }
}
