// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.common;

import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.common.usermodel.GenericRecord;
import org.apache.poi.util.GenericRecordJsonWriter;
import org.apache.poi.hssf.record.RecordInputStream;

public final class FeatSmartTag implements SharedFeature
{
    private byte[] data;
    
    public FeatSmartTag() {
        this.data = new byte[0];
    }
    
    public FeatSmartTag(final FeatSmartTag other) {
        this.data = (byte[])((other.data == null) ? null : ((byte[])other.data.clone()));
    }
    
    public FeatSmartTag(final RecordInputStream in) {
        this.data = in.readRemainder();
    }
    
    @Override
    public String toString() {
        return GenericRecordJsonWriter.marshal(this);
    }
    
    @Override
    public int getDataSize() {
        return this.data.length;
    }
    
    @Override
    public void serialize(final LittleEndianOutput out) {
        out.write(this.data);
    }
    
    @Override
    public FeatSmartTag copy() {
        return new FeatSmartTag(this);
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("data", () -> this.data);
    }
}
