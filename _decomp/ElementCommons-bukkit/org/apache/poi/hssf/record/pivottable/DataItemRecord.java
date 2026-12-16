// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.pivottable;

import org.apache.poi.common.Duplicatable;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.hssf.record.HSSFRecordTypes;
import org.apache.poi.util.StringUtil;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.hssf.record.StandardRecord;

public final class DataItemRecord extends StandardRecord
{
    public static final short sid = 197;
    private int isxvdData;
    private int iiftab;
    private int df;
    private int isxvd;
    private int isxvi;
    private int ifmt;
    private String name;
    
    public DataItemRecord(final DataItemRecord other) {
        super(other);
        this.isxvdData = other.isxvdData;
        this.iiftab = other.iiftab;
        this.df = other.df;
        this.isxvd = other.isxvd;
        this.isxvi = other.isxvi;
        this.ifmt = other.ifmt;
        this.name = other.name;
    }
    
    public DataItemRecord(final RecordInputStream in) {
        this.isxvdData = in.readUShort();
        this.iiftab = in.readUShort();
        this.df = in.readUShort();
        this.isxvd = in.readUShort();
        this.isxvi = in.readUShort();
        this.ifmt = in.readUShort();
        this.name = in.readString();
    }
    
    @Override
    protected void serialize(final LittleEndianOutput out) {
        out.writeShort(this.isxvdData);
        out.writeShort(this.iiftab);
        out.writeShort(this.df);
        out.writeShort(this.isxvd);
        out.writeShort(this.isxvi);
        out.writeShort(this.ifmt);
        StringUtil.writeUnicodeString(out, this.name);
    }
    
    @Override
    protected int getDataSize() {
        return 12 + StringUtil.getEncodedSize(this.name);
    }
    
    @Override
    public short getSid() {
        return 197;
    }
    
    @Override
    public DataItemRecord copy() {
        return new DataItemRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.DATA_ITEM;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("isxvdData", () -> this.isxvdData, "iiftab", () -> this.iiftab, "df", () -> this.df, "isxvd", () -> this.isxvd, "isxvi", () -> this.isxvi, "ifmt", () -> this.ifmt);
    }
}
