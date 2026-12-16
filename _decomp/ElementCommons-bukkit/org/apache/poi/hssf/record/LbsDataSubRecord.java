// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.util.GenericRecordUtil;
import org.apache.poi.util.GenericRecordJsonWriter;
import org.apache.poi.common.usermodel.GenericRecord;
import org.apache.poi.common.Duplicatable;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.StringUtil;
import org.apache.poi.util.RecordFormatException;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.ss.formula.ptg.Ptg;

public class LbsDataSubRecord extends SubRecord
{
    public static final int sid = 19;
    private int _cbFContinued;
    private int _unknownPreFormulaInt;
    private Ptg _linkPtg;
    private Byte _unknownPostFormulaByte;
    private int _cLines;
    private int _iSel;
    private int _flags;
    private int _idEdit;
    private LbsDropData _dropData;
    private String[] _rgLines;
    private boolean[] _bsels;
    
    LbsDataSubRecord() {
    }
    
    public LbsDataSubRecord(final LbsDataSubRecord other) {
        super(other);
        this._cbFContinued = other._cbFContinued;
        this._unknownPreFormulaInt = other._unknownPreFormulaInt;
        this._linkPtg = ((other._linkPtg == null) ? null : other._linkPtg.copy());
        this._unknownPostFormulaByte = other._unknownPostFormulaByte;
        this._cLines = other._cLines;
        this._iSel = other._iSel;
        this._flags = other._flags;
        this._idEdit = other._idEdit;
        this._dropData = ((other._dropData == null) ? null : other._dropData.copy());
        this._rgLines = (String[])((other._rgLines == null) ? null : ((String[])other._rgLines.clone()));
        this._bsels = (boolean[])((other._bsels == null) ? null : ((boolean[])other._bsels.clone()));
    }
    
    public LbsDataSubRecord(final LittleEndianInput in, final int cbFContinued, final int cmoOt) {
        this._cbFContinued = cbFContinued;
        final int encodedTokenLen = in.readUShort();
        if (encodedTokenLen > 0) {
            final int formulaSize = in.readUShort();
            this._unknownPreFormulaInt = in.readInt();
            final Ptg[] ptgs = Ptg.readTokens(formulaSize, in);
            if (ptgs.length != 1) {
                throw new RecordFormatException("Read " + ptgs.length + " tokens but expected exactly 1");
            }
            this._linkPtg = ptgs[0];
            switch (encodedTokenLen - formulaSize - 6) {
                case 1: {
                    this._unknownPostFormulaByte = in.readByte();
                    break;
                }
                case 0: {
                    this._unknownPostFormulaByte = null;
                    break;
                }
                default: {
                    throw new RecordFormatException("Unexpected leftover bytes");
                }
            }
        }
        this._cLines = in.readUShort();
        this._iSel = in.readUShort();
        this._flags = in.readUShort();
        this._idEdit = in.readUShort();
        if (cmoOt == 20) {
            this._dropData = new LbsDropData(in);
        }
        if ((this._flags & 0x2) != 0x0) {
            this._rgLines = new String[this._cLines];
            for (int i = 0; i < this._cLines; ++i) {
                this._rgLines[i] = StringUtil.readUnicodeString(in);
            }
        }
        if ((this._flags >> 4 & 0x1) + (this._flags >> 5 & 0x1) != 0) {
            this._bsels = new boolean[this._cLines];
            for (int i = 0; i < this._cLines; ++i) {
                this._bsels[i] = (in.readByte() == 1);
            }
        }
    }
    
    public static LbsDataSubRecord newAutoFilterInstance() {
        final LbsDataSubRecord lbs = new LbsDataSubRecord();
        lbs._cbFContinued = 8174;
        lbs._iSel = 0;
        lbs._flags = 769;
        (lbs._dropData = new LbsDropData())._wStyle = 2;
        lbs._dropData._cLine = 8;
        return lbs;
    }
    
    @Override
    public boolean isTerminating() {
        return true;
    }
    
    @Override
    protected int getDataSize() {
        int result = 2;
        if (this._linkPtg != null) {
            result += 2;
            result += 4;
            result += this._linkPtg.getSize();
            if (this._unknownPostFormulaByte != null) {
                ++result;
            }
        }
        result += 8;
        if (this._dropData != null) {
            result += this._dropData.getDataSize();
        }
        if (this._rgLines != null) {
            for (final String str : this._rgLines) {
                result += StringUtil.getEncodedSize(str);
            }
        }
        if (this._bsels != null) {
            result += this._bsels.length;
        }
        return result;
    }
    
