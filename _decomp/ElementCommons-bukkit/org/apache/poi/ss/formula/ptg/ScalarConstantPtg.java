// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

public abstract class ScalarConstantPtg extends Ptg
{
    @Override
    public final boolean isBaseToken() {
        return true;
    }
    
    @Override
    public final byte getDefaultOperandClass() {
        return 32;
    }
}
