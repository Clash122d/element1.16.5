// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class LessEqualPtg extends ValueOperatorPtg
{
    public static final byte sid = 10;
    public static final LessEqualPtg instance;
    
    private LessEqualPtg() {
    }
    
    @Override
    public byte getSid() {
        return 10;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + "<=" + operands[1];
    }
    
    @Override
    public LessEqualPtg copy() {
        return LessEqualPtg.instance;
    }
    
    static {
        instance = new LessEqualPtg();
    }
}
