// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.regexp.joni;

public abstract class MatcherFactory
{
    static final MatcherFactory DEFAULT;
    
    public abstract Matcher create(final Regex regex, final char[] chars, final int p, final int end);
    
    static {
        DEFAULT = new MatcherFactory() {
            @Override
            public Matcher create(final Regex regex, final char[] chars, final int p, final int end) {
                return new ByteCodeMachine(regex, chars, p, end);
            }
        };
    }
}
