// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;
import java.util.function.Supplier;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;

public final class MissingArgPtg extends ScalarConstantPtg
{
    private static final int SIZE = 1;
    public static final byte sid = 22;
    public static final Ptg instance;
    
    private MissingArgPtg() {
    }
    
    @Override
    public void write(final LittleEndianOutput out) {
        out.writeByte(22 + this.getPtgClass());
    }
    
    @Override
    public byte getSid() {
        return 22;
    }
    
    @Override
    public int getSize() {
        return 1;
    }
    
    @Override
    public String toFormulaString() {
        return " ";
    }
    
    @Override
    public MissingArgPtg copy() {
        return this;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return null;
    }
    
    static {
        instance = new MissingArgPtg();
    }
}
