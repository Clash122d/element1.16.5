// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class GreaterThanPtg extends ValueOperatorPtg
{
    public static final byte sid = 13;
    private static final String GREATERTHAN = ">";
    public static final GreaterThanPtg instance;
    
    private GreaterThanPtg() {
    }
    
    @Override
    public byte getSid() {
        return 13;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + ">" + operands[1];
    }
    
    @Override
    public GreaterThanPtg copy() {
        return GreaterThanPtg.instance;
    }
    
    static {
        instance = new GreaterThanPtg();
    }
}
