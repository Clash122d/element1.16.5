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

public class SeparatorIn extends Separator
{
    private static final Pattern IN_PATTERN;
    
    static {
        IN_PATTERN = Pattern.compile("^in$");
    }
    
    public SeparatorIn(final SeparatorType type) {
        super(type);
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-in";
    }
    
    public static SeparatorIn scan(final Token token, final Options options) {
        final Map<Pattern, SeparatorType> scanner = new HashMap<Pattern, SeparatorType>();
        scanner.put(SeparatorIn.IN_PATTERN, SeparatorType.IN);
        for (final Pattern scannerItem : scanner.keySet()) {
            if (scannerItem.matcher(token.getWord()).matches()) {
                return new SeparatorIn(scanner.get(scannerItem));
            }
        }
        return null;
    }
}
