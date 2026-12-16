// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.hssf.util.RKUtil;

public final class RKRecord extends CellRecord
{
    public static final short sid = 638;
    public static final short RK_IEEE_NUMBER = 0;
    public static final short RK_IEEE_NUMBER_TIMES_100 = 1;
    public static final short RK_INTEGER = 2;
    public static final short RK_INTEGER_TIMES_100 = 3;
    private int field_4_rk_number;
    
    public RKRecord(final RKRecord other) {
        super(other);
        this.field_4_rk_number = other.field_4_rk_number;
    }
    
    public RKRecord(final RecordInputStream in) {
        super(in);
        this.field_4_rk_number = in.readInt();
    }
    
    public double getRKNumber() {
        return RKUtil.decodeNumber(this.field_4_rk_number);
    }
    
    @Override
    protected String getRecordName() {
        return "RK";
    }
    
    @Override
    protected void serializeValue(final LittleEndianOutput out) {
        out.writeInt(this.field_4_rk_number);
    }
    
    @Override
    protected int getValueDataSize() {
        return 4;
    }
    
    @Override
    public short getSid() {
        return 638;
    }
    
    @Override
    public RKRecord copy() {
        return new RKRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.RK;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("base", () -> super.getGenericProperties(), "rkNumber", this::getRKNumber);
    }
}
