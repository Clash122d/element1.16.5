// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.hssf.record.common.FtrHeader;

public final class FeatHdrRecord extends StandardRecord
{
    public static final int SHAREDFEATURES_ISFPROTECTION = 2;
    public static final int SHAREDFEATURES_ISFFEC2 = 3;
    public static final int SHAREDFEATURES_ISFFACTOID = 4;
    public static final int SHAREDFEATURES_ISFLIST = 5;
    public static final short sid = 2151;
    private final FtrHeader futureHeader;
    private int isf_sharedFeatureType;
    private byte reserved;
    private long cbHdrData;
    private byte[] rgbHdrData;
    
    public FeatHdrRecord() {
        (this.futureHeader = new FtrHeader()).setRecordType((short)2151);
    }
    
    public FeatHdrRecord(final FeatHdrRecord other) {
        super(other);
        this.futureHeader = other.futureHeader.copy();
        this.isf_sharedFeatureType = other.isf_sharedFeatureType;
        this.reserved = other.reserved;
        this.cbHdrData = other.cbHdrData;
        this.rgbHdrData = (byte[])((other.rgbHdrData == null) ? null : ((byte[])other.rgbHdrData.clone()));
    }
    
    public FeatHdrRecord(final RecordInputStream in) {
        this.futureHeader = new FtrHeader(in);
        this.isf_sharedFeatureType = in.readShort();
        this.reserved = in.readByte();
        this.cbHdrData = in.readInt();
        this.rgbHdrData = in.readRemainder();
    }
    
    @Override
    public short getSid() {
        return 2151;
    }
    
    public void serialize(final LittleEndianOutput out) {
        this.futureHeader.serialize(out);
        out.writeShort(this.isf_sharedFeatureType);
        out.writeByte(this.reserved);
        out.writeInt((int)this.cbHdrData);
        out.write(this.rgbHdrData);
    }
    
    @Override
    protected int getDataSize() {
        return 19 + this.rgbHdrData.length;
    }
    
    @Override
    public FeatHdrRecord copy() {
        return new FeatHdrRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.FEAT_HDR;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("futureHeader", () -> this.futureHeader, "isf_sharedFeatureType", () -> this.isf_sharedFeatureType, "reserved", () -> this.reserved, "cbHdrData", () -> this.cbHdrData, "rgbHdrData", () -> this.rgbHdrData);
    }
}
