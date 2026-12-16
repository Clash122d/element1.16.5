// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;

public final class FooterRecord extends HeaderFooterBase
{
    public static final short sid = 21;
    
    public FooterRecord(final String text) {
        super(text);
    }
    
    public FooterRecord(final FooterRecord other) {
        super(other);
    }
    
    public FooterRecord(final RecordInputStream in) {
        super(in);
    }
    
    @Override
    public short getSid() {
        return 21;
    }
    
    @Override
    public FooterRecord copy() {
        return new FooterRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.FOOTER;
    }
}
