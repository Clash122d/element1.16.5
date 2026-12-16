// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;

public final class ValueVarchar extends ValueStringBase
{
    public static final ValueVarchar EMPTY;
    
    private ValueVarchar(final String s) {
        super(s);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return StringUtils.quoteStringSQL(sb, this.value);
    }
    
    @Override
    public int getValueType() {
        return 2;
    }
    
    public static Value get(final String s) {
        return get(s, null);
    }
    
    public static Value get(final String s, final CastDataProvider castDataProvider) {
        if (s.isEmpty()) {
            return (castDataProvider != null && castDataProvider.getMode().treatEmptyStringsAsNull) ? ValueNull.INSTANCE : ValueVarchar.EMPTY;
        }
        final ValueVarchar valueVarchar = new ValueVarchar(StringUtils.cache(s));
        if (s.length() > SysProperties.OBJECT_CACHE_MAX_PER_ELEMENT_SIZE) {
            return valueVarchar;
        }
        return Value.cache(valueVarchar);
    }
    
    static {
        EMPTY = new ValueVarchar("");
    }
}
