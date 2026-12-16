// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public class UnknownPtg extends Ptg
{
    private final short size = 1;
    private final int _sid;
    
    public UnknownPtg(final int sid) {
        this._sid = sid;
    }
    
    @Override
    public boolean isBaseToken() {
        return true;
    }
    
    @Override
    public void write(final LittleEndianOutput out) {
        out.writeByte(this._sid);
    }
    
    @Override
    public byte getSid() {
        return (byte)this._sid;
    }
    
    @Override
    public int getSize() {
        return 1;
    }
    
    @Override
    public String toFormulaString() {
        return "UNKNOWN";
    }
    
    @Override
    public byte getDefaultOperandClass() {
        return 32;
    }
    
    @Override
    public UnknownPtg copy() {
        return this;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return null;
    }
}
