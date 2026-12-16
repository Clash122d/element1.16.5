// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.common;

import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.util.Internal;
import org.apache.poi.common.usermodel.GenericRecord;

@Internal
public class FormatRun implements Comparable<FormatRun>, GenericRecord
{
    final short _character;
    short _fontIndex;
    
    public FormatRun(final short character, final short fontIndex) {
        this._character = character;
        this._fontIndex = fontIndex;
    }
    
    public FormatRun(final FormatRun other) {
        this._character = other._character;
        this._fontIndex = other._fontIndex;
    }
    
    public FormatRun(final LittleEndianInput in) {
        this(in.readShort(), in.readShort());
    }
    
    public short getCharacterPos() {
        return this._character;
    }
    
    public short getFontIndex() {
        return this._fontIndex;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof FormatRun)) {
            return false;
        }
        final FormatRun other = (FormatRun)o;
        return this._character == other._character && this._fontIndex == other._fontIndex;
    }
    
    @Override
    public int compareTo(final FormatRun r) {
        if (this._character == r._character && this._fontIndex == r._fontIndex) {
            return 0;
        }
        if (this._character == r._character) {
            return this._fontIndex - r._fontIndex;
        }
        return this._character - r._character;
    }
    
    @Override
    public int hashCode() {
        assert false : "hashCode not designed";
        return 42;
    }
    
    @Override
    public String toString() {
        return "character=" + this._character + ",fontIndex=" + this._fontIndex;
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this._character);
        out.writeShort(this._fontIndex);
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("characterPos", this::getCharacterPos, "fontIndex", this::getFontIndex);
    }
}
