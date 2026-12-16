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

public final class UseSelFSRecord extends StandardRecord
{
    public static final short sid = 352;
    private static final BitField useNaturalLanguageFormulasFlag;
    private int _options;
    
    private UseSelFSRecord(final UseSelFSRecord other) {
        super(other);
        this._options = other._options;
    }
    
    private UseSelFSRecord(final int options) {
        this._options = options;
    }
    
    public UseSelFSRecord(final RecordInputStream in) {
        this(in.readUShort());
    }
    
    public UseSelFSRecord(final boolean b) {
        this(0);
        this._options = UseSelFSRecord.useNaturalLanguageFormulasFlag.setBoolean(this._options, b);
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this._options);
    }
    
    @Override
    protected int getDataSize() {
        return 2;
    }
    
    @Override
    public short getSid() {
        return 352;
    }
    
    @Override
    public UseSelFSRecord copy() {
        return new UseSelFSRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.USE_SEL_FS;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("options", GenericRecordUtil.getBitsAsString(() -> this._options, new BitField[] { UseSelFSRecord.useNaturalLanguageFormulasFlag }, new String[] { "USE_NATURAL_LANGUAGE_FORMULAS_FLAG" }));
    }
    
    static {
        useNaturalLanguageFormulasFlag = BitFieldFactory.getInstance(1);
    }
}
