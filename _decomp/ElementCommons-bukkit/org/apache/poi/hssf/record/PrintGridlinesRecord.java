// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class PrintGridlinesRecord extends StandardRecord
{
    public static final short sid = 43;
    private short field_1_print_gridlines;
    
    public PrintGridlinesRecord() {
    }
    
    public PrintGridlinesRecord(final PrintGridlinesRecord other) {
        super(other);
        this.field_1_print_gridlines = other.field_1_print_gridlines;
    }
    
    public PrintGridlinesRecord(final RecordInputStream in) {
        this.field_1_print_gridlines = in.readShort();
    }
    
    public void setPrintGridlines(final boolean pg) {
        this.field_1_print_gridlines = (short)(pg ? 1 : 0);
    }
    
    public boolean getPrintGridlines() {
        return this.field_1_print_gridlines == 1;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_print_gridlines);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 43;
    }
    
    @Override
    public PrintGridlinesRecord copy() {
        return new PrintGridlinesRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.PRINT_GRIDLINES;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("printGridlines", this::getPrintGridlines);
    }
}
