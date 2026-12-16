// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;

public final class ValueVarcharIgnoreCase extends ValueStringBase
{
    private static final ValueVarcharIgnoreCase EMPTY;
    private int hash;
    
    private ValueVarcharIgnoreCase(final String s) {
        super(s);
    }
    
    @Override
    public int getValueType() {
        return 4;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return compareMode.compareString(this.value, ((ValueStringBase)value).value, true);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ValueVarcharIgnoreCase && this.value.equalsIgnoreCase(((ValueVarcharIgnoreCase)o).value);
    }
    
    @Override
    public int hashCode() {
        if (this.hash == 0) {
            this.hash = this.value.toUpperCase().hashCode();
        }
        return this.hash;
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0) {
            return StringUtils.quoteStringSQL(sb.append("CAST("), this.value).append(" AS VARCHAR_IGNORECASE(").append(this.value.length()).append("))");
        }
        return StringUtils.quoteStringSQL(sb, this.value);
    }
    
    public static ValueVarcharIgnoreCase get(final String anObject) {
        final int length = anObject.length();
        if (length == 0) {
            return ValueVarcharIgnoreCase.EMPTY;
        }
        final ValueVarcharIgnoreCase valueVarcharIgnoreCase = new ValueVarcharIgnoreCase(StringUtils.cache(anObject));
        if (length > SysProperties.OBJECT_CACHE_MAX_PER_ELEMENT_SIZE) {
            return valueVarcharIgnoreCase;
        }
        final ValueVarcharIgnoreCase valueVarcharIgnoreCase2 = (ValueVarcharIgnoreCase)Value.cache(valueVarcharIgnoreCase);
        if (valueVarcharIgnoreCase2.value.equals(anObject)) {
            return valueVarcharIgnoreCase2;
        }
        return valueVarcharIgnoreCase;
    }
    
    static {
        EMPTY = new ValueVarcharIgnoreCase("");
    }
}
