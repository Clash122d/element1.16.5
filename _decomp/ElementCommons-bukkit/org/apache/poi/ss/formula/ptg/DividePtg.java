// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class DividePtg extends ValueOperatorPtg
{
    public static final byte sid = 6;
    public static final DividePtg instance;
    
    private DividePtg() {
    }
    
    @Override
    public byte getSid() {
        return 6;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + "/" + operands[1];
    }
    
    @Override
    public DividePtg copy() {
        return DividePtg.instance;
    }
    
    static {
        instance = new DividePtg();
    }
}
