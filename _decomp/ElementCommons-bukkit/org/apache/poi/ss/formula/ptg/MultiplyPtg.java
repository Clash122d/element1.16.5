// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class MultiplyPtg extends ValueOperatorPtg
{
    public static final byte sid = 5;
    public static final MultiplyPtg instance;
    
    private MultiplyPtg() {
    }
    
    @Override
    public byte getSid() {
        return 5;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + "*" + operands[1];
    }
    
    @Override
    public MultiplyPtg copy() {
        return MultiplyPtg.instance;
    }
    
    static {
        instance = new MultiplyPtg();
    }
}
