// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class NotEqualPtg extends ValueOperatorPtg
{
    public static final byte sid = 14;
    public static final NotEqualPtg instance;
    
    private NotEqualPtg() {
    }
    
    @Override
    public byte getSid() {
        return 14;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + "<>" + operands[1];
    }
    
    @Override
    public NotEqualPtg copy() {
        return NotEqualPtg.instance;
    }
    
    static {
        instance = new NotEqualPtg();
    }
}
