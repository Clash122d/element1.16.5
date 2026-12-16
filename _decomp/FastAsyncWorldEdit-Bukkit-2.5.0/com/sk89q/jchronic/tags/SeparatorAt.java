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

public class SeparatorAt extends Separator
{
    private static final Pattern AT_PATTERN;
    
    static {
        AT_PATTERN = Pattern.compile("^(at|@)$");
    }
    
    public SeparatorAt(final SeparatorType type) {
        super(type);
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-at";
    }
    
    public static SeparatorAt scan(final Token token, final Options options) {
        final Map<Pattern, SeparatorType> scanner = new HashMap<Pattern, SeparatorType>();
        scanner.put(SeparatorAt.AT_PATTERN, SeparatorType.AT);
        for (final Pattern scannerItem : scanner.keySet()) {
            if (scannerItem.matcher(token.getWord()).matches()) {
                return new SeparatorAt(scanner.get(scannerItem));
            }
        }
        return null;
    }
}
