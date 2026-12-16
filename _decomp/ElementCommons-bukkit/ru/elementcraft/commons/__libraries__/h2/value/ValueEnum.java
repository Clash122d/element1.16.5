// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;

public final class ValueEnum extends ValueEnumBase
{
    private final ExtTypeInfoEnum enumerators;
    
    ValueEnum(final ExtTypeInfoEnum enumerators, final String s, final int n) {
        super(s, n);
        this.enumerators = enumerators;
    }
    
    @Override
    public TypeInfo getType() {
        return this.enumerators.getType();
    }
    
    public ExtTypeInfoEnum getEnumerators() {
        return this.enumerators;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0) {
            StringUtils.quoteStringSQL(sb.append("CAST("), this.label).append(" AS ");
            return this.enumerators.getType().getSQL(sb, n).append(')');
        }
        return StringUtils.quoteStringSQL(sb, this.label);
    }
}
