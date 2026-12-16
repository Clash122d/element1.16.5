// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.tags;

import java.util.regex.Matcher;
import com.sk89q.jchronic.utils.Token;

public class OrdinalDay extends Ordinal
{
    public OrdinalDay(final Integer type) {
        super(type);
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-day-" + ((Tag<Object>)this).getType();
    }
    
    public static OrdinalDay scan(final Token token) {
        final Matcher ordinalMatcher = Ordinal.ORDINAL_PATTERN.matcher(token.getWord());
        if (ordinalMatcher.find()) {
            final int ordinalValue = Integer.parseInt(ordinalMatcher.group(1));
            if (ordinalValue <= 31) {
                return new OrdinalDay(ordinalValue);
            }
        }
        return null;
    }
}
