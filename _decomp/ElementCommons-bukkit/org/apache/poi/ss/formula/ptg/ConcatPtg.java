// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class ConcatPtg extends ValueOperatorPtg
{
    public static final byte sid = 8;
    private static final String CONCAT = "&";
    public static final ConcatPtg instance;
    
    private ConcatPtg() {
    }
    
    @Override
    public byte getSid() {
        return 8;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + "&" + operands[1];
    }
    
    @Override
    public ConcatPtg copy() {
        return ConcatPtg.instance;
    }
    
    static {
        instance = new ConcatPtg();
    }
}
