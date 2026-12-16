// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class GreaterEqualPtg extends ValueOperatorPtg
{
    public static final int SIZE = 1;
    public static final byte sid = 12;
    public static final GreaterEqualPtg instance;
    
    private GreaterEqualPtg() {
    }
    
    @Override
    public byte getSid() {
        return 12;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + ">=" + operands[1];
    }
    
    @Override
    public GreaterEqualPtg copy() {
        return GreaterEqualPtg.instance;
    }
    
    static {
        instance = new GreaterEqualPtg();
    }
}
