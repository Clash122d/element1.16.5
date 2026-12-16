// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import org.apache.poi.common.Duplicatable;

public final class PowerPtg extends ValueOperatorPtg
{
    public static final byte sid = 7;
    public static final PowerPtg instance;
    
    private PowerPtg() {
    }
    
    @Override
    public byte getSid() {
        return 7;
    }
    
    @Override
    public int getNumberOfOperands() {
        return 2;
    }
    
    @Override
    public String toFormulaString(final String[] operands) {
        return operands[0] + "^" + operands[1];
    }
    
    @Override
    public PowerPtg copy() {
        return PowerPtg.instance;
    }
    
    static {
        instance = new PowerPtg();
    }
}
