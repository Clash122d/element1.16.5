// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.ss.util.CellRangeAddress;

public final class CFHeaderRecord extends CFHeaderBase
{
    public static final short sid = 432;
    
    public CFHeaderRecord() {
        this.createEmpty();
    }
    
    public CFHeaderRecord(final CFHeaderRecord other) {
        super(other);
    }
    
    public CFHeaderRecord(final CellRangeAddress[] regions, final int nRules) {
        super(regions, nRules);
    }
    
    public CFHeaderRecord(final RecordInputStream in) {
        this.read(in);
    }
    
    @Override
    protected String getRecordName() {
        return "CFHEADER";
    }
    
    @Override
    public short getSid() {
        return 432;
    }
    
    @Override
    public CFHeaderRecord copy() {
        return new CFHeaderRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.CF_HEADER;
    }
}
