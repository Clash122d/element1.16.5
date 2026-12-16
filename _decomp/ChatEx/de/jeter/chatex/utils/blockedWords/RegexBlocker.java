// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils.blockedWords;

import java.util.regex.Pattern;

public class RegexBlocker implements Blocker
{
    private final Pattern pattern;
    
    public RegexBlocker(final Pattern pattern) {
        this.pattern = pattern;
    }
    
    @Override
    public boolean test(final String s) {
        return this.pattern.matcher(s).find();
    }
}
