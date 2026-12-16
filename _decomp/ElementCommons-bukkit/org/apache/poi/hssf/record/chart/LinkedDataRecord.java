// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.chart;

import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.common.Duplicatable;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.hssf.record.HSSFRecordTypes;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.hssf.record.RecordInputStream;
import org.apache.poi.ss.formula.Formula;
import org.apache.poi.util.BitField;
import org.apache.poi.hssf.record.StandardRecord;

public final class LinkedDataRecord extends StandardRecord
{
    public static final short sid = 4177;
    public static final byte LINK_TYPE_TITLE_OR_TEXT = 0;
    public static final byte LINK_TYPE_VALUES = 1;
    public static final byte LINK_TYPE_CATEGORIES = 2;
    public static final byte LINK_TYPE_SECONDARY_CATEGORIES = 3;
    public static final byte REFERENCE_TYPE_DEFAULT_CATEGORIES = 0;
    public static final byte REFERENCE_TYPE_DIRECT = 1;
    public static final byte REFERENCE_TYPE_WORKSHEET = 2;
    public static final byte REFERENCE_TYPE_NOT_USED = 3;
    public static final byte REFERENCE_TYPE_ERROR_REPORTED = 4;
    private static final BitField customNumberFormat;
    private byte field_1_linkType;
    private byte field_2_referenceType;
    private short field_3_options;
    private short field_4_indexNumberFmtRecord;
    private Formula field_5_formulaOfLink;
    
    public LinkedDataRecord() {
    }
    
    public LinkedDataRecord(final LinkedDataRecord other) {
        super(other);
        this.field_1_linkType = other.field_1_linkType;
        this.field_2_referenceType = other.field_2_referenceType;
        this.field_3_options = other.field_3_options;
        this.field_4_indexNumberFmtRecord = other.field_4_indexNumberFmtRecord;
        this.field_5_formulaOfLink = ((other.field_5_formulaOfLink == null) ? null : other.field_5_formulaOfLink.copy());
    }
    
    public LinkedDataRecord(final RecordInputStream in) {
        this.field_1_linkType = in.readByte();
        this.field_2_referenceType = in.readByte();
        this.field_3_options = in.readShort();
        this.field_4_indexNumberFmtRecord = in.readShort();
        final int encodedTokenLen = in.readUShort();
        this.field_5_formulaOfLink = Formula.read(encodedTokenLen, in);
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeByte(this.field_1_linkType);
        out.writeByte(this.field_2_referenceType);
        out.writeShort(this.field_3_options);
        out.writeShort(this.field_4_indexNumberFmtRecord);
        this.field_5_formulaOfLink.serialize(out);
    }
    
    @Override
    protected int getDataSize() {
        return 6 + this.field_5_formulaOfLink.getEncodedSize();
    }
    
    @Override
    public short getSid() {
        return 4177;
    }
    
    @Override
    public LinkedDataRecord copy() {
        return new LinkedDataRecord(this);
    }
    
    public byte getLinkType() {
        return this.field_1_linkType;
    }
    
    public void setLinkType(final byte field_1_linkType) {
        this.field_1_linkType = field_1_linkType;
    }
    
    public byte getReferenceType() {
        return this.field_2_referenceType;
    }
    
    public void setReferenceType(final byte field_2_referenceType) {
        this.field_2_referenceType = field_2_referenceType;
    }
    
    public short getOptions() {
        return this.field_3_options;
    }
    
    public void setOptions(final short field_3_options) {
        this.field_3_options = field_3_options;
    }
    
    public short getIndexNumberFmtRecord() {
        return this.field_4_indexNumberFmtRecord;
    }
    
    public void setIndexNumberFmtRecord(final short field_4_indexNumberFmtRecord) {
        this.field_4_indexNumberFmtRecord = field_4_indexNumberFmtRecord;
    }
    
    public Ptg[] getFormulaOfLink() {
        return this.field_5_formulaOfLink.getTokens();
    }
    
    public void setFormulaOfLink(final Ptg[] ptgs) {
        this.field_5_formulaOfLink = Formula.create(ptgs);
    }
    
    public void setCustomNumberFormat(final boolean value) {
        this.field_3_options = LinkedDataRecord.customNumberFormat.setShortBoolean(this.field_3_options, value);
    }
    
    public boolean isCustomNumberFormat() {
        return LinkedDataRecord.customNumberFormat.isSet(this.field_3_options);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.LINKED_DATA;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("linkType", GenericRecordUtil.getEnumBitsAsString((Supplier<Number>)this::getLinkType, new int[] { 0, 1, 2, 3 }, new String[] { "TITLE_OR_TEXT", "VALUES", "CATEGORIES", "SECONDARY_CATEGORIES" }), "referenceType", GenericRecordUtil.getEnumBitsAsString((Supplier<Number>)this::getReferenceType, new int[] { 0, 1, 2, 3, 4 }, new String[] { "DEFAULT_CATEGORIES", "DIRECT", "WORKSHEET", "NOT_USED", "ERROR_REPORTED" }), "options", this::getOptions, "customNumberFormat", this::isCustomNumberFormat, "indexNumberFmtRecord", this::getIndexNumberFmtRecord, "formulaOfLink", () -> this.field_5_formulaOfLink);
    }
    
    static {
        customNumberFormat = BitFieldFactory.getInstance(1);
    }
}