    @Override
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(19);
        out.writeShort(this._cbFContinued);
        if (this._linkPtg == null) {
            out.writeShort(0);
        }
        else {
            final int formulaSize = this._linkPtg.getSize();
            int linkSize = formulaSize + 6;
            if (this._unknownPostFormulaByte != null) {
                ++linkSize;
            }
            out.writeShort(linkSize);
            out.writeShort(formulaSize);
            out.writeInt(this._unknownPreFormulaInt);
            this._linkPtg.write(out);
            if (this._unknownPostFormulaByte != null) {
                out.writeByte(this._unknownPostFormulaByte);
            }
        }
        out.writeShort(this._cLines);
        out.writeShort(this._iSel);
        out.writeShort(this._flags);
        out.writeShort(this._idEdit);
        if (this._dropData != null) {
            this._dropData.serialize(out);
        }
        if (this._rgLines != null) {
            for (final String str : this._rgLines) {
                StringUtil.writeUnicodeString(out, str);
            }
        }
        if (this._bsels != null) {
            for (final boolean val : this._bsels) {
                out.writeByte(val ? 1 : 0);
            }
        }
    }
    
    @Override
    public LbsDataSubRecord copy() {
        return new LbsDataSubRecord(this);
    }
    
    public Ptg getFormula() {
        return this._linkPtg;
    }
    
    public int getNumberOfItems() {
        return this._cLines;
    }
    
    @Override
    public SubRecordTypes getGenericRecordType() {
        return SubRecordTypes.LBS_DATA;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        final Map<String, Supplier<?>> m = new LinkedHashMap<String, Supplier<?>>();
        m.put("unknownShort1", () -> this._cbFContinued);
        m.put("unknownPreFormulaInt", () -> this._unknownPreFormulaInt);
        m.put("formula", this::getFormula);
        m.put("unknownPostFormulaByte", () -> this._unknownPostFormulaByte);
        m.put("numberOfItems", this::getNumberOfItems);
        m.put("selEntryIx", () -> this._iSel);
        m.put("style", () -> this._flags);
        m.put("unknownShort10", () -> this._idEdit);
        m.put("dropData", () -> this._dropData);
        m.put("rgLines", () -> this._rgLines);
        m.put("bsels", () -> this._bsels);
        return Collections.unmodifiableMap((Map<? extends String, ? extends Supplier<?>>)m);
    }
    
    public static class LbsDropData implements Duplicatable, GenericRecord
    {
        public static final int STYLE_COMBO_DROPDOWN = 0;
        public static final int STYLE_COMBO_EDIT_DROPDOWN = 1;
        public static final int STYLE_COMBO_SIMPLE_DROPDOWN = 2;
        private int _wStyle;
        private int _cLine;
        private int _dxMin;
        private final String _str;
        private Byte _unused;
        
        public LbsDropData() {
            this._str = "";
            this._unused = 0;
        }
        
        public LbsDropData(final LbsDropData other) {
            this._wStyle = other._wStyle;
            this._cLine = other._cLine;
            this._dxMin = other._dxMin;
            this._str = other._str;
            this._unused = other._unused;
        }
        
        public LbsDropData(final LittleEndianInput in) {
            this._wStyle = in.readUShort();
            this._cLine = in.readUShort();
            this._dxMin = in.readUShort();
            this._str = StringUtil.readUnicodeString(in);
            if (StringUtil.getEncodedSize(this._str) % 2 != 0) {
                this._unused = in.readByte();
            }
        }
        
        public void setStyle(final int style) {
            this._wStyle = style;
        }
        
        public void setNumLines(final int num) {
            this._cLine = num;
        }
        
        public void serialize(final LittleEndianOutput out) {
            out.writeShort(this._wStyle);
            out.writeShort(this._cLine);
            out.writeShort(this._dxMin);
            StringUtil.writeUnicodeString(out, this._str);
            if (this._unused != null) {
                out.writeByte(this._unused);
            }
        }
        
        public int getDataSize() {
            int size = 6;
            size += StringUtil.getEncodedSize(this._str);
            if (this._unused != null) {
                ++size;
            }
            return size;
        }
        
        @Override
        public String toString() {
            return GenericRecordJsonWriter.marshal(this);
        }
        
        @Override
        public LbsDropData copy() {
            return new LbsDropData(this);
        }
        
        @Override
        public Map<String, Supplier<?>> getGenericProperties() {
            return GenericRecordUtil.getGenericProperties("wStyle", () -> this._wStyle, "cLine", () -> this._cLine, "dxMin", () -> this._dxMin, "str", () -> this._str, "unused", () -> this._unused);
        }
    }
}
