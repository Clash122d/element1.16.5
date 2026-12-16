// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.tags;

import java.util.regex.Matcher;
import java.util.Iterator;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;
import java.util.regex.Pattern;

public class Ordinal extends Tag<Integer>
{
    public static Pattern ORDINAL_PATTERN;
    
    static {
        Ordinal.ORDINAL_PATTERN = Pattern.compile("^(\\d*)(st|nd|rd|th)$");
    }
    
    public Ordinal(final Integer type) {
        super(type);
    }
    
    public static List<Token> scan(final List<Token> tokens, final Options options) {
        for (final Token token : tokens) {
            Ordinal t = scan(token, options);
            if (t != null) {
                token.tag(t);
            }
            t = OrdinalDay.scan(token);
            if (t != null) {
                token.tag(t);
            }
        }
        return tokens;
    }
    
    public static Ordinal scan(final Token token, final Options options) {
        final Matcher ordinalMatcher = Ordinal.ORDINAL_PATTERN.matcher(token.getWord());
        if (ordinalMatcher.find()) {
            return new Ordinal(Integer.valueOf(ordinalMatcher.group(1)));
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "ordinal";
    }
}
