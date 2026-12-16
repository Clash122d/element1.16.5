// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.util.POILogFactory;
import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.StringUtil;
import org.apache.poi.util.POILogger;

public final class SupBookRecord extends StandardRecord
{
    private static final POILogger logger;
    public static final short sid = 430;
    private static final short SMALL_RECORD_SIZE = 4;
    private static final short TAG_INTERNAL_REFERENCES = 1025;
    private static final short TAG_ADD_IN_FUNCTIONS = 14849;
    static final char CH_VOLUME = '\u0001';
    static final char CH_SAME_VOLUME = '\u0002';
    static final char CH_DOWN_DIR = '\u0003';
    static final char CH_UP_DIR = '\u0004';
    static final char CH_LONG_VOLUME = '\u0005';
    static final char CH_STARTUP_DIR = '\u0006';
    static final char CH_ALT_STARTUP_DIR = '\u0007';
    static final char CH_LIB_DIR = '\b';
    static final String PATH_SEPERATOR;
    private short field_1_number_of_sheets;
    private String field_2_encoded_url;
    private final String[] field_3_sheet_names;
    private final boolean _isAddInFunctions;
    
    public SupBookRecord(final SupBookRecord other) {
        super(other);
        this.field_1_number_of_sheets = other.field_1_number_of_sheets;
        this.field_2_encoded_url = other.field_2_encoded_url;
        this.field_3_sheet_names = other.field_3_sheet_names;
        this._isAddInFunctions = other._isAddInFunctions;
    }
    
    private SupBookRecord(final boolean isAddInFuncs, final short numberOfSheets) {
        this.field_1_number_of_sheets = numberOfSheets;
        this.field_2_encoded_url = null;
        this.field_3_sheet_names = null;
        this._isAddInFunctions = isAddInFuncs;
    }
    
    public SupBookRecord(final String url, final String[] sheetNames) {
        this.field_1_number_of_sheets = (short)sheetNames.length;
        this.field_2_encoded_url = url;
        this.field_3_sheet_names = sheetNames;
        this._isAddInFunctions = false;
    }
    
    public static SupBookRecord createInternalReferences(final short numberOfSheets) {
        return new SupBookRecord(false, numberOfSheets);
    }
    
    public static SupBookRecord createAddInFunctions() {
        return new SupBookRecord(true, (short)1);
    }
    
    public static SupBookRecord createExternalReferences(final String url, final String[] sheetNames) {
        return new SupBookRecord(url, sheetNames);
    }
    
    public boolean isExternalReferences() {
        return this.field_3_sheet_names != null;
    }
    
    public boolean isInternalReferences() {
        return this.field_3_sheet_names == null && !this._isAddInFunctions;
    }
    
    public boolean isAddInFunctions() {
        return this.field_3_sheet_names == null && this._isAddInFunctions;
    }
    
    public SupBookRecord(final RecordInputStream in) {
        final int recLen = in.remaining();
        this.field_1_number_of_sheets = in.readShort();
        if (recLen > 4) {
            this._isAddInFunctions = false;
            this.field_2_encoded_url = in.readString();
            final String[] sheetNames = new String[this.field_1_number_of_sheets];
            for (int i = 0; i < sheetNames.length; ++i) {
                sheetNames[i] = in.readString();
            }
            this.field_3_sheet_names = sheetNames;
            return;
        }
        this.field_2_encoded_url = null;
        this.field_3_sheet_names = null;
        final short nextShort = in.readShort();
        if (nextShort == 1025) {
            this._isAddInFunctions = false;
        }
        else {
            if (nextShort != 14849) {
                throw new RuntimeException("invalid EXTERNALBOOK code (" + Integer.toHexString(nextShort) + ")");
            }
            this._isAddInFunctions = true;
            if (this.field_1_number_of_sheets != 1) {
                throw new RuntimeException("Expected 0x0001 for number of sheets field in 'Add-In Functions' but got (" + this.field_1_number_of_sheets + ")");
            }
        }
    }
    
    @Override
    protected int getDataSize() {
        if (!this.isExternalReferences()) {
            return 4;
        }
        int sum = 2;
        sum += StringUtil.getEncodedSize(this.field_2_encoded_url);
        for (final String field_3_sheet_name : this.field_3_sheet_names) {
            sum += StringUtil.getEncodedSize(field_3_sheet_name);
        }
        return sum;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this.field_1_number_of_sheets);
        if (this.isExternalReferences()) {
            StringUtil.writeUnicodeString(out, this.field_2_encoded_url);
            for (final String field_3_sheet_name : this.field_3_sheet_names) {
                StringUtil.writeUnicodeString(out, field_3_sheet_name);
            }
        }
        else {
            final int field2val = this._isAddInFunctions ? 14849 : 1025;
            out.writeShort(field2val);
        }
    }
    
    public void setNumberOfSheets(final short number) {
        this.field_1_number_of_sheets = number;
    }
    
    public short getNumberOfSheets() {
        return this.field_1_number_of_sheets;
    }
    
    @Override
    public short getSid() {
        return 430;
    }
    
    public String getURL() {
        final String encodedUrl = this.field_2_encoded_url;
        if (encodedUrl != null && encodedUrl.length() >= 2) {
            switch (encodedUrl.charAt(0)) {
                case '\0':
                case '\u0002': {
                    return encodedUrl.substring(1);
                }
                case '\u0001': {
                    return decodeFileName(encodedUrl);
                }
            }
        }
        return encodedUrl;
    }
    
    private static String decodeFileName(final String encodedUrl) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 1; i < encodedUrl.length(); ++i) {
            final char c = encodedUrl.charAt(i);
            switch (c) {
                case '\u0001': {
                    final char driveLetter = encodedUrl.charAt(++i);
                    if (driveLetter == '@') {
                        sb.append("\\\\");
                        break;
                    }
                    sb.append(driveLetter).append(":");
                    break;
                }
                case '\u0002':
                case '\u0003': {
                    sb.append(SupBookRecord.PATH_SEPERATOR);
                    break;
                }
                case '\u0004': {
                    sb.append("..").append(SupBookRecord.PATH_SEPERATOR);
                    break;
                }
                case '\u0005': {
                    SupBookRecord.logger.log(5, "Found unexpected key: ChLongVolume - IGNORING");
                    break;
                }
                case '\u0006':
                case '\u0007':
                case '\b': {
                    SupBookRecord.logger.log(5, "EXCEL.EXE path unkown - using this directoy instead: .");
                    sb.append(".").append(SupBookRecord.PATH_SEPERATOR);
                    break;
                }
                default: {
                    sb.append(c);
                    break;
                }
            }
        }
        return sb.toString();
    }
    
    public String[] getSheetNames() {
        return (String[])((this.field_3_sheet_names == null) ? null : ((String[])this.field_3_sheet_names.clone()));
    }
    
    public void setURL(final String pUrl) {
        this.field_2_encoded_url = this.field_2_encoded_url.substring(0, 1) + pUrl;
    }
    
    @Override
    public SupBookRecord copy() {
        return new SupBookRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.SUP_BOOK;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("externalReferences", this::isExternalReferences, "internalReferences", this::isInternalReferences, "url", this::getURL, "numberOfSheets", this::getNumberOfSheets, "sheetNames", this::getSheetNames, "addInFunctions", this::isAddInFunctions);
    }
    
    static {
        logger = POILogFactory.getLogger(SupBookRecord.class);
        PATH_SEPERATOR = System.getProperty("file.separator");
    }
}
