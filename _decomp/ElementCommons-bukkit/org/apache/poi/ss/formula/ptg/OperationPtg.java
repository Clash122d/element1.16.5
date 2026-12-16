// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.ptg;

import java.util.function.Supplier;
import java.util.Map;

public abstract class OperationPtg extends Ptg
{
    public static final int TYPE_UNARY = 0;
    public static final int TYPE_BINARY = 1;
    public static final int TYPE_FUNCTION = 2;
    
    protected OperationPtg() {
    }
    
    public abstract String toFormulaString(final String[] p0);
    
    public abstract int getNumberOfOperands();
    
    @Override
    public byte getDefaultOperandClass() {
        return 32;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return null;
    }
}
