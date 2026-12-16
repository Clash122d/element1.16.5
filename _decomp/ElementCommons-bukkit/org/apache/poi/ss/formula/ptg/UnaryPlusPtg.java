// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class UnaryPlusPtg extends ValueOperatorPtg
{
    public static final byte sid = 18;
    private static final String ADD = "+";
    public static final UnaryPlusPtg instance;
    
    private UnaryPlusPtg() {
    }
    
    @Override
    public byte getSid() {
        return 18;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 1;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return "+" + operands[0];
    }
    
    @Override
    public UnaryPlusPtg copy() {
        return UnaryPlusPtg.instance;
    }
    
    static {
        instance = new UnaryPlusPtg();
    }
}
