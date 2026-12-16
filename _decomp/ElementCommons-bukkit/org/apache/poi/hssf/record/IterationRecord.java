// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.BitField;

public final class IterationRecord extends StandardRecord
{
    public static final short sid = 17;
    private static final BitField iterationOn;
    private int _flags;
    
    public IterationRecord(final IterationRecord other) {
        super(other);
        this._flags = other._flags;
    }
    
    public IterationRecord(final boolean iterateOn) {
        this._flags = IterationRecord.iterationOn.setBoolean(0, iterateOn);
    }
    
    public IterationRecord(final RecordInputStream in) {
        this._flags = in.readShort();
    }
    
    public void setIteration(final boolean iterate) {
        this._flags = IterationRecord.iterationOn.setBoolean(this._flags, iterate);
    }
    
    public boolean getIteration() {
        return IterationRecord.iterationOn.isSet(this._flags);
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this._flags);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 17;
    }
    
    @Override
    public IterationRecord copy() {
        return new IterationRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.ITERATION;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("flags", () -> this._flags, "iteration", this::getIteration);
    }
    
    static {
        iterationOn = BitFieldFactory.getInstance(1);
    }
}
