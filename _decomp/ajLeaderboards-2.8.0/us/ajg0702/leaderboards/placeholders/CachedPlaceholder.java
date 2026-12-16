// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.placeholders;

import java.util.regex.Matcher;

public class CachedPlaceholder
{
    private final Matcher matcher;
    private final Placeholder placeholder;
    
    public CachedPlaceholder(final Matcher matcher, final Placeholder placeholder) {
        this.matcher = matcher;
        this.placeholder = placeholder;
    }
    
    public Matcher getMatcher() {
        return this.matcher;
    }
    
    public Placeholder getPlaceholder() {
        return this.placeholder;
    }
}
