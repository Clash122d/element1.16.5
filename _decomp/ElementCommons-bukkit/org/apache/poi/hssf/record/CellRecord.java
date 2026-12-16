// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public abstract class CellRecord extends StandardRecord implements CellValueRecordInterface
{
    private int _rowIndex;
    private int _columnIndex;
    private int _formatIndex;
    
    protected CellRecord() {
    }
    
    protected CellRecord(final CellRecord other) {
        super(other);
        this._rowIndex = other.getRow();
        this._columnIndex = other.getColumn();
        this._formatIndex = other.getXFIndex();
    }
    
    protected CellRecord(final RecordInputStream in) {
        this._rowIndex = in.readUShort();
        this._columnIndex = in.readUShort();
        this._formatIndex = in.readUShort();
    }
    
    @Override
    public final void setRow(final int row) {
        this._rowIndex = row;
    }
    
    @Override
    public final void setColumn(final short col) {
        this._columnIndex = col;
    }
    
    @Override
    public final void setXFIndex(final short xf) {
        this._formatIndex = xf;
    }
    
    @Override
    public final int getRow() {
        return this._rowIndex;
    }
    
    @Override
    public final short getColumn() {
        return (short)this._columnIndex;
    }
    
    @Override
    public final short getXFIndex() {
        return (short)this._formatIndex;
    }
    
    protected abstract String getRecordName();
    
    protected abstract void serializeValue(final LittleEndianOutput p0);
    
    protected abstract int getValueDataSize();
    
    public final void serialize(final LittleEndianOutput out) {
        out.writeShort(this.getRow());
        out.writeShort(this.getColumn());
        out.writeShort(this.getXFIndex());
        this.serializeValue(out);
    }
    
    @Override
    protected final int getDataSize() {
        return 6 + this.getValueDataSize();
    }
    
    @Override
    public abstract CellRecord copy();
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("row", this::getRow, "col", this::getColumn, "xfIndex", this::getXFIndex);
    }
}
