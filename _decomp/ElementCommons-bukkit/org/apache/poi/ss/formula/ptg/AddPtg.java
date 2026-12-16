// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class AddPtg extends ValueOperatorPtg
{
    public static final byte sid = 3;
    private static final String ADD = "+";
    public static final AddPtg instance;
    
    private AddPtg() {
    }
    
    @Override
    public byte getSid() {
        return 3;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + "+" + operands[1];
    }
    
    @Override
    public AddPtg copy() {
        return AddPtg.instance;
    }
    
    static {
        instance = new AddPtg();
    }
}
