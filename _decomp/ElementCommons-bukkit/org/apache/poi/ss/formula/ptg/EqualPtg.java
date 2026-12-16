// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class EqualPtg extends ValueOperatorPtg
{
    public static final byte sid = 11;
    public static final EqualPtg instance;
    
    private EqualPtg() {
    }
    
    @Override
    public byte getSid() {
        return 11;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + "=" + operands[1];
    }
    
    @Override
    public EqualPtg copy() {
        return EqualPtg.instance;
    }
    
    static {
        instance = new EqualPtg();
    }
}
