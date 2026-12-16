// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

public final class ExtTypeInfoNumeric extends ExtTypeInfo
{
    public static final ExtTypeInfoNumeric DECIMAL;
    
    private ExtTypeInfoNumeric() {
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return sb.append("DECIMAL");
    }
    
    static {
        DECIMAL = new ExtTypeInfoNumeric();
    }
}
