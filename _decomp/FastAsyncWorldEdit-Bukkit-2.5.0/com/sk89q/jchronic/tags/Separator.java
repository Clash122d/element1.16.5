// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.tags;

import java.util.Iterator;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;

public class Separator extends Tag<SeparatorType>
{
    public Separator(final SeparatorType type) {
        super(type);
    }
    
    public static List<Token> scan(final List<Token> tokens, final Options options) {
        for (final Token token : tokens) {
            Separator t = SeparatorComma.scan(token, options);
            if (t != null) {
                token.tag(t);
            }
            t = SeparatorSlashOrDash.scan(token, options);
            if (t != null) {
                token.tag(t);
            }
            t = SeparatorAt.scan(token, options);
            if (t != null) {
                token.tag(t);
            }
            t = SeparatorIn.scan(token, options);
            if (t != null) {
                token.tag(t);
            }
        }
        return tokens;
    }
    
    @Override
    public String toString() {
        return "separator";
    }
    
    public enum SeparatorType
    {
        COMMA("COMMA", 0), 
        DASH("DASH", 1), 
        SLASH("SLASH", 2), 
        AT("AT", 3), 
        NEWLINE("NEWLINE", 4), 
        IN("IN", 5);
        
        private SeparatorType(final String name, final int ordinal) {
        }
    }
}
