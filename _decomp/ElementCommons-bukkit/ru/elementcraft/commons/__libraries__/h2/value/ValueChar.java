// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;

public final class ValueChar extends ValueStringBase
{
    private ValueChar(final String s) {
        super(s);
    }
    
    @Override
    public int getValueType() {
        return 1;
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        return compareMode.compareString(this.convertToChar().getString(), value.convertToChar().getString(), false);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x4) == 0x0) {
            final int length = this.value.length();
            return StringUtils.quoteStringSQL(sb.append("CAST("), this.value).append(" AS CHAR(").append((length > 0) ? length : true).append("))");
        }
        return StringUtils.quoteStringSQL(sb, this.value);
    }
    
    public static ValueChar get(final String s) {
        final ValueChar valueChar = new ValueChar(StringUtils.cache(s));
        if (s.length() > SysProperties.OBJECT_CACHE_MAX_PER_ELEMENT_SIZE) {
            return valueChar;
        }
        return (ValueChar)Value.cache(valueChar);
    }
}
