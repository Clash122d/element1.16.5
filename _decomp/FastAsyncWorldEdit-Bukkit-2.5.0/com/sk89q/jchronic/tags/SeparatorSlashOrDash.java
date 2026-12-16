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

public class SeparatorSlashOrDash extends Separator
{
    private static final Pattern SLASH_PATTERN;
    private static final Pattern DASH_PATTERN;
    
    static {
        SLASH_PATTERN = Pattern.compile("^/$");
        DASH_PATTERN = Pattern.compile("^-$");
    }
    
    public SeparatorSlashOrDash(final SeparatorType type) {
        super(type);
    }
    
    @Override
    public String toString() {
        return String.valueOf(super.toString()) + "-slashordash-" + ((Tag<Object>)this).getType();
    }
    
    public static SeparatorSlashOrDash scan(final Token token, final Options options) {
        final Map<Pattern, SeparatorType> scanner = new HashMap<Pattern, SeparatorType>();
        scanner.put(SeparatorSlashOrDash.DASH_PATTERN, SeparatorType.DASH);
        scanner.put(SeparatorSlashOrDash.SLASH_PATTERN, SeparatorType.SLASH);
        for (final Pattern scannerItem : scanner.keySet()) {
            if (scannerItem.matcher(token.getWord()).matches()) {
                return new SeparatorSlashOrDash(scanner.get(scannerItem));
            }
        }
        return null;
    }
}
