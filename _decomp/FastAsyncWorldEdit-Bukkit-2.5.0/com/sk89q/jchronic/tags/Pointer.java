// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.tags;

import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;
import java.util.regex.Pattern;

public class Pointer extends Tag<PointerType>
{
    private static final Pattern IN_PATTERN;
    private static final Pattern FUTURE_PATTERN;
    private static final Pattern PAST_PATTERN;
    
    static {
        IN_PATTERN = Pattern.compile("\\bin\\b");
        FUTURE_PATTERN = Pattern.compile("\\bfuture\\b");
        PAST_PATTERN = Pattern.compile("\\bpast\\b");
    }
    
    public Pointer(final PointerType type) {
        super(type);
    }
    
    public static List<Token> scan(final List<Token> tokens, final Options options) {
        for (final Token token : tokens) {
            final Pointer t = scanForAll(token, options);
            if (t != null) {
                token.tag(t);
            }
        }
        return tokens;
    }
    
    public static Pointer scanForAll(final Token token, final Options options) {
        final Map<Pattern, PointerType> scanner = new HashMap<Pattern, PointerType>();
        scanner.put(Pointer.PAST_PATTERN, PointerType.PAST);
        scanner.put(Pointer.FUTURE_PATTERN, PointerType.FUTURE);
        scanner.put(Pointer.IN_PATTERN, PointerType.FUTURE);
        for (final Pattern scannerItem : scanner.keySet()) {
            if (scannerItem.matcher(token.getWord()).matches()) {
                return new Pointer(scanner.get(scannerItem));
            }
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "pointer-" + ((Tag<Object>)this).getType();
    }
    
    public enum PointerType
    {
        PAST("PAST", 0), 
        FUTURE("FUTURE", 1), 
        NONE("NONE", 2);
        
        private PointerType(final String name, final int ordinal) {
        }
    }
}
