// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class LessThanPtg extends ValueOperatorPtg
{
    public static final byte sid = 9;
    private static final String LESSTHAN = "<";
    public static final LessThanPtg instance;
    
    private LessThanPtg() {
    }
    
    @Override
    public byte getSid() {
        return 9;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + "<" + operands[1];
    }
    
    @Override
    public LessThanPtg copy() {
        return LessThanPtg.instance;
    }
    
    static {
        instance = new LessThanPtg();
    }
}
