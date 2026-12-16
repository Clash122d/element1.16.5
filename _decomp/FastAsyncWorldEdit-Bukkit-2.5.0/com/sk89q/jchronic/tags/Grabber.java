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

public class Grabber extends Tag<Relative>
{
    private static final Pattern THIS_PATTERN;
    private static final Pattern NEXT_PATTERN;
    private static final Pattern LAST_PATTERN;
    
    static {
        THIS_PATTERN = Pattern.compile("this");
        NEXT_PATTERN = Pattern.compile("next");
        LAST_PATTERN = Pattern.compile("last");
    }
    
    public Grabber(final Relative type) {
        super(type);
    }
    
    public static List<Token> scan(final List<Token> tokens, final Options options) {
        for (final Token token : tokens) {
            final Grabber t = scanForAll(token, options);
            if (t != null) {
                token.tag(t);
            }
        }
        return tokens;
    }
    
    public static Grabber scanForAll(final Token token, final Options options) {
        final Map<Pattern, Relative> scanner = new HashMap<Pattern, Relative>();
        scanner.put(Grabber.LAST_PATTERN, Relative.LAST);
        scanner.put(Grabber.NEXT_PATTERN, Relative.NEXT);
        scanner.put(Grabber.THIS_PATTERN, Relative.THIS);
        for (final Pattern scannerItem : scanner.keySet()) {
            if (scannerItem.matcher(token.getWord()).matches()) {
                return new Grabber(scanner.get(scannerItem));
            }
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "grabber-" + ((Tag<Object>)this).getType();
    }
    
    public enum Relative
    {
        LAST("LAST", 0), 
        NEXT("NEXT", 1), 
        THIS("THIS", 2);
        
        private Relative(final String name, final int ordinal) {
        }
    }
}
