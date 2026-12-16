// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class CodepageRecord extends StandardRecord
{
    public static final short sid = 66;
    public static final short CODEPAGE = 1200;
    private short field_1_codepage;
    
    public CodepageRecord() {
    }
    
    public CodepageRecord(final CodepageRecord other) {
        super(other);
        this.field_1_codepage = other.field_1_codepage;
    }
    
    public CodepageRecord(final RecordInputStream in) {
        this.field_1_codepage = in.readShort();
    }
    
    public void setCodepage(final short cp) {
        this.field_1_codepage = cp;
    }
    
    public short getCodepage() {
        return this.field_1_codepage;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.getCodepage());
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 66;
    }
    
    @Override
    public CodepageRecord copy() {
        return new CodepageRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.CODEPAGE;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("codepage", this::getCodepage);
    }
}
