// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.Arrays;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.ss.util.CellRangeAddressList;
import java.util.function.Function;
import java.util.stream.Stream;
import org.apache.poi.ss.util.CellRangeAddress;

public final class MergeCellsRecord extends StandardRecord
{
    public static final short sid = 229;
    private final CellRangeAddress[] _regions;
    private final int _startIndex;
    private final int _numberOfRegions;
    
    public MergeCellsRecord(final MergeCellsRecord other) {
        super(other);
        this._regions = (CellRangeAddress[])((other._regions == null) ? null : ((CellRangeAddress[])Stream.of(other._regions).map((Function<? super CellRangeAddress, ?>)CellRangeAddress::copy).toArray(CellRangeAddress[]::new)));
        this._startIndex = other._startIndex;
        this._numberOfRegions = other._numberOfRegions;
    }
    
    public MergeCellsRecord(final CellRangeAddress[] regions, final int startIndex, final int numberOfRegions) {
        this._regions = regions;
        this._startIndex = startIndex;
        this._numberOfRegions = numberOfRegions;
    }
    
    public MergeCellsRecord(final RecordInputStream in) {
        final int nRegions = in.readUShort();
        final CellRangeAddress[] cras = new CellRangeAddress[nRegions];
        for (int i = 0; i < nRegions; ++i) {
            cras[i] = new CellRangeAddress(in);
        }
        this._numberOfRegions = nRegions;
        this._startIndex = 0;
        this._regions = cras;
    }
    
    public short getNumAreas() {
        return (short)this._numberOfRegions;
    }
    
    public CellRangeAddress getAreaAt(final int index) {
        return this._regions[this._startIndex + index];
    }
    
    @Override
    protected int getDataSize() {
        return CellRangeAddressList.getEncodedSize(this._numberOfRegions);
    }
    
    @Override
    public short getSid() {
        return 229;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this._numberOfRegions);
        for (int i = 0; i < this._numberOfRegions; ++i) {
            this._regions[this._startIndex + i].serialize(out);
        }
    }
    
    @Override
    public MergeCellsRecord copy() {
        return new MergeCellsRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.MERGE_CELLS;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("numRegions", this::getNumAreas, "regions", () -> Arrays.copyOfRange(this._regions, this._startIndex, this._startIndex + this._numberOfRegions));
    }
}
