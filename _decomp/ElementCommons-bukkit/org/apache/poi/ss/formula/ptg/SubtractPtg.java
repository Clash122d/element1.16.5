// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class SubtractPtg extends ValueOperatorPtg
{
    public static final byte sid = 4;
    public static final SubtractPtg instance;
    
    private SubtractPtg() {
    }
    
    @Override
    public byte getSid() {
        return 4;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + "-" + operands[1];
    }
    
    @Override
    public SubtractPtg copy() {
        return SubtractPtg.instance;
    }
    
    static {
        instance = new SubtractPtg();
    }
}
