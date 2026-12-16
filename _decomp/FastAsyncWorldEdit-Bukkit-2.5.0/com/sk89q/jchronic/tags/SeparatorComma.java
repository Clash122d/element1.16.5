// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.tags;

import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.regex.Pattern;

public class SeparatorComma extends Separator
{
    private static final Pattern COMMA_PATTERN;
    
    static {
        COMMA_PATTERN = Pattern.compile("^,$");
    }
    
    public SeparatorComma(final SeparatorType type) {
        super(type);
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-comma";
    }
    
    public static SeparatorComma scan(final Token token, final Options options) {
        final Map<Pattern, SeparatorType> scanner = new HashMap<Pattern, SeparatorType>();
        scanner.put(SeparatorComma.COMMA_PATTERN, SeparatorType.COMMA);
        for (final Pattern scannerItem : scanner.keySet()) {
            if (scannerItem.matcher(token.getWord()).matches()) {
                return new SeparatorComma(scanner.get(scannerItem));
            }
        }
        return null;
    }
}
