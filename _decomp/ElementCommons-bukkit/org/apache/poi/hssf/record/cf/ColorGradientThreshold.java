// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.cf;

import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.common.usermodel.GenericRecord;
import org.apache.poi.common.Duplicatable;

public final class ColorGradientThreshold extends Threshold implements Duplicatable, GenericRecord
{
    private double position;
    
    public ColorGradientThreshold() {
        this.position = 0.0;
    }
    
    public ColorGradientThreshold(final ColorGradientThreshold other) {
        super(other);
        this.position = other.position;
    }
    
    public ColorGradientThreshold(final LittleEndianInput in) {
        super(in);
        this.position = in.readDouble();
    }
    
    public double getPosition() {
        return this.position;
    }
    
    public void setPosition(final double position) {
        this.position = position;
    }
    
    @Override
    public int getDataLength() {
        return super.getDataLength() + 8;
    }
    
    @Override
    public ColorGradientThreshold copy() {
        return new ColorGradientThreshold(this);
    }
    
    @Override
    public void serialize(final LittleEndianOutput out) {
        super.serialize(out);
        out.writeDouble(this.position);
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("position", this::getPosition);
    }
}
